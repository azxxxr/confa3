package uvm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Тесты тестовой задачи: поэлементный bitreverse() над вектором длины 6.
 */
final class TaskTest {
    private static final int LENGTH = 6;

    private TaskTest() {
    }

    private static void check(String file, int source, int result, int... data) throws IOException {
        Machine m = MachineTest.execute(Files.readString(Path.of("docs/examples/" + file)));
        Check.equal(LENGTH, data.length, file + ": длина вектора");
        for (int i = 0; i < LENGTH; i++) {
            Check.equal(data[i], m.memory(source + i), file + ": исходный [" + i + "]");
            Check.equal(Integer.reverse(data[i]), m.memory(result + i), file + ": результат [" + i + "]");
        }
    }

    static void run() throws IOException {
        check("task.asm", 100, 106, 1, 2, 3, 4, 5, 6);
        check("example1.asm", 100, 106, 0, 511, 256, 255, 170, 85);
        check("example2.asm", 300, 306, 1, 2, 4, 8, 16, 32);
        check("example3.asm", 400, 406, 100, 200, 300, 400, 450, 500);
    }
}
