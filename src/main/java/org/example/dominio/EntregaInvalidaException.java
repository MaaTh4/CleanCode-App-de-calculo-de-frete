package org.example.dominio;

public class EntregaInvalidaException extends RuntimeException {
    public EntregaInvalidaException(String mensagem) {
        super(mensagem);
    }
}
