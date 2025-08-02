package model;

import java.util.Objects;

public class Morador {

    private String cpf;
    private String nome;

    public Morador(String cpf, String nome) throws ModelException {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new ModelException("CPF não pode ser vazio.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new ModelException("Nome não pode ser vazio.");
        }
        this.cpf = cpf;
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Morador morador = (Morador) o;
        return Objects.equals(cpf, morador.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }
}