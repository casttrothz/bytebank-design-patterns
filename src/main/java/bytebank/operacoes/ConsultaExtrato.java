package bytebank.operacoes;

public class ConsultaExtrato implements Operacao {
    @Override
    public String executar(Pedido pedido) {
        return pedido.origem().getExtrato().formatar();
    }
}
