package com.mycompany.elaboraciondeactividadesdelaorganizacion.Modelo.exception;

import javax.swing.JTextArea;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.AttributeSet;

public class ExceptionDoubles extends DocumentFilter {
//Excepciones de doubles 

    private JTextArea mensaje;
    private String complemento;

    public ExceptionDoubles(String complemento, JTextArea mensaje) {
        this.complemento = complemento;
        this.mensaje = mensaje;
    }

    @Override
    public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
        String textoresultante = construirtextoresultante(fb, offset, 0, string);
        if (esValido(textoresultante)) {
            super.insertString(fb, offset, string, attr);
            String base = mensaje.getText();
            mensaje.setText("\nTipo de correcto para " + complemento);
        } else {
            String base = mensaje.getText();
            mensaje.setText(base + "\nNo esta permitido escribir texto, solo numeros enteros o doubles para " + complemento);
        }
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
        String textoresultante = construirtextoresultante(fb, offset, length, text);
        if (esValido(textoresultante)) {
            super.replace(fb, offset, length, text, attrs);
            String base = mensaje.getText();
            mensaje.setText(base + "\nTipo de correcto para " + complemento);
        } else {
            String base = mensaje.getText();
            mensaje.setText("\nNo esta permitido escribir texto, solo numeros enteros o doubles para " + complemento);
        }
    }

    private String construirtextoresultante(FilterBypass fb, int offset, int length, String textoNuevo) throws BadLocationException {
        String TextoActual = fb.getDocument().getText(0, fb.getDocument().getLength());
        return TextoActual.substring(0, offset) + textoNuevo + TextoActual.substring(offset + length);

    }

    private boolean esValido(String texto) {
        return texto.isEmpty() || texto.matches("\\d*\\.?\\d*");

    }

}
