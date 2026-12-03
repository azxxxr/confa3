package uvm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Тесты декодера, интерпретатора и дампа памяти.
 */
final class MachineTest {
    private static final int[] ARRAY = {7, 15, 42, 128, 300, 511};
    private static final int SOURCE = 100;
    private static final int TARGET = 200;

    private MachineTest() {
    }

    static Machine execute(String source) {
        Machine machine = new Machine(Encoder.encodeAll(AsmParserTest.parse(source)));
        machine.run();
        return machine;
    }

    static void run() throws IOException {
        List<Instruction> spec = AsmParserTest.parse(Files.readString(Path.of("tests/data/spec.asm")));
        byte[] code = Encoder.encodeAll(spec);
        for (int i = 0; i < spec.size(); i++) {
            Instruction decoded = Decoder.decode(Decoder.readWord(code, i * Format.INSTRUCTION_SIZE));
            Check.equal(spec.get(i), decoded, "декодирование " + spec.get(i).toFields());
        }

        Machine m = execute("LOADC r1, 77\nLOADC r2, 10\nWRITE [r2 + 5], r1\nREAD r3, [15]");
        Check.equal(77, m.register(1), "LOADC");
        Check.equal(77, m.memory(15), "WRITE по адресу r2 + 5");
        Check.equal(77, m.register(3), "READ");

        Machine copy = execute(Files.readString(Path.of("tests/data/copy_array.asm")));
        for (int i = 0; i < ARRAY.length; i++) {
            Check.equal(ARRAY[i], copy.memory(SOURCE + i), "исходный массив [" + i + "]");
            Check.equal(ARRAY[i], copy.memory(TARGET + i), "скопированный массив [" + i + "]");
        }
        Check.equal(26, copy.executed(), "число выполненных команд");

        Machine dump = execute("LOADC r1, 5\nWRITE [r0 + 1], r1");
        Check.equal("address,value\n0,0\n1,5\n2,0\n", MemoryDump.toCsv(dump, 0, 2), "CSV-дамп");
        int[] range = MemoryDump.parseRange("3-9");
        Check.equal(List.of(3, 9), List.of(range[0], range[1]), "разбор диапазона");

        Check.throwsError(VmException.class, () -> new Machine(new byte[] {1, 2, 3}), "длина не кратна 4");
        Check.throwsError(VmException.class, () -> new Machine(new byte[] {0, 0, 0, 0}).run(), "неизвестный код");
        Check.throwsError(IllegalArgumentException.class, () -> MemoryDump.parseRange("9-3"), "неверный диапазон");
    }
}
