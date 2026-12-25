package bytebank.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Conta {
    private final String numero;
    private final String titular;
    private int saldo;
    private long totalDebitado;
    private final Extrato extrato = new Extrato();
    private final List<OuvinteDeTransacao> ouvintes = new ArrayList<>();

    public Conta(String numero, String titular, int saldoInicial) {
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("saldo inicial nao pode ser negativo");
        }
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.ouvintes.add(extrato);
    }

    public void creditar(int valor, TipoTransacao tipo) {
        saldo += valor;
        notificar(tipo, valor);
    }

    public void debitar(int valor, TipoTransacao tipo) {
        saldo -= valor;
        totalDebitado += valor;
        notificar(tipo, valor);
    }

    public void adicionarOuvinte(OuvinteDeTransacao ouvinte) {
        ouvintes.add(ouvinte);
    }

    private void notificar(TipoTransacao tipo, int valor) {
        Transacao t = new Transacao(numero, tipo, valor, saldo, LocalDateTime.now());
        for (OuvinteDeTransacao ouvinte : ouvintes) {
            ouvinte.aoOcorrer(t);
        }
    }

    public String getNumero() { return numero; }
    public String getTitular() { return titular; }
    public int getSaldo() { return saldo; }
    public long getTotalDebitado() { return totalDebitado; }
    public Extrato getExtrato() { return extrato; }
}
