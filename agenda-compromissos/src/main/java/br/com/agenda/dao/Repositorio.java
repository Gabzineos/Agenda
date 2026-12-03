package br.com.agenda.dao;

import br.com.agenda.model.Compromisso;
import br.com.agenda.model.Contato;
import br.com.agenda.model.Local;
import br.com.agenda.model.Registro;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Mantém os cadastros em memória e grava tudo em um arquivo. */
public class Repositorio {

    private static class Dados implements Serializable {
        private static final long serialVersionUID = 1L;
        private int ultimoId;
        private final ArrayList<Registro> registros = new ArrayList<>();
    }

    private final Path arquivo;
    private final Dados dados;

    public Repositorio(Path arquivo) {
        this.arquivo = arquivo;
        this.dados = carregar();
    }

    public List<Contato> listarContatos() {
        return listar(Contato.class).stream()
                .sorted(Comparator.comparing(Contato::getNome, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<Local> listarLocais() {
        return listar(Local.class).stream()
                .sorted(Comparator.comparing(Local::getNome, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<Compromisso> listarCompromissos() {
        return listar(Compromisso.class).stream()
                .sorted(Comparator.comparing(Compromisso::getDataHora))
                .toList();
    }

    public Contato buscarContato(int id) {
        return listar(Contato.class).stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    public Local buscarLocal(int id) {
        return listar(Local.class).stream().filter(l -> l.getId() == id).findFirst().orElse(null);
    }

    /** Inclui (id 0) ou altera (id já existente) um registro. */
    public void salvar(Registro registro) {
        if (registro.getId() == 0) {
            registro.setId(++dados.ultimoId);
        } else {
            dados.registros.removeIf(r -> r.getId() == registro.getId());
        }
        dados.registros.add(registro);
        gravar();
    }

    /** Exclui um registro, impedindo apagar contato ou local que está em uso. */
    public void excluir(Registro registro) {
        boolean emUso = listar(Compromisso.class).stream().anyMatch(c ->
                (registro instanceof Contato && c.getContatoId() == registro.getId())
                || (registro instanceof Local && c.getLocalId() == registro.getId()));
        if (emUso) {
            throw new IllegalStateException(
                    "Não é possível excluir: existe compromisso usando este cadastro.");
        }
        dados.registros.removeIf(r -> r.getId() == registro.getId());
        gravar();
    }

    private <T extends Registro> List<T> listar(Class<T> tipo) {
        return dados.registros.stream().filter(tipo::isInstance).map(tipo::cast).toList();
    }

    private Dados carregar() {
        if (!Files.exists(arquivo)) {
            return new Dados();
        }
        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(arquivo))) {
            return (Dados) entrada.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Não foi possível ler o arquivo " + arquivo.toAbsolutePath(), e);
        }
    }

    private void gravar() {
        try {
            Path destino = arquivo.toAbsolutePath();
            Files.createDirectories(destino.getParent());
            // Grava em um temporário primeiro para não corromper os dados em caso de falha
            Path temporario = destino.resolveSibling(destino.getFileName() + ".tmp");
            try (ObjectOutputStream saida = new ObjectOutputStream(Files.newOutputStream(temporario))) {
                saida.writeObject(dados);
            }
            Files.move(temporario, destino, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new UncheckedIOException("Não foi possível gravar os dados.", e);
        }
    }
}
