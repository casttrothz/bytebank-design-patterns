package bytebank.operacoes;

import bytebank.modelo.Conta;

public record Pedido(Conta origem, Conta destino, int valor) {
}
