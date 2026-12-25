package bytebank.operacoes;

import bytebank.excecoes.ContaNaoEncontradaException;
import bytebank.excecoes.OperacaoInvalidaException;
import bytebank.modelo.TipoTransacao;
import bytebank.validacao.Validador;

public class Transferencia implements Operacao {
    private final Validador validacao;

    public Transferencia(Validador validacao) {
        this.validacao = validacao;
    }

    @Override
    public String executar(Pedido pedido) {
        if (pedido.destino() == null) {
            throw new ContaNaoEncontradaException("(destino nao informado)");
        }
        if (pedido.destino() == pedido.origem()) {
            throw new OperacaoInvalidaException("transferencia para a propria conta");
        }
        // valida ANTES de mexer em qualquer conta: se falhar, nada muda
        validacao.validar(pedido.origem(), pedido.valor());
        pedido.origem().debitar(pedido.valor(), TipoTransacao.TRANSFERENCIA_ENVIADA);
        pedido.destino().creditar(pedido.valor(), TipoTransacao.TRANSFERENCIA_RECEBIDA);
        return "Transferencia realizada. Saldo da origem: " + pedido.origem().getSaldo();
    }
}
