package bytebank;



import bytebank.cli.MenuTerminal;
import bytebank.operacoes.OperacaoFactory;
import bytebank.repositorio.ContaRepositorioEmMemoria;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;


class MenuTerminalTest {
    private String rodar(String... linhas) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        String entrada = String.join("\n", linhas) + "\n";
        new MenuTerminal(new ByteArrayInputStream(entrada.getBytes()), new PrintStream(buffer),
                new ContaRepositorioEmMemoria(), new OperacaoFactory(5000), 1000).executar();
        return buffer.toString();
    }

    @Test
    void fluxoCompletoCriaContaDepositaESaca() {
        String saida = rodar("1", "Bruce", "100", "2", "0001", "50", "3", "0001", "30", "5", "0001", "0");
        assertTrue(saida.contains("Conta criada. Numero: 0001"));
        assertTrue(saida.contains("Deposito realizado. Saldo: 150"));
        assertTrue(saida.contains("Saque realizado. Saldo: 120"));
        assertTrue(saida.contains("Saldo da conta 0001: 120"));
    }

    @Test
    void erroDeNegocioNaoDerrubaOMenu() {
        String saida = rodar("1", "Bruce", "10", "3", "0001", "999", "5", "0001", "0");
        assertTrue(saida.contains("ERRO: saldo insuficiente"));
        assertTrue(saida.contains("Saldo da conta 0001: 10"));
    }

    @Test
    void entradaInvalidaEhTratada() {
        String saida = rodar("abc", "1", "Bruce", "dez", "9", "0");
        assertTrue(saida.contains("Opcao invalida."));
        assertTrue(saida.contains("ERRO: informe apenas numeros inteiros"));
    }

    @Test
    void contaInexistenteEhInformada() {
        String saida = rodar("5", "9999", "0");
        assertTrue(saida.contains("ERRO: conta nao encontrada: 9999"));
    }

    @Test
    void fimDaEntradaEncerraSemErro() {
        String saida = rodar("1");
        assertTrue(saida.contains("Entrada encerrada."));
    }
}
