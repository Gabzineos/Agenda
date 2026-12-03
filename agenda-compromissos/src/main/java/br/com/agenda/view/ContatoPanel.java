package br.com.agenda.view;

import br.com.agenda.dao.Repositorio;
import br.com.agenda.model.Contato;

import javax.swing.JTextField;
import java.util.List;

public class ContatoPanel extends CadastroPanel<Contato> {

    private final JTextField nome = new JTextField(30);
    private final JTextField celular = new JTextField(30);
    private final JTextField email = new JTextField(30);

    public ContatoPanel(Repositorio repositorio) {
        super(repositorio, "Nome", "Celular", "E-mail");
        adicionarCampo("Nome:", nome);
        adicionarCampo("Celular:", celular);
        adicionarCampo("E-mail:", email);
        atualizar();
    }

    @Override
    protected List<Contato> listar() {
        return repositorio.listarContatos();
    }

    @Override
    protected Object[] paraLinha(Contato c) {
        return new Object[]{c.getNome(), c.getCelular(), c.getEmail()};
    }

    @Override
    protected Contato lerFormulario() {
        return new Contato(
                Validador.obrigatorio(nome, "nome"),
                Validador.celular(celular),
                Validador.email(email));
    }

    @Override
    protected void preencherFormulario(Contato c) {
        nome.setText(c.getNome());
        celular.setText(c.getCelular());
        email.setText(c.getEmail());
    }

    @Override
    protected void limparFormulario() {
        nome.setText("");
        celular.setText("");
        email.setText("");
        nome.requestFocusInWindow();
    }
}
