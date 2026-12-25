package bytebank.repositorio;

import bytebank.modelo.Conta;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class ContaRepositorioEmMemoria implements ContaRepositorio {
    private final Map<String, Conta> contas = new LinkedHashMap<>();

    @Override
    public void salvar(Conta conta) {
        contas.put(conta.getNumero(), conta);
    }

    @Override
    public Optional<Conta> buscar(String numero) {
        return Optional.ofNullable(contas.get(numero == null ? null : numero.trim()));
    }

    @Override
    public String proximoNumero() {
        return String.format("%04d", contas.size() + 1);
    }
}
