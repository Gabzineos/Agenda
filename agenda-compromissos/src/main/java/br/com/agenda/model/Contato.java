package br.com.agenda.model;

public class Contato extends Registro {

    private static final long serialVersionUID = 1L;

    private final String nome;
    private final String celular;
    private final String email;

    public Contato(String nome, String celular, String email) {
        this.nome = nome;
        this.celular = celular;
        this.email = email;
    }

    public String getNome() { return nome; }
    public String getCelular() { return celular; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return nome; // texto exibido no JComboBox
    }
}
