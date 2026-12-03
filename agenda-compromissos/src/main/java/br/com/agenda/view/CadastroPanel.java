package br.com.agenda.view;

import br.com.agenda.dao.Repositorio;
import br.com.agenda.model.Registro;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;

/**
 * Tela genérica de cadastro: formulário em cima, botões no meio e tabela embaixo.
 * Cada cadastro só precisa informar os seus campos.
 */
public abstract class CadastroPanel<T extends Registro> extends JPanel {

    protected final Repositorio repositorio;

    private final JPanel formulario = new JPanel(new GridBagLayout());
    private final DefaultTableModel modelo;
    private final JTable tabela;
    private final List<T> itens = new ArrayList<>();
    private int linhasFormulario;
    private int idEmEdicao; // 0 = novo registro

    protected CadastroPanel(Repositorio repositorio, String... colunas) {
        super(new BorderLayout(8, 8));
        this.repositorio = repositorio;
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
        tabela = new JTable(modelo);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getTableHeader().setReorderingAllowed(false);
        tabela.getSelectionModel().addListSelectionListener(e -> {
            int linha = tabela.getSelectedRow();
            if (!e.getValueIsAdjusting() && linha >= 0) {
                T item = itens.get(linha);
                idEmEdicao = item.getId();
                preencherFormulario(item);
            }
        });

        JButton novo = new JButton("Novo");
        JButton salvar = new JButton("Salvar");
        JButton excluir = new JButton("Excluir");
        novo.addActionListener(e -> novo());
        salvar.addActionListener(e -> salvar());
        excluir.addActionListener(e -> excluir());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoes.add(novo);
        botoes.add(salvar);
        botoes.add(excluir);

        JPanel topo = new JPanel(new BorderLayout());
        topo.add(formulario, BorderLayout.CENTER);
        topo.add(botoes, BorderLayout.SOUTH);

        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
    }

    /** Acrescenta uma linha "rótulo: campo" no formulário. */
    protected void adicionarCampo(String rotulo, JComponent campo) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = linhasFormulario++;
        c.insets = new Insets(3, 3, 3, 3);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;
        formulario.add(new JLabel(rotulo), c);
        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        formulario.add(campo, c);
    }

    /** Recarrega a tabela com o que está no repositório. */
    public void atualizar() {
        itens.clear();
        itens.addAll(listar());
        modelo.setRowCount(0);
        for (T item : itens) {
            modelo.addRow(paraLinha(item));
        }
    }

    private void novo() {
        idEmEdicao = 0;
        tabela.clearSelection();
        limparFormulario();
    }

    private void salvar() {
        try {
            T item = lerFormulario();
            item.setId(idEmEdicao);
            repositorio.salvar(item);
            atualizar();
            novo();
            JOptionPane.showMessageDialog(this, "Registro salvo com sucesso!");
        } catch (IllegalArgumentException e) {
            avisar(e.getMessage()); // erro de validação
        } catch (RuntimeException e) {
            avisar("Erro ao salvar: " + e.getMessage());
        }
    }

    private void excluir() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            avisar("Selecione um registro na tabela.");
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(this, "Deseja excluir o registro selecionado?",
                "Confirmação", JOptionPane.YES_NO_OPTION);
        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            repositorio.excluir(itens.get(linha));
            atualizar();
            novo();
        } catch (RuntimeException e) {
            avisar(e.getMessage());
        }
    }

    private void avisar(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    protected abstract List<T> listar();

    protected abstract Object[] paraLinha(T item);

    /** Cria o objeto a partir dos campos; lança IllegalArgumentException se inválido. */
    protected abstract T lerFormulario();

    protected abstract void preencherFormulario(T item);

    protected abstract void limparFormulario();
}
