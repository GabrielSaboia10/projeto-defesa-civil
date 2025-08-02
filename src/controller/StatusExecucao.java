package controller;

public enum StatusExecucao {
    EM_EXECUCAO("Caso de Uso em Execução"),
    FINALIZADO("Caso de Uso Finalizado");

    final private String descricao;

    private StatusExecucao(String desc) {
        this.descricao = desc;
    }

    public String getDescricao() {
        return this.descricao;
    }

    @Override
    public String toString() {
        return this.descricao;
    }
}