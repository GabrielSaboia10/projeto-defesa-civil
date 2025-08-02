package model.dao;

import java.util.HashSet;
import java.util.Set;
import model.Morador;

public class DaoMorador {

    // Simula uma tabela do banco de dados em memória
    private static Set<Morador> moradores = new HashSet<>();

    /**
     * Inclui um novo morador no "banco de dados".
     * Lança uma exceção se um morador com o mesmo CPF já existir.
     * @param morador O objeto Morador a ser incluído.
     * @throws Exception Se o CPF já estiver cadastrado.
     */
    public void incluir(Morador morador) throws Exception {
        if (consultarPeloCpf(morador.getCpf()) != null) {
            // Esta exceção será capturada pelo controlador e exibida ao usuário
            throw new Exception("Já existe um morador com o CPF " + morador.getCpf());
        }
        moradores.add(morador);
    }

    /**
     * Consulta um morador pelo seu CPF.
     * @param cpf O CPF a ser buscado.
     * @return O objeto Morador se encontrado, ou null caso contrário.
     */
    public static Morador consultarPeloCpf(String cpf) {
        for (Morador m : moradores) {
            if (m.getCpf().equals(cpf)) {
                return m;
            }
        }
        return null;
    }
}