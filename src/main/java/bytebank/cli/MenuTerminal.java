package bytebank.cli;

import bytebank.excecoes.BancoException;
import bytebank.modelo.Conta;
import bytebank.observer.AlertaSaqueGrande;
import bytebank.operacoes.OperacaoFactory;
import bytebank.operacoes.Pedido;
import bytebank.repositorio.ContaRepositorio;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Menu interativo no terminal. Só conversa com o usuário; as regras estão nas outras camadas. */
public class MenuTerminal {
    private final Scanner entrada;
    private final PrintStream saida;
    private final ContaRepositorio repositorio;
    private final OperacaoFactory factory;
    private final int limiarDeAlerta;

    public MenuTerminal(InputStream entrada, PrintStream saida, ContaRepositorio repositorio,
                        OperacaoFactory factory, int limiarDeAlerta) {
        this.entrada = new Scanner(entrada);
        this.saida = saida;
        this.repositorio = repositorio;
        this.factory = factory;
        this.limiarDeAlerta = limiarDeAlerta;
    }

    public void executar() {
        saida.println("=== ByteBank ===");
        boolean continuar = true;
        try {
            while (continuar) {
                imprimirMenu();
                String opcao = ler("Escolha: ").trim();
                try {
                    continuar = tratar(opcao);
                } catch (NumberFormatException e) {
                    saida.println("ERRO: informe apenas numeros inteiros");
                } catch (BancoException | IllegalArgumentException e) {
                    saida.println("ERRO: " + e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            saida.println();
            saida.println("Entrada encerrada.");
        }
        saida.println("Ate logo!");
    }

    private void imprimirMenu() {
        saida.println();
        saida.println("1) Criar conta   2) Depositar   3) Sacar");
        saida.println("4) Transferir    5) Saldo       6) Extrato   7) Pix   0) Sair");
    }

    private boolean tratar(String opcao) {
        switch (opcao) {
            case "1" -> criarConta();
            case "2" -> operar("DEPOSITAR", false, true);
            case "3" -> operar("SACAR", false, true);
            case "4" -> operar("TRANSFERIR", true, true);
            case "5" -> operar("SALDO", false, false);
            case "6" -> operar("EXTRATO", false, false);
            case "7" -> operar("PIX", true, true);
            case "0" -> {
                return false;
            }
            default -> saida.println("Opcao invalida.");
        }
        return true;
    }

    private void criarConta() {
        String titular = ler("Nome do titular: ").trim();
        int saldoInicial = Integer.parseInt(ler("Saldo inicial: ").trim());
        Conta conta = new Conta(repositorio.proximoNumero(), titular, saldoInicial);
        conta.adicionarOuvinte(new AlertaSaqueGrande(saida, limiarDeAlerta));
        repositorio.salvar(conta);
        saida.println("Conta criada. Numero: " + conta.getNumero());
    }

    private void operar(String tipo, boolean pedeDestino, boolean pedeValor) {
        Conta origem = repositorio.buscarOuFalhar(ler("Numero da conta: "));
        Conta destino = pedeDestino ? repositorio.buscarOuFalhar(ler("Conta de destino: ")) : null;
        int valor = pedeValor ? Integer.parseInt(ler("Valor: ").trim()) : 0;
        saida.println(factory.criar(tipo).executar(new Pedido(origem, destino, valor)));
    }

    private String ler(String pergunta) {
        saida.print(pergunta);
        saida.flush();
        return entrada.nextLine();
    }
}
