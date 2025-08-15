package com.estudosalgaworks.banco.app;

import com.estudosalgaworks.banco.modelo.*;
import com.estudosalgaworks.banco.modelo.atm.CaixaEletronico;
import com.estudosalgaworks.banco.modelo.excecao.SaldoinsuficienteException;
import com.estudosalgaworks.banco.modelo.pagamento.Boleto;
import com.estudosalgaworks.banco.modelo.pagamento.DocumentoPagavel;
import com.estudosalgaworks.banco.modelo.pagamento.Holerite;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Principal {
    public static void main(String[] args){

        Pessoa titular1 = new Pessoa();
        titular1.setNome("Jhonn");
        titular1.setDocumento("23456789");
        titular1.setRendimentoAnual(new BigDecimal(15000));
        titular1.setTipo(TipoPessoa.JURIDICA);

        titular1.setDataUltimaAtualizacao(LocalDateTime.parse("2023-06-27T13:20:00"));
        System.out.println(titular1.getDataUltimaAtualizacao());


        Pessoa titular2 = new Pessoa();
        titular2.setNome("Gab");
        titular2.setDocumento("234567");

        CaixaEletronico caixaEletronico = new CaixaEletronico();

        ContaInvestimento minhaConta = new ContaInvestimento(titular1, 234, 23466);
        ContaEspecial suaConta = new ContaEspecial(titular2, 234, 23455, new BigDecimal(1000));

        try {
            minhaConta.depositar(new BigDecimal(30000));
            minhaConta.sacar(new BigDecimal(1000), new BigDecimal(100));
            minhaConta.creditarRendimentos(new BigDecimal(0.8));
            minhaConta.debitarTarifaMensal();

            suaConta.depositar(new BigDecimal(15000));
            suaConta.sacar(new BigDecimal(15500));
            suaConta.debitarTarifaMensal();

            Boleto boletoEscola = new Boleto(titular2, new BigDecimal(35000));
            Holerite salarioFuncionario = new Holerite(titular2, new BigDecimal(100), 160);

            caixaEletronico.pagar(boletoEscola, minhaConta);
            caixaEletronico.pagar(salarioFuncionario, minhaConta);

            caixaEletronico.estornarPagamento(boletoEscola, minhaConta);

            boletoEscola.imprimirRecibo();
            salarioFuncionario.imprimirRecibo();

            System.out.println("Boleto pago: " + boletoEscola.estaPago());
            System.out.println("Salário pago: " + salarioFuncionario.estaPago());
        } catch (SaldoinsuficienteException e) {
            System.out.println("Erro ao executar operação na conta: " + e.getMessage());
        }

        caixaEletronico.imprimirSaldo(minhaConta);
        System.out.println();
        caixaEletronico.imprimirSaldo(suaConta);


  //      minhaConta.creditarRendimentos(0.8);

  //      System.out.println("Titular: " + minhaConta.getTitular().getNome());
  //      System.out.println("Saldo: " + minhaConta.getSaldo());

   //     System.out.println("Titular: " + suaConta.getTitular().getNome());
   //     System.out.println("Saldo: " + suaConta.getSaldo());
    }
}
