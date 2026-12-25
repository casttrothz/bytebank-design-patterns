package bytebank.operacoes;

import bytebank.excecoes.ContaNaoEncontradaException;
import bytebank.excecoes.OperacaoInvalidaException;
import bytebank.modelo.TipoTransacao;
import bytebank.validacao.Validador;

public class Pix implements Operacao {
    private final Validador validacao;

    public Pix(Validador validacao) {
        this.validacao = validacao;
    }

    @Override
    public String executar(Pedido pedido) {
        if (pedido.destino() == null) {
            throw new ContaNaoEncontradaException("(destino nao informado)");
        }
        if (pedido.destino() == pedido.origem()) {
            throw new OperacaoInvalidaException("pix para a propria conta");
        }
        validacao.validar(pedido.origem(), pedido.valor());
        pedido.origem().debitar(pedido.valor(), TipoTransacao.PIX_ENVIADO);
        pedido.destino().creditar(pedido.valor(), TipoTransacao.PIX_RECEBIDO);
        return "Pix realizado. Saldo da origem: " + pedido.origem().getSaldo();
    }
}