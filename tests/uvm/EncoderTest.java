package uvm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Тесты машинного кода: байты совпадают с тестами спецификации УВМ.
 */
final class EncoderTest {
    private EncoderTest() {
    }

    static String bytes(String line) {
        return Encoder.toHex(Encoder.encode(AsmParserTest.parse(line).get(0)));
    }

    static void run() throws IOException {
        Check.equal("0x2A, 0x46, 0x04, 0x00", bytes("LOADC r12, 136"), "байты LOADC");
        Check.equal("0xD3, 0xF1, 0x16, 0x00", bytes("READ r3, [734]"), "байты READ");
        Check.equal("0xFA, 0xA2, 0x25, 0x00", bytes("WRITE [r1 + 180], r5"), "байты WRITE");
        Check.equal("0x2F, 0x10, 0x00, 0x00", bytes("BITREV r2, r0"), "байты BITREV");

        Path out = Files.createTempFile("spec", ".bin");
        int count = AssemblerCli.assemble(Path.of("tests/data/spec.asm"), out, false);
        Check.equal(4, count, "число команд в spec.asm");
        Check.equal("0x2A, 0x46, 0x04, 0x00, 0xD3, 0xF1, 0x16, 0x00, "
            + "0xFA, 0xA2, 0x25, 0x00, 0x2F, 0x10, 0x00, 0x00",
            Encoder.toHex(Files.readAllBytes(out)), "двоичный файл spec.bin");
        Files.delete(out);
    }
}
