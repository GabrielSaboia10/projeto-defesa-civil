package model;

public class Chamado {

    private String problema;
    private String data;
    private Morador morador; // Referência ao morador que fez o chamado

    public Chamado(String problema, String data, Morador morador) throws ModelException {
        if (problema == null || problema.trim().isEmpty()) {
            throw new ModelException("A descrição do problema não pode ser vazia.");
        }
        if (data == null || data.trim().isEmpty()) {
            throw new ModelException("A data não pode ser vazia.");
        }
        if (morador == null) {
            throw new ModelException("O chamado deve estar associado a um morador.");
        }
        this.problema = problema;
        this.data = data;
        this.morador = morador;
    }

    public String getProblema() {
        return problema;
    }

    public String getData() {
        return data;
    }

    public Morador getMorador() {
        return morador;
    }
}