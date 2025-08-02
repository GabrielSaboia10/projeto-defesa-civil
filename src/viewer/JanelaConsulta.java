package viewer;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import controller.CtrlConsulta;

public class JanelaConsulta extends JanelaAbstrata {
    private static final long serialVersionUID = 1L;
    private JTextField tfCpf;
    private JTextArea textAreaResultados;

    public JanelaConsulta(CtrlConsulta c) {
        super(c);
        setTitle("Consultar por CPF");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 500, 400);
        JPanel contentPane = new JPanel(null);
        setContentPane(contentPane);

        contentPane.add(new JLabel("CPF do Morador:")).setBounds(10, 11, 120, 25);
        tfCpf = new JTextField();
        tfCpf.setBounds(120, 11, 240, 25);
        contentPane.add(tfCpf);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> c.buscar(tfCpf.getText()));
        btnBuscar.setBounds(370, 10, 100, 25);
        contentPane.add(btnBuscar);

        contentPane.add(new JLabel("Resultados:")).setBounds(10, 50, 180, 25);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 80, 465, 270);
        contentPane.add(scrollPane);

        textAreaResultados = new JTextArea();
        textAreaResultados.setEditable(false);
        scrollPane.setViewportView(textAreaResultados);
    }

    public void exibirResultados(String resultados) {
        textAreaResultados.setText(resultados);
    }
}