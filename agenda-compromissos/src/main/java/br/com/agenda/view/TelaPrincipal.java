package br.com.agenda.view;

import br.com.agenda.dao.Repositorio;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal(Repositorio repositorio) {
        super("Agenda de Compromissos");

        JTabbedPane abas = new JTabbedPane();
        CompromissoPanel compromissos = new CompromissoPanel(repositorio);
        abas.addTab("Contatos", new ContatoPanel(repositorio));
        abas.addTab("Locais", new LocalPanel(repositorio));
        abas.addTab("Compromissos", compromissos);
        abas.addChangeListener(e -> {
            // Ao abrir a aba, carrega contatos e locais mais recentes
            if (abas.getSelectedComponent() == compromissos) {
                compromissos.atualizar();
            }
        });

        add(abas);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(820, 580);
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }
}
