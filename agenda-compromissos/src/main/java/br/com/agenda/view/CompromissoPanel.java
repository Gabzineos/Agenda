package br.com.agenda.view;

import br.com.agenda.dao.Repositorio;
import br.com.agenda.model.Compromisso;
import br.com.agenda.model.Contato;
import br.com.agenda.model.Local;
import br.com.agenda.model.Registro;

import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.text.MaskFormatter;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;

public class CompromissoPanel extends CadastroPanel<Compromisso> {

    // STRICT recusa datas que não existem, como 31/02
    private static final DateTimeFormatter DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter HORA =
            DateTimeFormatter.ofPattern("HH:mm").withResolverStyle(ResolverStyle.STRICT);

    private final JComboBox<Contato> contato = new JComboBox<>();
    private final JComboBox<Local> local = new JComboBox<>();
    private final JFormattedTextField data = new JFormattedTextField(mascara("##/##/####"));
    private final JFormattedTextField hora = new JFormattedTextField(mascara("##:##"));
    private final JTextArea observacao = new JTextArea(3, 30);

    public CompromissoPanel(Repositorio repositorio) {
        super(repositorio, "Data", "Hora", "Contato", "Local", "Observação");
        data.setFocusLostBehavior(JFormattedTextField.PERSIST);
        hora.setFocusLostBehavior(JFormattedTextField.PERSIST);
        observacao.setLineWrap(true);
        observacao.setWrapStyleWord(true);

        adicionarCampo("Contato:", contato);
        adicionarCampo("Local:", local);
        adicionarCampo("Data (dd/mm/aaaa):", data);
        adicionarCampo("Hora (hh:mm):", hora);
        adicionarCampo("Observação:", new JScrollPane(observacao));
        atualizar();
    }

    @Override
    public void atualizar() {
        // Recarrega os combos, pois contatos e locais podem ter mudado em outra aba
        recarregar(contato, repositorio.listarContatos());
        recarregar(local, repositorio.listarLocais());
        super.atualizar();
    }

    private <E extends Registro> void recarregar(JComboBox<E> combo, List<E> itens) {
        Registro anterior = (Registro) combo.getSelectedItem();
        combo.removeAllItems();
        itens.forEach(combo::addItem);
        combo.setSelectedIndex(-1);
        if (anterior != null) {
            selecionar(combo, anterior.getId());
        }
    }

    private <E extends Registro> void selecionar(JComboBox<E> combo, int id) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).getId() == id) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    @Override
    protected List<Compromisso> listar() {
        return repositorio.listarCompromissos();
    }

    @Override
    protected Object[] paraLinha(Compromisso c) {
        return new Object[]{
                c.getDataHora().format(DATA),
                c.getDataHora().format(HORA),
                repositorio.buscarContato(c.getContatoId()),
                repositorio.buscarLocal(c.getLocalId()),
                c.getObservacao()};
    }

    @Override
    protected Compromisso lerFormulario() {
        Contato contatoSelecionado = (Contato) contato.getSelectedItem();
        Local localSelecionado = (Local) local.getSelectedItem();
        if (contatoSelecionado == null) {
            throw new IllegalArgumentException("Selecione o contato.");
        }
        if (localSelecionado == null) {
            throw new IllegalArgumentException("Selecione o local.");
        }
        LocalDate dia;
        LocalTime horario;
        try {
            dia = LocalDate.parse(data.getText(), DATA);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inválida. Use dd/mm/aaaa.");
        }
        try {
            horario = LocalTime.parse(hora.getText(), HORA);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Hora inválida. Use hh:mm (00:00 a 23:59).");
        }
        return new Compromisso(
                contatoSelecionado.getId(),
                localSelecionado.getId(),
                LocalDateTime.of(dia, horario),
                Validador.obrigatorio(observacao, "observação"));
    }

    @Override
    protected void preencherFormulario(Compromisso c) {
        selecionar(contato, c.getContatoId());
        selecionar(local, c.getLocalId());
        data.setText(c.getDataHora().format(DATA));
        hora.setText(c.getDataHora().format(HORA));
        observacao.setText(c.getObservacao());
    }

    @Override
    protected void limparFormulario() {
        contato.setSelectedIndex(-1);
        local.setSelectedIndex(-1);
        data.setValue(null);
        data.setText("");
        hora.setValue(null);
        hora.setText("");
        observacao.setText("");
    }

    private static MaskFormatter mascara(String formato) {
        try {
            MaskFormatter mascara = new MaskFormatter(formato);
            mascara.setPlaceholderCharacter('_');
            return mascara;
        } catch (ParseException e) {
            throw new IllegalStateException(e);
        }
    }
}
