package com.mycompany.elaboraciondeactividadesdelaorganizacion.Modelo.exception;

import javax.swing.JTextArea;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.AttributeSet;

public class ExceptionUnNumero  extends DocumentFilter {
  private JTextArea mensaje;
    private String complemento;

    public ExceptionUnNumero(String complemento, JTextArea mensaje) {
        this.complemento = complemento;
        this.mensaje = mensaje;
    }

    @Override
    public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
        int largoactual = fb.getDocument().getLength();
        if (string.matches("[0-9]*") && (largoactual+string.length() <= 1)) {
            super.insertString(fb, offset, string, attr);
            String base = mensaje.getText();
            mensaje.setText("\nTipo de correcto para " + complemento);
        } else {
            String base = mensaje.getText();
            mensaje.setText(base+"\nNo esta permitido escribir texto, solo un numeros para " + complemento);
        }
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
        int largoactual = fb.getDocument().getLength();
        int largoresultante = largoactual - length + text.length();
        if (text.matches("[0-9]*") && largoresultante <= 1) {
            super.replace(fb, offset, length, text, attrs);
            String base = mensaje.getText();
            mensaje.setText(base+"\nTipo de correcto para " + complemento);
        } else {
            String base = mensaje.getText();
            mensaje.setText("\nNo esta permitido escribir texto, solo un numeros para " + complemento);
        }
    }
}
