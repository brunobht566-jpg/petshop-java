package petshop;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;

/** Tela inicial de autenticação. Credenciais de demonstração: admin / 1234. */
public class FrmLogin extends JFrame {
    private final GerenciadorAnimais gerenciador;
    private final JTextField txtUsuario = new JTextField();
    private final JPasswordField txtSenha = new JPasswordField();

    public FrmLogin(GerenciadorAnimais gerenciador) {
        this.gerenciador = gerenciador;
        setTitle("Pet Shop Pink - Acesso");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(390, 280);
        setResizable(false);
        setLocationRelativeTo(null);

        JLabel titulo = new JLabel("PET SHOP PINK", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 23));
        JLabel subtitulo = new JLabel("Acesso ao sistema", SwingConstants.CENTER);

        JPanel campos = new JPanel(new GridLayout(2, 2, 10, 12));
        campos.setBorder(BorderFactory.createEmptyBorder(18, 25, 12, 25));
        campos.add(new JLabel("Usuário:"));
        campos.add(txtUsuario);
        campos.add(new JLabel("Senha:"));
        campos.add(txtSenha);

        JButton entrar = new JButton("Entrar");
        JButton sair = new JButton("Sair");
        entrar.addActionListener(e -> autenticar());
        txtSenha.addActionListener(e -> autenticar());
        sair.addActionListener(e -> System.exit(0));

        JPanel botoes = new JPanel();
        botoes.add(entrar);
        botoes.add(sair);

        JPanel topo = new JPanel(new BorderLayout(4, 4));
        topo.setBorder(BorderFactory.createEmptyBorder(18, 15, 0, 15));
        topo.add(titulo, BorderLayout.CENTER);
        topo.add(subtitulo, BorderLayout.SOUTH);
        add(topo, BorderLayout.NORTH);
        add(campos, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(entrar);
    }

    private void autenticar() {
        String usuario = txtUsuario.getText().trim();
        String senha = new String(txtSenha.getPassword());
        if ("admin".equals(usuario) && "1234".equals(senha)) {
            new FrmMenu(gerenciador).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                "Usuário ou senha incorretos.\nUse admin / 1234 para acessar a demonstração.",
                "Falha no login", JOptionPane.WARNING_MESSAGE);
            txtSenha.setText("");
            txtSenha.requestFocusInWindow();
        }
    }
}
