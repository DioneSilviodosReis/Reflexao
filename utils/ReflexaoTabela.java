package utils;

import anotacao.Campo;
import anotacao.Tabela;
import modelo.SuperTabela;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;


public class ReflexaoTabela {


    public static String getPkName(SuperTabela<?> obj) {
        Field pkField = getPkField(obj);
        return pkField.getAnnotation(Campo.class).colunaNome();
    }

    public static Object getPkValue(SuperTabela<?> obj) {
        Field pkField = getPkField(obj);
        return invokeGetter(obj, pkField);
    }

    public static void setPkValue(SuperTabela<?> obj, Object value) {
        Field pkField = getPkField(obj);
        invokeSetter(obj, pkField, value);
    }

    public static boolean isCamposObrigatoriosPreenchidos(SuperTabela<?> obj) {
        validarObjeto(obj);
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(Campo.class)) {
                Campo campo = field.getAnnotation(Campo.class);
                if (campo.isObrigatorio() && isValorVazio(obj, field)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static <T> String getTableName(SuperTabela<T> obj) {
        validarObjeto(obj);
        Class<?> cls = obj.getClass();

        // Prioridade 1: Anotação
        if (cls.isAnnotationPresent(Tabela.class)) {
            return cls.getAnnotation(Tabela.class).tabelaNome();
        }

       
        try {
            Method method = cls.getDeclaredMethod("getTableName");
            method.setAccessible(true);
            Object result = method.invoke(obj);
            if (result instanceof String) return (String) result;
        } catch (NoSuchMethodException ignored) {
        } catch (Exception e) {
            throw new RuntimeException("Erro ao invocar método getTableName()", e);
        }


        return cls.getSimpleName().toLowerCase();
    }

    
    private static Field getPkField(SuperTabela<?> obj) {
        validarObjeto(obj);
        Field pkField = null;
        int pkCount = 0;

        for (Field field : obj.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(Campo.class)) {
                Campo campo = field.getAnnotation(Campo.class);
                if (campo.isPk()) {
                    pkField = field;
                    pkCount++;
                }
            }
        }

        if (pkField == null)
            throw new RuntimeException(obj.getClass().getName() + " não possui campo @Campo(isPk=true)");
        if (pkCount > 1)
            throw new RuntimeException(obj.getClass().getName() + " possui mais de um campo @Campo(isPk=true)");
        return pkField;
    }

    private static void validarObjeto(Object obj) {
        if (obj == null) throw new RuntimeException("Objeto não pode ser nulo.");
    }

    private static Object invokeGetter(Object obj, Field field) {
        String methodName = "get" + capitalize(field.getName());
        try {
            Method method = obj.getClass().getMethod(methodName);
            return method.invoke(obj);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao invocar getter: " + methodName, e);
        }
    }

    private static void invokeSetter(Object obj, Field field, Object value) {
        String methodName = "set" + capitalize(field.getName());
        try {
            Method method = obj.getClass().getMethod(methodName, field.getType());
            method.invoke(obj, value);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao invocar setter: " + methodName, e);
        }
    }

    private static boolean isValorVazio(Object obj, Field field) {
        try {
            field.setAccessible(true);
            Object value = field.get(obj);
            return value == null || (value instanceof String && ((String) value).isEmpty());
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Erro ao acessar valor do campo: " + field.getName(), e);
        }
    }

    private static String capitalize(String name) {
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }
}