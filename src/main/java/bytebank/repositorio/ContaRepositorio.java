package bytebank.repositorio;

import bytebank.excecoes.ContaNaoEncontradaException;
import bytebank.modelo.Conta;
import java.util.Optional;


public interface ContaRepositorio {
    void salvar(Conta conta);

    Optional<Conta> buscar(String numero);

    String proximoNumero();

    default Conta buscarOuFalhar(String numero) {
        return buscar(numero).orElseThrow(() -> new ContaNaoEncontradaException(numero));
    }
}
