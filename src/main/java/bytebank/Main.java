package bytebank;

import bytebank.cli.MenuTerminal;
import bytebank.cli.ModoDesafio;
import bytebank.operacoes.OperacaoFactory;
import bytebank.repositorio.ContaRepositorioEmMemoria;


public class Main {
    private static final long LIMITE_DE_SAIDAS = 5000;
    private static final int LIMIAR_DE_ALERTA = 1000;

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--desafio")) {
            ModoDesafio.executar(System.in, System.out);
            return;
        }
        new MenuTerminal(System.in, System.out,
                new ContaRepositorioEmMemoria(),
                new OperacaoFactory(LIMITE_DE_SAIDAS),
                LIMIAR_DE_ALERTA).executar();
    }
}
