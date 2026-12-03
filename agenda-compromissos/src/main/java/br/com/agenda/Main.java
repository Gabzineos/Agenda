package br.com.agenda;

import br.com.agenda.dao.Repositorio;
import br.com.agenda.view.TelaPrincipal;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Se não for possível, mantém o visual padrão do Java
            }
            try {
                Repositorio repositorio = new Repositorio(Path.of("dados", "agenda.dat"));
                new TelaPrincipal(repositorio).setVisible(true);
            } catch (RuntimeException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
