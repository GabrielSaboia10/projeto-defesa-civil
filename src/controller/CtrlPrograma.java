package controller;

import viewer.JanelaPrincipal;

public class CtrlPrograma extends CtrlAbstrato {
    
    private JanelaPrincipal janela;

    public CtrlPrograma() {
        super(null); // Não tem controlador pai
    }

    @Override
    public void iniciar() {
        this.janela = new JanelaPrincipal(this);
        this.janela.apresentar();
    }

    // Inicia o caso de uso para cadastrar um novo morador
    public void iniciarCadastrarMorador() {
        new CtrlCadastrarMorador(this).iniciar();
    }
    
    // Inicia o caso de uso para registrar um chamado para um morador existente
    public void iniciarCadastrarChamado() {
        new CtrlCadastrarChamado(this).iniciar();
    }

    // Inicia o caso de uso para consultar um morador e seus chamados pelo CPF
    public void iniciarConsulta() {
        new CtrlConsulta(this).iniciar();
    }

    @Override
    public void finalizar() {
        System.exit(0);
    }
    
    @Override
    public Object getBemTangivel() {
        return null;
    }
    
    /**
     * PONTO DE ENTRADA DA APLICAÇÃO
     */
    public static void main(String[] args) {
        new CtrlPrograma().iniciar();
    }
}