package telas;

import funcoes.CadastroController;
import funcoes.Utilidades;
import objetos.Cliente;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaPrincipal extends JFrame {

    private JTextField jtfConta, jtfNome, jtfEndereco, jtfTelefone, jtfCpf;
    private JButton jbConsultar, jbAtualizar;
    private Cliente clienteAtual = null;


    public JanelaPrincipal() {
        setTitle("Java Swing - Desenvolvimento de Sistemas");
        setSize(400, 255);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        Utilidades.centralizar(this);

        // Componentes da interface
        JLabel jlAgencia = new JLabel("Código da Agência");
        jlAgencia.setBounds(10, 10, 110, 18);
        add(jlAgencia);

        JTextField jtfAgencia = new JTextField();
        jtfAgencia.setBounds(125, 10, 50, 20);
        add(jtfAgencia);

        JLabel jlConta = new JLabel("Número da Conta");
        jlConta.setBounds(205, 10, 105, 18);
        add(jlConta);

        jtfConta = new JTextField();
        jtfConta.setBounds(315, 10, 60, 20);
        add(jtfConta);

        add(new JSeparator()).setBounds(10, 40, 365, 10);

        jtfNome = criarCampo("Nome:", 50);
        jtfEndereco = criarCampo("Endereço:", 75);
        jtfTelefone = criarCampo("Telefone:", 100);
        jtfCpf = criarCampo("CPF:", 125);

        JRadioButton jrbCorrente = new JRadioButton("Conta Corrente", true);
        jrbCorrente.setBounds(100, 150, 111, 20);
        add(jrbCorrente);

        JRadioButton jrbPoupanca = new JRadioButton("Poupança");
        jrbPoupanca.setBounds(225, 150, 118, 20);
        add(jrbPoupanca);

        ButtonGroup bgContas = new ButtonGroup();
        bgContas.add(jrbCorrente);
        bgContas.add(jrbPoupanca);

        add(new JSeparator()).setBounds(10, 180, 365, 10);

        jbConsultar = new JButton("Consultar");
        jbConsultar.setBounds(35, 190, 100, 23);
        jbConsultar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (jtfConta.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Informe o número da conta para consultar.");
                } else {
                    if (clienteAtual != null) {
                        preencherCampos(clienteAtual);
                        jbAtualizar.setEnabled(true);
                    } else {
                        JOptionPane.showMessageDialog(null, "Nenhum dado foi atualizado ainda.");
                    }
                }
            }
        });
        
        add(jbConsultar);

        jbAtualizar = new JButton("Atualizar");
        jbAtualizar.setBounds(145, 190, 100, 23);
        jbAtualizar.setEnabled(true);
        CadastroController controller = new CadastroController();
        jbAtualizar.addActionListener(e -> {
            Cliente cliente = new Cliente(
                jtfNome.getText(),
                jtfEndereco.getText(),
                jtfTelefone.getText(),
                jtfCpf.getText()
        );
        controller.atualizarCliente(
        cliente.getNome(),
        cliente.getEndereco(),
        cliente.getTelefone(),
        cliente.getCpf()
        );
        });
        add(jbAtualizar);

        JButton jbFechar = new JButton("Fechar");
        jbFechar.setBounds(255, 190, 100, 23);
        jbFechar.addActionListener(e -> {
            int resposta = JOptionPane.showConfirmDialog(null, "Deseja realmente sair?", "Confirmação", JOptionPane.YES_NO_OPTION);
            if (resposta == JOptionPane.YES_OPTION) System.exit(0);
        });
        add(jbFechar);
    }

    private JTextField criarCampo(String label, int y) {
        JLabel jl = new JLabel(label);
        jl.setBounds(10, y, 60, 18);
        jl.setHorizontalAlignment(SwingConstants.RIGHT);
        add(jl);

        JTextField jtf = new JTextField();
        jtf.setBounds(75, y, 300, 20);
        add(jtf);
        return jtf;
    }

    private void preencherCampos(Cliente cliente) {
        jtfNome.setText(cliente.getNome());
        jtfEndereco.setText(cliente.getEndereco());
        jtfTelefone.setText(cliente.getTelefone());
        jtfCpf.setText(cliente.getCpf());
    }
}
