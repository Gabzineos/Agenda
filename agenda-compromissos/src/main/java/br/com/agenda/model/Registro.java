package br.com.agenda.model;

import java.io.Serializable;

/** Classe base de tudo que é cadastrado: possui um identificador. */
public abstract class Registro implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id; // 0 = ainda não foi salvo

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
