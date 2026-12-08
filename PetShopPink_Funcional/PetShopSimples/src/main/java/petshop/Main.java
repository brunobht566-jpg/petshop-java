package petshop;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Inicializa o sistema pela tela de login. */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) { }
            GerenciadorAnimais gerenciador = new GerenciadorAnimais();
            new FrmLogin(gerenciador).setVisible(true);
        });
    }
}
