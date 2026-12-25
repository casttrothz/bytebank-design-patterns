package bytebank.operacoes;

public class ConsultaSaldo implements Operacao {
    @Override
    public String executar(Pedido pedido) {
        return "Saldo da conta " + pedido.origem().getNumero() + ": " + pedido.origem().getSaldo();
    }
}
