package com.estudosalgaworks.banco.app;

import com.estudosalgaworks.banco.modelo.Conta;
import com.estudosalgaworks.banco.modelo.Pessoa;
import com.estudosalgaworks.banco.modelo.pagamento.Banco;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Principal4 {
    public static void main(String[] args) {
        Banco banco = new Banco();

        List<Pessoa> titulares = banco.getContas().stream()
                .map(Conta::getTitular)
                .distinct()
                .collect(Collectors.toList());
        System.out.println(titulares);

        BigDecimal saldoTotal = banco.getContas().stream()
                        .map(Conta::getSaldo)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println(saldoTotal);

        banco.getContas().stream()
                .filter(conta -> conta.getSaldo().compareTo(new BigDecimal("50")) > 0)
                .filter(conta -> conta.getNumero() > 200)
                .map(Conta::getTitular)
                .forEach(System.out::println);


//      banco.getContas().stream()
//                .filter(conta -> conta.getSaldo().compareTo(new BigDecimal("50")) > 0)
//            .filter(conta -> conta.getNumero() > 200)
//            .sorted(Comparator.comparingInt(Conta::getNumero))
//            .forEach(conta -> {
//        System.out.println(conta.getAgencia() + "/" + conta.getNumero()
//                + "=" + conta.getSaldo());});
}
}
