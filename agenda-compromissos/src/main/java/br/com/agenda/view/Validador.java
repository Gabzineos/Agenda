package br.com.agenda.view;

import javax.swing.text.JTextComponent;

final class Validador {

    private Validador() {
    }

    static String obrigatorio(JTextComponent campo, String nome) {
        String texto = campo.getText().trim();
        if (texto.isEmpty()) {
            campo.requestFocusInWindow();
            throw new IllegalArgumentException("Informe o campo: " + nome);
        }
        return texto;
    }

    static String celular(JTextComponent campo) {
        String texto = obrigatorio(campo, "celular");
        int digitos = texto.replaceAll("\\D", "").length();
        if (!texto.matches("[0-9()+\\- ]+") || digitos < 10 || digitos > 13) {
            throw new IllegalArgumentException("Celular inválido. Informe com DDD, ex.: (11) 91234-5678");
        }
        return texto;
    }

    static String email(JTextComponent campo) {
        String texto = obrigatorio(campo, "e-mail");
        if (!texto.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            throw new IllegalArgumentException("E-mail inválido.");
        }
        return texto;
    }
}
