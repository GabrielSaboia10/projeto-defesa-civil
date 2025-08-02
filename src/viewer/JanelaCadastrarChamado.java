package viewer;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import controller.CtrlCadastrarChamado;

public class JanelaCadastrarChamado extends JanelaAbstrata {
    private static final long serialVersionUID = 1L;
    private JTextField tfCpf;
    private JTextField tfProblema;
    private JTextField tfData;

    public JanelaCadastrarChamado(CtrlCadastrarChamado c) {
        super(c);
        setTitle("Cadastrar Chamado para Morador");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 250);
        JPanel contentPane = new JPanel(null);
        setContentPane(contentPane);

        contentPane.add(new JLabel("CPF do Morador:")).setBounds(10, 20, 120, 25);
        tfCpf = new JTextField();
        tfCpf.setBounds(140, 20, 280, 25);
        contentPane.add(tfCpf);
        
        contentPane.add(new JLabel("Problema:")).setBounds(10, 60, 120, 25);
        tfProblema = new JTextField();
        tfProblema.setBounds(140, 60, 280, 25);
        contentPane.add(tfProblema);
        
        contentPane.add(new JLabel("Data (dd/mm/aaaa):")).setBounds(10, 100, 120, 25);
        tfData = new JTextField();
        tfData.setBounds(140, 100, 150, 25);
        contentPane.add(tfData);
        
        JButton btnSalvar = new JButton("Salvar Chamado");
        btnSalvar.addActionListener(e -> c.cadastrar(tfCpf.getText(), tfProblema.getText(), tfData.getText()));
        btnSalvar.setBounds(150, 160, 150, 30);
        contentPane.add(btnSalvar);
    }
}