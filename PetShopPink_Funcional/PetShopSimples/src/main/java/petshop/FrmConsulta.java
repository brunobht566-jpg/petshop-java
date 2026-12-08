package petshop;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * TELA 3 - CONSULTA DE ANIMAIS
 * Mostra os animais em uma tabela (JTable) e permite pesquisar, editar e excluir.
 */
public class FrmConsulta extends JDialog {

    private final GerenciadorAnimais gerenciador;

    // Lista dos animais que estão aparecendo na tabela agora (mesma ordem das linhas).
    private List<Animal> exibidos;

    private final JComboBox<String> cmbCampo = new JComboBox<>(
            new String[]{"Nome", "Código", "Espécie", "Raça", "Idade", "Responsável"});
    private final JTextField txtFiltro = new JTextField(15);

    // O "modelo" guarda os dados da tabela. Aqui bloqueamos a edição direta das células.
    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"Código", "Nome", "Espécie", "Raça", "Idade", "Responsável"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };
    private final JTable tabela = new JTable(modelo);

    public FrmConsulta(Frame pai, GerenciadorAnimais gerenciador) {
        super(pai, "Consulta de animais", true);
        this.gerenciador = gerenciador;

        JButton btnPesquisar = new JButton("Pesquisar");
        JButton btnEditar = new JButton("Editar selecionado");
        JButton btnExcluir = new JButton("Excluir selecionado");
        JButton btnVoltar = new JButton("Voltar");

        btnPesquisar.addActionListener(e -> atualizarTabela());
        btnEditar.addActionListener(e -> editar());
        btnExcluir.addActionListener(e -> excluir());
        btnVoltar.addActionListener(e -> dispose());

        // Barra de cima: campo, filtro e botões.
        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topo.add(cmbCampo);
        topo.add(txtFiltro);
        topo.add(btnPesquisar);
        topo.add(btnEditar);
        topo.add(btnExcluir);
        topo.add(btnVoltar);

        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // uma linha por vez

        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER); // JScrollPane = barra de rolagem

        setSize(950, 450);
        setMinimumSize(new Dimension(700, 300));
        setLocationRelativeTo(pai);

        atualizarTabela(); // já mostra todos ao abrir
    }

    /** Apaga as linhas da tabela e preenche de novo com o resultado da pesquisa. */
    private void atualizarTabela() {
        exibidos = gerenciador.pesquisar((String) cmbCampo.getSelectedItem(), txtFiltro.getText());

        modelo.setRowCount(0); // limpa a tabela
        for (Animal a : exibidos) {
            modelo.addRow(new Object[]{a.getCodigo(), a.getNome(), a.getEspecie(),
                    a.getRaca(), a.getIdade(), a.getResponsavel()});
        }
    }

    /** Devolve o animal da linha selecionada, ou null se nenhuma estiver selecionada. */
    private Animal selecionado() {
        int linha = tabela.getSelectedRow(); // -1 quando não há seleção
        return linha < 0 ? null : exibidos.get(linha);
    }

    private void editar() {
        Animal animal = selecionado();
        if (animal == null) {
            JOptionPane.showMessageDialog(this, "Selecione um animal para editar.", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }
        new FrmEdicao(this, gerenciador, animal).setVisible(true); // espera fechar (modal)
        atualizarTabela();                                         // mostra as alterações
    }

    private void excluir() {
        Animal animal = selecionado();
        if (animal == null) {
            JOptionPane.showMessageDialog(this, "Selecione um animal para excluir.", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Pede confirmação antes de apagar.
        int resposta = JOptionPane.showConfirmDialog(this,
                "Deseja excluir o animal '" + animal.getNome() + "'?",
                "Confirmar exclusão", JOptionPane.YES_NO_OPTION);

        if (resposta == JOptionPane.YES_OPTION) {
            gerenciador.remover(animal.getCodigo());
            atualizarTabela();
        }
    }
}
