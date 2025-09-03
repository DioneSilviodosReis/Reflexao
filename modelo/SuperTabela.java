package modelo;

import utils.ReflexaoTabela;


public abstract class SuperTabela<PK> {

    public String getPkName() {
        return ReflexaoTabela.getPkName(this);
    }

    @SuppressWarnings("unchecked")
    public PK getPk() {
        return (PK) ReflexaoTabela.getPkValue(this);
    }

    public void setPk(PK value) {
        ReflexaoTabela.setPkValue(this, value);
    }

    public String getTableName() {
        return ReflexaoTabela.getTableName(this);
    }

    public boolean isCamposObrigatoriosPreenchidos() {
        return ReflexaoTabela.isCamposObrigatoriosPreenchidos(this);
    }
}
