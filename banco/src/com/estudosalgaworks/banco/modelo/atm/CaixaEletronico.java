package com.estudosalgaworks.banco.modelo.atm;

import com.estudosalgaworks.banco.modelo.Conta;
import com.estudosalgaworks.banco.modelo.pagamento.DocumentoEstornavel;
import com.estudosalgaworks.banco.modelo.pagamento.DocumentoPagavel;

public class CaixaEletronico {

    public void imprimirSaldo(Conta conta) {
        System.out.println("Conta: " + conta.getAgencia() + "/" + conta.getNumero());
        System.out.println("Titula: " + conta.getTitular().getNome());
        System.out.println("Saldo: " + conta.getSaldo());
        System.out.println("Saldo Disponível: " + conta.getSaldoDisponivel());
    }
    public void pagar(DocumentoPagavel documento, Conta conta) {
        if (documento.estaPago()) {
            throw new IllegalStateException("Documento ja está pago");
        }
        conta.sacar(documento.getValorTotal());
        documento.quitarPagamento();
    }
    public void estornarPagamento(DocumentoEstornavel documento, Conta conta) {

        if(!documento.estaPago()){
            throw new IllegalStateException("Documento não esta pago");
        }
        conta.depositar(documento.getValorTotal());
        documento.estornarPagamento();
    }
}
