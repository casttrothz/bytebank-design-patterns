package bytebank;



import bytebank.modelo.Conta;
import bytebank.modelo.TipoTransacao;
import bytebank.observer.AlertaSaqueGrande;
import bytebank.operacoes.OperacaoFactory;
import bytebank.operacoes.Pedido;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;


class ObserverTest {
    private final OperacaoFactory factory = new OperacaoFactory(Long.MAX_VALUE);

    @Test
    void extratoRegistraTransacoesNaOrdem() {
        Conta conta = new Conta("0001", "Bruce", 100);
        factory.criar("DEPOSITAR").executar(new Pedido(conta, null, 50));
        factory.criar("SACAR").executar(new Pedido(conta, null, 20));

        var transacoes = conta.getExtrato().getTransacoes();
        assertEquals(2, transacoes.size());
        assertEquals(TipoTransacao.DEPOSITO, transacoes.get(0).tipo());
        assertEquals(TipoTransacao.SAQUE, transacoes.get(1).tipo());
        assertEquals(130, transacoes.get(1).saldoApos());
    }

    @Test
    void operacaoQueFalhaNaoApareceNoExtrato() {
        Conta conta = new Conta("0001", "Bruce", 10);
        assertThrows(RuntimeException.class,
                () -> factory.criar("SACAR").executar(new Pedido(conta, null, 999)));
        assertTrue(conta.getExtrato().getTransacoes().isEmpty());
    }

    @Test
    void alertaDisparaSoParaSaqueGrande() {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        Conta conta = new Conta("0001", "Bruce", 5000);
        conta.adicionarOuvinte(new AlertaSaqueGrande(new PrintStream(buffer), 1000));

        factory.criar("SACAR").executar(new Pedido(conta, null, 999));
        assertEquals("", buffer.toString());

        factory.criar("SACAR").executar(new Pedido(conta, null, 1000));
        assertTrue(buffer.toString().contains("[ALERTA]"));

        buffer.reset();
        factory.criar("DEPOSITAR").executar(new Pedido(conta, null, 5000));
        assertEquals("", buffer.toString());
    }

    @Test
    void transferenciaGeraTransacaoNasDuasContas() {
        Conta a = new Conta("0001", "A", 100);
        Conta b = new Conta("0002", "B", 0);
        factory.criar("TRANSFERIR").executar(new Pedido(a, b, 30));
        assertEquals(TipoTransacao.TRANSFERENCIA_ENVIADA, a.getExtrato().getTransacoes().get(0).tipo());
        assertEquals(TipoTransacao.TRANSFERENCIA_RECEBIDA, b.getExtrato().getTransacoes().get(0).tipo());
    }
}
