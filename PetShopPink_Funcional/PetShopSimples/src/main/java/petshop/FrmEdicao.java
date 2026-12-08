package petshop;

import java.awt.BorderLayout;
import java.awt.Dialog;
import java.awt.FlowLayout;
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
 * TELA 4 - EDIÇÃO DE ANIMAL
 * Parecida com o cadastro, mas os campos já vêm preenchidos
 * e o código aparece apenas como texto (não pode ser alterado).
 */
public class FrmEdicao extends JDialog {

    private final GerenciadorAnimais gerenciador;
    private final Animal animal; // o animal que está sendo editado

    private final JTextField txtNome = new JTextField();
    private final JTextField txtEspecie = new JTextField();
    private final JTextField txtRaca = new JTextField();
    private final JSpinner numIdade = new JSpinner(new SpinnerNumberModel(0, 0, 150, 1));
    private final JTextField txtResponsavel = new JTextField();

    public FrmEdicao(Dialog pai, GerenciadorAnimais gerenciador, Animal animal) {
        super(pai, "Edição de animal", true);
        this.gerenciador = gerenciador;
        this.animal = animal;

        // Preenche os campos com os dados atuais do animal.
        txtNome.setText(animal.getNome());
        txtEspecie.setText(animal.getEspecie());
        txtRaca.setText(animal.getRaca());
        numIdade.setValue(animal.getIdade());
        txtResponsavel.setText(animal.getResponsavel());

        JPanel formulario = new JPanel(new GridLayout(0, 2, 10, 10));
        formulario.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        formulario.add(new JLabel("Código"));      formulario.add(new JLabel(String.valueOf(animal.getCodigo())));
        formulario.add(new JLabel("Nome"));        formulario.add(txtNome);
        formulario.add(new JLabel("Espécie"));     formulario.add(txtEspecie);
        formulario.add(new JLabel("Raça"));        formulario.add(txtRaca);
        formulario.add(new JLabel("Idade"));       formulario.add(numIdade);
        formulario.add(new JLabel("Responsável")); formulario.add(txtResponsavel);

        JButton btnSalvar = new JButton("Salvar alterações");
        JButton btnVoltar = new JButton("Voltar");
        btnSalvar.addActionListener(e -> salvar());
        btnVoltar.addActionListener(e -> dispose());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoes.add(btnSalvar);
        botoes.add(btnVoltar);

        add(formulario, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);

        setSize(450, 340);
        setLocationRelativeTo(pai);
    }

    private void salvar() {
        try {
            // Cria um Animal com o MESMO código e os dados novos.
            Animal alterado = new Animal(
                    animal.getCodigo(),
                    txtNome.getText().trim(),
                    txtEspecie.getText().trim(),
                    txtRaca.getText().trim(),
                    (int) numIdade.getValue(),
                    txtResponsavel.getText().trim());

            gerenciador.atualizar(alterado);
            JOptionPane.showMessageDialog(this, "Animal atualizado com sucesso.");
            dispose(); // fecha a edição e volta para a consulta
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Dados inválidos", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro ao salvar", JOptionPane.ERROR_MESSAGE);
        }
    }
}
