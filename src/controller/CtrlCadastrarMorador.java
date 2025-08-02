package controller;

import model.ModelException;
import model.Morador;
import model.dao.DaoMorador;
import viewer.JanelaCadastrarMorador;

public class CtrlCadastrarMorador extends CtrlAbstrato {
    
    private JanelaCadastrarMorador janela;

    public CtrlCadastrarMorador(ICtrl ctrlPai) {
        super(ctrlPai);
    }

    @Override
    public void iniciar() {
        this.janela = new JanelaCadastrarMorador(this);
        this.janela.apresentar();
    }

    public void cadastrar(String cpf, String nome) {
        try {
            Morador novoMorador = new Morador(cpf, nome);
            new DaoMorador().incluir(novoMorador);
            janela.notificar("Morador '" + nome + "' cadastrado com sucesso!");
            finalizar();
        } 
        // --- CORREÇÃO APLICADA AQUI ---
        // 1. Captura a exceção específica de validação do modelo.
        catch (ModelException e) {
            janela.notificar("Erro de validação: " + e.getMessage());
        } 
        // 2. Captura qualquer outra exceção genérica (como a de CPF duplicado).
        catch (Exception e) {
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