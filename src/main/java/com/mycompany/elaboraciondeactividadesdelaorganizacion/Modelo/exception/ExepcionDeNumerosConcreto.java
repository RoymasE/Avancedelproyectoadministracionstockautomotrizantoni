package com.mycompany.elaboraciondeactividadesdelaorganizacion.Modelo.exception;

import javax.swing.JTextArea;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class ExepcionDeNumerosConcreto extends DocumentFilter {

    private JTextArea mensaje;
    private String complemento;

    public ExepcionDeNumerosConcreto(String complemento, JTextArea mensaje) {
        this.complemento = complemento;
        this.mensaje = mensaje;
    }

    @Override
    public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
        if (string.matches("[0-9]*")) {
            super.insertString(fb, offset, string, attr);
            String base = mensaje.getText();
            mensaje.setText("\nTipo de correcto para " + complemento);
        } else {
            String base = mensaje.getText();
            mensaje.setText(base+"\nNo esta permitido escribir texto, solo numeros para " + complemento);
        }
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
        if (text.matches("[0-9]*")) {
            super.replace(fb, offset, length, text, attrs);
            String base = mensaje.getText();
            mensaje.setText(base+"\nTipo de correcto para " + complemento);
        } else {
            String base = mensaje.getText();
            mensaje.setText("\nNo esta permitido escribir texto, solo numeros para " + complemento);
        }
    }
}
