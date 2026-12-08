package petshop;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

/**
 * TELA 1 - MENU PRINCIPAL
 * "extends JFrame" = herança: esta classe É uma janela e ganha tudo que
 * uma janela tem (título, tamanho, botão de fechar...).
 */
public class FrmMenu extends JFrame {

    private final GerenciadorAnimais gerenciador; // compartilhado com as outras telas

    public FrmMenu(GerenciadorAnimais gerenciador) {
        this.gerenciador = gerenciador;

        setTitle("Pet Shop Pink - Menu");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE); // fechar a janela encerra o programa
        setSize(460, 340);
        setMinimumSize(new java.awt.Dimension(420, 300));
        setLocationRelativeTo(null);                              // centraliza na tela

        // Painel com 4 linhas e 1 coluna: título + 3 botões, um embaixo do outro.
        JPanel painel = new JPanel(new GridLayout(4, 1, 12, 12));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40)); // margem interna

        JLabel titulo = new JLabel("PET SHOP PINK\\nGerenciamento de animais", SwingConstants.CENTER);
        JButton btnCadastrar = new JButton("Cadastrar animal");
        JButton btnConsultar = new JButton("Consultar, pesquisar, editar e excluir");
        JButton btnSair = new JButton("Sair");

        // Ação de cada botão. "e -> ..." é uma expressão lambda: o código que roda no clique.
        btnCadastrar.addActionListener(e -> new FrmCadastro(this, gerenciador).setVisible(true));
        btnConsultar.addActionListener(e -> new FrmConsulta(this, gerenciador).setVisible(true));
        btnSair.addActionListener(e -> System.exit(0));

        painel.add(titulo);
        painel.add(btnCadastrar);
        painel.add(btnConsultar);
        painel.add(btnSair);
        add(painel); // coloca o painel dentro da janela
    }
}
