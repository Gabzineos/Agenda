package br.com.agenda.model;

import java.time.LocalDateTime;

public class Compromisso extends Registro {

    private static final long serialVersionUID = 1L;

    // Guarda apenas os ids: assim, ao editar um contato ou local,
    // o compromisso já mostra os dados atualizados.
    private final int contatoId;
    private final int localId;
    private final LocalDateTime dataHora;
    private final String observacao;

    public Compromisso(int contatoId, int localId, LocalDateTime dataHora, String observacao) {
        this.contatoId = contatoId;
        this.localId = localId;
        this.dataHora = dataHora;
        this.observacao = observacao;
    }

    public int getContatoId() { return contatoId; }
    public int getLocalId() { return localId; }
    public LocalDateTime getDataHora() { return dataHora; }
    public String getObservacao() { return observacao; }
}
