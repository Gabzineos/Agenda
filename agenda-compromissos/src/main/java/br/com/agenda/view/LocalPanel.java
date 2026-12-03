package br.com.agenda.view;

import br.com.agenda.dao.Repositorio;
import br.com.agenda.model.Local;

import javax.swing.JTextField;
import java.util.List;

public class LocalPanel extends CadastroPanel<Local> {

    private final JTextField nome = new JTextField(30);
    private final JTextField endereco = new JTextField(30);
    private final JTextField responsavel = new JTextField(30);
    private final JTextField celular = new JTextField(30);
    private final JTextField email = new JTextField(30);

    public LocalPanel(Repositorio repositorio) {
        super(repositorio, "Local", "Endereço", "Responsável", "Celular", "E-mail");
        adicionarCampo("Nome do local:", nome);
        adicionarCampo("Endereço:", endereco);
        adicionarCampo("Nome do responsável:", responsavel);
        adicionarCampo("Celular do responsável:", celular);
        adicionarCampo("E-mail do responsável:", email);
        atualizar();
    }

    @Override
    protected List<Local> listar() {
        return repositorio.listarLocais();
    }

    @Override
    protected Object[] paraLinha(Local l) {
        return new Object[]{l.getNome(), l.getEndereco(), l.getNomeResponsavel(),
                l.getCelularResponsavel(), l.getEmailResponsavel()};
    }

    @Override
    protected Local lerFormulario() {
        return new Local(
                Validador.obrigatorio(nome, "nome do local"),
                Validador.obrigatorio(endereco, "endereço"),
                Validador.obrigatorio(responsavel, "nome do responsável"),
                Validador.celular(celular),
                Validador.email(email));
    }

    @Override
    protected void preencherFormulario(Local l) {
        nome.setText(l.getNome());
        endereco.setText(l.getEndereco());
        responsavel.setText(l.getNomeResponsavel());
        celular.setText(l.getCelularResponsavel());
        email.setText(l.getEmailResponsavel());
    }

    @Override
    protected void limparFormulario() {
        nome.setText("");
        endereco.setText("");
        responsavel.setText("");
        celular.setText("");
        email.setText("");
        nome.requestFocusInWindow();
    }
}
