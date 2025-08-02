package controller;

import model.Chamado;
import model.ModelException;
import model.Morador;
import model.dao.DaoChamado;
import model.dao.DaoMorador;
import viewer.JanelaCadastrarChamado;

public class CtrlCadastrarChamado extends CtrlAbstrato {
    
    private JanelaCadastrarChamado janela;

    public CtrlCadastrarChamado(ICtrl ctrlPai) {
        super(ctrlPai);
    }

    @Override
    public void iniciar() {
        this.janela = new JanelaCadastrarChamado(this);
        this.janela.apresentar();
    }

    public void cadastrar(String cpf, String problema, String data) {
        try {
            Morador morador = DaoMorador.consultarPeloCpf(cpf);
            if (morador == null) {
                throw new ModelException("Nenhum morador encontrado com o CPF informado.");
            }
            Chamado novoChamado = new Chamado(problema, data, morador);
            new DaoChamado().incluir(novoChamado);
            janela.notificar("Chamado registrado com sucesso para o morador " + morador.getNome());
            finalizar();
        } catch (ModelException e) {
            janela.notificar("Erro: " + e.getMessage());
        }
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