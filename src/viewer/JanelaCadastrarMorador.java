package viewer;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import controller.CtrlCadastrarMorador;

public class JanelaCadastrarMorador extends JanelaAbstrata {
    private static final long serialVersionUID = 1L;
    private JTextField tfCpf;
    private JTextField tfNome;

    public JanelaCadastrarMorador(CtrlCadastrarMorador c) {
        super(c);
        setTitle("Cadastrar Novo Morador");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 400, 200);
        JPanel contentPane = new JPanel(null);
        setContentPane(contentPane);

        contentPane.add(new JLabel("CPF:")).setBounds(10, 20, 80, 25);
        tfCpf = new JTextField();
        tfCpf.setBounds(100, 20, 250, 25);
        contentPane.add(tfCpf);

        contentPane.add(new JLabel("Nome:")).setBounds(10, 60, 80, 25);
        tfNome = new JTextField();
        tfNome.setBounds(100, 60, 250, 25);
        contentPane.add(tfNome);
        
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> c.cadastrar(tfCpf.getText(), tfNome.getText()));
        btnSalvar.setBounds(150, 110, 100, 30);
        contentPane.add(btnSalvar);
    }
}