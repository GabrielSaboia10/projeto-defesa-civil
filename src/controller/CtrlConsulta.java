package controller;

import java.util.List;
import model.Chamado;
import model.Morador;
import model.dao.DaoChamado;
import model.dao.DaoMorador;
import viewer.JanelaConsulta;

public class CtrlConsulta extends CtrlAbstrato {
    
    private JanelaConsulta janela;

    public CtrlConsulta(ICtrl ctrlPai) {
        super(ctrlPai);
    }

    @Override
    public void iniciar() {
        this.janela = new JanelaConsulta(this);
        this.janela.apresentar();
    }

    public void buscar(String cpf) {
        if (cpf == null || cpf.trim().isEmpty()) {
            janela.notificar("Por favor, informe um CPF.");
            return;
        }

        Morador morador = DaoMorador.consultarPeloCpf(cpf);
        if (morador == null) {
            janela.notificar("Nenhum morador encontrado com o CPF informado.");
            janela.exibirResultados(""); // Limpa a tela
            return;
        }

        List<Chamado> chamados = DaoChamado.consultarPorMorador(morador);
        
        StringBuilder resultados = new StringBuilder();
        resultados.append("Morador: ").append(morador.getNome()).append("\n\n");
        resultados.append("--- Chamados Registrados ---\n");

        if (chamados.isEmpty()) {
            resultados.append("Nenhum chamado encontrado para este morador.");
        } else {
            for (Chamado chamado : chamados) {
                resultados.append("---------------------------------\n");
                resultados.append("Data: ").append(chamado.getData()).append("\n");
                resultados.append("Problema: ").append(chamado.getProblema()).append("\n");
            }
        }
        janela.exibirResultados(resultados.toString());
    }

    @Override
    public void finalizar() {
        if (this.janela != null) {
            this.janela.finalizar();
        }
    }

    @Override
    public Object getBemTangivel() {
        return null;
    }
}