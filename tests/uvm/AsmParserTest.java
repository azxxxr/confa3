package uvm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Тесты разбора: поля команд совпадают с тестами спецификации УВМ.
 */
final class AsmParserTest {
    private AsmParserTest() {
    }

    static List<Instruction> parse(String source) {
        return new AsmParser().parse(source);
    }

    static String fields(String line) {
        return parse(line).get(0).toFields();
    }

    static void run() throws IOException {
        Check.equal("A=42, B=12, C=136", fields("LOADC r12, 136"), "LOADC из спецификации");
        Check.equal("A=83, B=3, C=734", fields("READ r3, [734]"), "READ из спецификации");
        Check.equal("A=122, B=5, C=180, D=1", fields("WRITE [r1 + 180], r5"), "WRITE из спецификации");
        Check.equal("A=47, B=0, C=2", fields("BITREV r2, r0"), "BITREV из спецификации");

        Check.equal("A=122, B=7, C=0, D=3", fields("write [r3], r7"), "WRITE без смещения");
        Check.equal("A=42, B=1, C=255", fields("loadc r1, 0xFF"), "шестнадцатеричная константа");
        Check.equal(2, parse("; c\n\nLOADC r1, 1 ; x\nBITREV r2, r1\n").size(), "комментарии и пустые строки");

        List<String> spec = parse(Files.readString(Path.of("tests/data/spec.asm"))).stream()
            .map(Instruction::toFields).toList();
        Check.equal(List.of("A=42, B=12, C=136", "A=83, B=3, C=734",
            "A=122, B=5, C=180, D=1", "A=47, B=0, C=2"), spec, "файл tests/data/spec.asm");

        Check.throwsError(AsmException.class, () -> parse("JUMP r1"), "неизвестная мнемоника");
        Check.throwsError(AsmException.class, () -> parse("LOADC r16, 1"), "регистр вне диапазона");
        Check.throwsError(AsmException.class, () -> parse("LOADC r1, 512"), "константа больше 9 бит");
        Check.throwsError(AsmException.class, () -> parse("READ r1, 5"), "адрес без скобок");
    }
}
