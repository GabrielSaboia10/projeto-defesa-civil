package viewer;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import controller.CtrlPrograma;

public class JanelaPrincipal extends JanelaAbstrata {
    private static final long serialVersionUID = 1L;

    public JanelaPrincipal(CtrlPrograma c) {
        super(c);
        setTitle("Sistema de Defesa Civil");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 280);
        
        JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JButton btCadastrarMorador = new JButton("Cadastrar Morador");
        btCadastrarMorador.addActionListener(e -> c.iniciarCadastrarMorador());
        btCadastrarMorador.setBounds(100, 20, 250, 44);
        contentPane.add(btCadastrarMorador);
        
        JButton btCadastrarChamado = new JButton("Cadastrar Chamado para Morador");
        btCadastrarChamado.addActionListener(e -> c.iniciarCadastrarChamado());
        btCadastrarChamado.setBounds(100, 75, 250, 44);
        contentPane.add(btCadastrarChamado);

        JButton btConsultar = new JButton("Consultar por CPF");
        btConsultar.addActionListener(e -> c.iniciarConsulta());
        btConsultar.setBounds(100, 130, 250, 44);
        contentPane.add(btConsultar);
    }
}