package bytebank;

import bytebank.cli.ModoDesafio;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;


/** Garante que o projeto continua respondendo como os desafios da DIO esperam. */
class ModoDesafioTest {
    @ParameterizedTest(name = "{0} => {1}")
    @CsvSource(delimiter = '|', value = {
            "DEPOSITAR 100 50 | OK 150",
            "SACAR 100 30 | OK 70",
            "SACAR 100 100 | OK 0",
            "SACAR 100 150 | ERRO: SALDO INSUFICIENTE",
            "SACAR 100 0 | ERRO: VALOR INVALIDO",
            "DEPOSITAR 100 -10 | ERRO: VALOR INVALIDO",
            "PIX 100 10 | ERRO: OPERACAO INVALIDA",
            "PIX 100 0 | ERRO: OPERACAO INVALIDA",
            "SACAR 100000 99999 | OK 1"
    })
    void respostasDoDesafio(String entrada, String esperado) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        ModoDesafio.executar(new ByteArrayInputStream(entrada.trim().getBytes()), new PrintStream(buffer));
        assertEquals(esperado.trim(), buffer.toString().trim());
    }
}
