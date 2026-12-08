package petshop;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

/**
 * TELA 2 - CADASTRO DE ANIMAL
 * JDialog = janela "filha" (aqui modal: bloqueia o menu até ser fechada).
 */
public class FrmCadastro extends JDialog {

    private final GerenciadorAnimais gerenciador;

    // Campos da tela. JSpinner = caixa numérica (mínimo, máximo, passo).
    private final JSpinner numCodigo = new JSpinner(new SpinnerNumberModel(1, 1, 999999, 1));
    private final JTextField txtNome = new JTextField();
    private final JTextField txtEspecie = new JTextField();
    private final JTextField txtRaca = new JTextField();
    private final JSpinner numIdade = new JSpinner(new SpinnerNumberModel(0, 0, 150, 1));
    private final JTextField txtResponsavel = new JTextField();

    public FrmCadastro(Frame pai, GerenciadorAnimais gerenciador) {
        super(pai, "Cadastro de animal", true); // true = modal
        this.gerenciador = gerenciador;

        // GridLayout(0, 2): quantas linhas precisar, 2 colunas (rótulo | campo).
        JPanel formulario = new JPanel(new GridLayout(0, 2, 10, 10));
        formulario.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        formulario.add(new JLabel("Código"));      formulario.add(numCodigo);
        formulario.add(new JLabel("Nome"));        formulario.add(txtNome);
        formulario.add(new JLabel("Espécie"));     formulario.add(txtEspecie);
        formulario.add(new JLabel("Raça"));        formulario.add(txtRaca);
        formulario.add(new JLabel("Idade"));       formulario.add(numIdade);
        formulario.add(new JLabel("Responsável")); formulario.add(txtResponsavel);

        JButton btnSalvar = new JButton("Salvar cadastro");
        JButton btnVoltar = new JButton("Voltar");
        btnSalvar.addActionListener(e -> salvar());
        btnVoltar.addActionListener(e -> dispose()); // dispose() fecha esta janela

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoes.add(btnSalvar);
        botoes.add(btnVoltar);

        // BorderLayout: formulário no centro e botões embaixo (sul).
        add(formulario, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);

        setSize(450, 340);
        setLocationRelativeTo(pai);
    }

    /** Lê os campos, monta um Animal e pede ao gerenciador para guardar. */
    private void salvar() {
        try {
            Animal animal = new Animal(
                    (int) numCodigo.getValue(),
                    txtNome.getText().trim(),
                    txtEspecie.getText().trim(),
                    txtRaca.getText().trim(),
                    (int) numIdade.getValue(),
                    txtResponsavel.getText().trim());

            gerenciador.adicionar(animal); // valida e grava (pode lançar erro)
            JOptionPane.showMessageDialog(this, "Animal cadastrado com sucesso.");
            limpar();
        } catch (IllegalArgumentException ex) {
            // Erro de validação: mostra a mensagem e mantém a tela aberta.
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Dados inválidos", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro ao salvar", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Volta os campos ao estado inicial para cadastrar outro animal. */
    private void limpar() {
        numCodigo.setValue(1);
        txtNome.setText("");
        txtEspecie.setText("");
        txtRaca.setText("");
        numIdade.setValue(0);
        txtResponsavel.setText("");
        txtNome.requestFocusInWindow(); // cursor volta para o campo Nome
    }
}
