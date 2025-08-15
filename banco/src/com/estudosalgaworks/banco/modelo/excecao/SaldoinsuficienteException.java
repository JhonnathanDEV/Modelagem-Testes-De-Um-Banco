package com.estudosalgaworks.banco.modelo.excecao;

public class SaldoinsuficienteException extends RuntimeException {
    public SaldoinsuficienteException(String message) {
        super(message);
    }
}
