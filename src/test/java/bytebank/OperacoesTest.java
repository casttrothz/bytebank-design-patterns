package bytebank;


import bytebank.excecoes.*;
import bytebank.modelo.Conta;
import bytebank.operacoes.OperacaoFactory;
import bytebank.operacoes.Pedido;


class OperacoesTest {
    private OperacaoFactory factory;
    private Conta conta;

    @BeforeEach
    void preparar() {
        factory = new OperacaoFactory(5000);
        conta = new Conta("0001", "Bruce", 100);
    }

    private String rodar(String tipo, Conta origem, Conta destino, int valor) {
        return factory.criar(tipo).executar(new Pedido(origem, destino, valor));
    }

    @Test
    void depositoValidoSomaNoSaldo() {
        rodar("DEPOSITAR", conta, null, 50);
        assertEquals(150, conta.getSaldo());
    }

    @Test
    void depositoComValorZeroOuNegativoFalha() {
        assertThrows(ValorInvalidoException.class, () -> rodar("DEPOSITAR", conta, null, 0));
        assertThrows(ValorInvalidoException.class, () -> rodar("DEPOSITAR", conta, null, -5));
        assertEquals(100, conta.getSaldo());
    }

    @Test
    void saqueValidoSubtraiDoSaldo() {
        rodar("SACAR", conta, null, 30);
        assertEquals(70, conta.getSaldo());
    }

    @Test
    void saqueDoSaldoInteiroEhPermitido() {
        rodar("SACAR", conta, null, 100);
        assertEquals(0, conta.getSaldo());
    }

    @Test
    void saqueMaiorQueSaldoFalhaESaldoNaoMuda() {
        assertThrows(SaldoInsuficienteException.class, () -> rodar("SACAR", conta, null, 150));
        assertEquals(100, conta.getSaldo());
    }

    @Test
    void saqueComValorInvalidoFalha() {
        assertThrows(ValorInvalidoException.class, () -> rodar("SACAR", conta, null, 0));
    }

    @Test
    void transferenciaMoveDinheiroEntreContas() {
        Conta destino = new Conta("0002", "Alfred", 10);
        rodar("TRANSFERIR", conta, destino, 40);
        assertEquals(60, conta.getSaldo());
        assertEquals(50, destino.getSaldo());
    }

    @Test
    void transferenciaSemSaldoNaoAlteraNenhumaConta() {
        Conta destino = new Conta("0002", "Alfred", 10);
        assertThrows(SaldoInsuficienteException.class, () -> rodar("TRANSFERIR", conta, destino, 500));
        assertEquals(100, conta.getSaldo());
        assertEquals(10, destino.getSaldo());
    }

    @Test
    void transferenciaParaAPropriaContaEhRecusada() {
        assertThrows(OperacaoInvalidaException.class, () -> rodar("TRANSFERIR", conta, conta, 10));
    }

    @Test
    void transferenciaSemDestinoFalha() {
        assertThrows(ContaNaoEncontradaException.class, () -> rodar("TRANSFERIR", conta, null, 10));
    }

    @Test
    void limiteDeSaidasEhAplicadoDeFormaAcumulada() {
        OperacaoFactory comLimite = new OperacaoFactory(100);
        Conta rica = new Conta("0003", "Wayne", 1000);
        comLimite.criar("SACAR").executar(new Pedido(rica, null, 60));
        assertThrows(LimiteExcedidoException.class,
                () -> comLimite.criar("SACAR").executar(new Pedido(rica, null, 50)));
        assertEquals(940, rica.getSaldo());
    }

    @Test
    void tipoDesconhecidoOuNuloEhRecusado() {
        assertThrows(OperacaoInvalidaException.class, () -> factory.criar("PIX"));
        assertThrows(OperacaoInvalidaException.class, () -> factory.criar("sacar")); // exato, como nos desafios
        assertThrows(OperacaoInvalidaException.class, () -> factory.criar(null));
    }

    @Test
    void consultaDeSaldoMostraOSaldoAtual() {
        assertTrue(rodar("SALDO", conta, null, 0).contains("100"));
    }
    @Test
    void pixMoveDinheiroEntreContas() {
    Conta destino = new Conta("0002", "Alfred", 10);
    rodar("PIX", conta, destino, 40);
    assertEquals(60, conta.getSaldo());
    assertEquals(50, destino.getSaldo());
}

    @Test
    void pixSemSaldoNaoAlteraNenhumaConta() {
    Conta destino = new Conta("0002", "Alfred", 10);
    assertThrows(SaldoInsuficienteException.class, () -> rodar("PIX", conta, destino, 500));
    assertEquals(100, conta.getSaldo());
    assertEquals(10, destino.getSaldo());
}
}
