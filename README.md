# ByteBank — Padrões de Projeto em Java

Projeto de estudo que simula operações bancárias (depósito, saque, transferência, saldo e extrato)
e usa **padrões de projeto clássicos** em Java puro, sem frameworks.
## Padrões aplicados

| Padrão | Onde está | Problema que resolve |
|---|---|---|
| **Strategy** | `operacoes/Operacao` e suas implementações | Cada operação é uma classe própria; adicionar uma nova não mexe nas outras. |
| **Factory** | `operacoes/OperacaoFactory` | Quem usa só informa o nome (`"SACAR"`); a fábrica escolhe a classe e monta as validações. |
| **Chain of Responsibility** | `validacao/` | Regras (valor positivo → saldo suficiente → limite) em elos independentes e reordenáveis. |
| **Observer** | `modelo/OuvinteDeTransacao`, `modelo/Extrato`, `observer/AlertaSaqueGrande` | A conta avisa quem estiver interessado a cada transação, sem conhecer os detalhes. |
| **Repository** | `repositorio/` | O resto do código não sabe se as contas estão em memória, arquivo ou banco. |

Também há **exceções próprias** (`excecoes/`) no lugar de mensagens de erro soltas em `String`.

## Estrutura

```
src/main/java/bytebank/
├── Main.java                 # ponto de entrada (menu ou --desafio)
├── cli/                      # MenuTerminal e ModoDesafio (só conversam com o usuário)
├── excecoes/                 # BancoException e suas filhas
├── modelo/                   # Conta, Extrato, Transacao, TipoTransacao
├── operacoes/                # Strategy + Factory
├── observer/                 # AlertaSaqueGrande
├── repositorio/              # ContaRepositorio + versão em memória
└── validacao/                # cadeia de validadores
src/test/java/bytebank/       # testes JUnit 5
```

## Como rodar

Precisa de **JDK 17 ou superior** (testado com JDK 25).

```bash
# compilar
mkdir -p out/main
javac -d out/main $(find src/main -name "*.java")

# menu interativo
java -cp out/main bytebank.Main

# formato dos desafios da DIO (uma linha: TIPO SALDO VALOR)
echo "SACAR 100 30" | java -cp out/main bytebank.Main --desafio
```

No Windows (PowerShell), liste os arquivos assim:
`javac -d out/main (Get-ChildItem -Recurse src/main -Filter *.java).FullName`

## Próximos passos

- [ ] Usar `BigDecimal` em vez de `int` para dinheiro (centavos).
- [ ] Zerar o limite de saídas a cada dia (usando `java.time.Clock`).
- [ ] Persistir as contas em arquivo (JSON/CSV) e depois em banco (SQLite/H2).
- [ ] Migrar para Maven/Gradle.
- [ ] API REST com Spring Boot expondo as operações.
- [ ] GitHub Actions rodando os testes a cada push.
