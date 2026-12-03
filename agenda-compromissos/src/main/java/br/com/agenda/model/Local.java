package br.com.agenda.model;

public class Local extends Registro {

    private static final long serialVersionUID = 1L;

    private final String nome;
    private final String endereco;
    private final String nomeResponsavel;
    private final String celularResponsavel;
    private final String emailResponsavel;

    public Local(String nome, String endereco, String nomeResponsavel,
                 String celularResponsavel, String emailResponsavel) {
        this.nome = nome;
        this.endereco = endereco;
        this.nomeResponsavel = nomeResponsavel;
        this.celularResponsavel = celularResponsavel;
        this.emailResponsavel = emailResponsavel;
    }

    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
    public String getNomeResponsavel() { return nomeResponsavel; }
    public String getCelularResponsavel() { return celularResponsavel; }
    public String getEmailResponsavel() { return emailResponsavel; }

    @Override
    public String toString() {
        return nome;
    }
}
