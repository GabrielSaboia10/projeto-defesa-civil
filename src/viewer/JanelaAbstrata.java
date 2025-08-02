package viewer;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import controller.ICtrl;

public abstract class JanelaAbstrata extends JFrame implements IViewer {
    
    private static final long serialVersionUID = 1L;
    final private ICtrl ctrl;
    
    public JanelaAbstrata(ICtrl c) {
        super();
        this.ctrl = c;
    }

    @Override
    public ICtrl getCtrl() {
        return this.ctrl;
    }

    @Override
    public void notificar(String textoDeNotificacao) {
        // Melhoria: Usar 'this' como pai centraliza o diálogo na janela.
        JOptionPane.showMessageDialog(this, textoDeNotificacao);
    }

    @Override
    public void finalizar() {
        // Melhoria: dispose() libera os recursos da janela de forma mais eficiente.
        this.dispose();     
    }

    @Override
    public void apresentar() {
        this.setLocationRelativeTo(null); // Centraliza na tela
        this.setVisible(true);      
    }
}