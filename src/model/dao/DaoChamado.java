package model.dao;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import model.Chamado;
import model.Morador;

public class DaoChamado {

    private static Set<Chamado> chamados = new HashSet<>();

    public void incluir(Chamado chamado) {
        chamados.add(chamado);
    }

    /**
     * Retorna uma lista de todos os chamados associados a um morador específico.
     * @param morador O morador cujos chamados serão buscados.
     * @return Uma lista de chamados.
     */
    public static List<Chamado> consultarPorMorador(Morador morador) {
        List<Chamado> chamadosDoMorador = new ArrayList<>();
        if (morador == null) {
            return chamadosDoMorador; // Retorna lista vazia se o morador for nulo
        }
        for (Chamado c : chamados) {
            // Compara o objeto Morador inteiro
            if (morador.equals(c.getMorador())) {
                chamadosDoMorador.add(c);
            }
        }
        return chamadosDoMorador;
    }
}