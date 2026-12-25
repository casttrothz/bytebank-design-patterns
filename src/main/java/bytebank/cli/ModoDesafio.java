package bytebank.cli;

import bytebank.excecoes.BancoException;
import bytebank.excecoes.SaldoInsuficienteException;
import bytebank.excecoes.ValorInvalidoException;
import bytebank.modelo.Conta;
import bytebank.operacoes.OperacaoFactory;
import bytebank.operacoes.Pedido;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

public final class ModoDesafio {
    private ModoDesafio() {
    }

    public static void executar(InputStream entrada, PrintStream saida) {
        Scanner scanner = new Scanner(entrada);
        String tipo = scanner.next();
        int saldoInicial = scanner.nextInt();
        int valor = scanner.nextInt();
        saida.println(processar(tipo, saldoInicial, valor));
    }

    public static String processar(String tipo, int saldoInicial, int valor) {
        if (!tipo.equals("DEPOSITAR") && !tipo.equals("SACAR")) {
            return "ERRO: OPERACAO INVALIDA";
        }
        Conta conta = new Conta("0001", "Desafio", saldoInicial);
        OperacaoFactory factory = new OperacaoFactory(Long.MAX_VALUE); // sem limite no desafio
        try {
            factory.criar(tipo).executar(new Pedido(conta, null, valor));
            return "OK " + conta.getSaldo();
        } catch (ValorInvalidoException e) {
            return "ERRO: VALOR INVALIDO";
        } catch (SaldoInsuficienteException e) {
            return "ERRO: SALDO INSUFICIENTE";
        } catch (BancoException e) {
            return "ERRO: " + e.getMessage().toUpperCase();
        }
    }
}
