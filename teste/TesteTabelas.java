package teste;

import modelo.Pessoa;
import modelo.Profissional;
import modelo.SuperTabela;

public class TesteTabelas {

    public static void main(String[] args) {

        Pessoa pessoa1 = new Pessoa();
        pessoa1.setId(55);
        pessoa1.setNome("Bruno Mendes");
        pessoa1.setTransienteSave(false);
        printTable(pessoa1);

        Pessoa pessoa2 = new Pessoa();
        pessoa2.setNome("Larissa Costa"); // ID não setado
        printTable(pessoa2);
        if (!pessoa2.isCamposObrigatoriosPreenchidos()) {
            System.out.println("Pessoa2 não tem todos os campos obrigatórios preenchidos\n");
        }

        Profissional prof1 = new Profissional();
        prof1.setCpf(77788899900L);
        prof1.setNome("Mateus Ribeiro");
        printTable(prof1);

  
        prof1.setPk(11122233344L);
        printTable(prof1);


        Profissional prof2 = new Profissional();
        prof2.setCpf(22233344455L);
        printTable(prof2);
        if (!prof2.isCamposObrigatoriosPreenchidos()) {
            System.out.println("Profissional2 não tem todos os campos obrigatórios preenchidos\n");
        }
    }

    private static void printTable(SuperTabela<?> tab) {
        System.out.println("Classe: " + tab.getClass().getSimpleName());
        System.out.println("Tabela: " + tab.getTableName());
        System.out.println("Campo PK: " + tab.getPkName());
        System.out.println("Valor PK: " + tab.getPk());
        System.out.println("------------------------------");
    }
}
