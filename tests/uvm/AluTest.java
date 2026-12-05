package uvm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Тесты команды bitreverse().
 */
final class AluTest {
    private static final int RESULTS = 300;

    private AluTest() {
    }

    static void run() throws IOException {
        Check.equal(0x80000000, Alu.bitReverse(1), "bitreverse(1)");
        Check.equal(0, Alu.bitReverse(0), "bitreverse(0)");
        Check.equal(-1, Alu.bitReverse(-1), "bitreverse(0xFFFFFFFF)");
        Check.equal(0x0000F00F, Alu.bitReverse(0xF00F0000), "bitreverse(0xF00F0000)");

        Machine m = MachineTest.execute("LOADC r3, 6\nBITREV r7, r3");
        Check.equal(6, m.register(3), "источник не меняется");
        Check.equal(0x60000000, m.register(7), "результат в приёмнике");
        Check.equal(0x80000000, MachineTest.execute("LOADC r5, 1\nBITREV r5, r5").register(5), "на месте");

        Machine program = MachineTest.execute(Files.readString(Path.of("tests/data/bitreverse.asm")));
        Check.equal(0x80000000, program.memory(RESULTS), "bitreverse(0x1) в памяти");
        Check.equal(0xF0000000, program.memory(RESULTS + 1), "bitreverse(0xF) в памяти");
        Check.equal(0xFF800000, program.memory(RESULTS + 2), "bitreverse(0x1FF) в памяти");
        Check.equal(0x1FF, program.memory(RESULTS + 3), "двойной bitreverse");
    }
}
