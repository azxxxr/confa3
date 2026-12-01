package uvm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Консольное приложение ассемблера УВМ.
 *
 * <p>Использование: {@code AssemblerCli <вход.asm> <выход.bin> [--test]}.
 * Программа переводится в машинный код и записывается в двоичный файл.
 * В режиме тестирования байты каждой команды выводятся на экран.
 */
public final class AssemblerCli {
    private static final int MIN_ARGS = 2;
    private static final int MAX_ARGS = 3;
    private static final String TEST_FLAG = "--test";

    private AssemblerCli() {
    }

    /**
     * Точка входа ассемблера.
     *
     * @param args путь к исходному файлу, путь к двоичному файлу, флаг {@code --test}
     */
    public static void main(String[] args) {
        if (args.length < MIN_ARGS || args.length > MAX_ARGS) {
            System.err.println("Использование: asm <вход.asm> <выход.bin> [--test]");
            System.exit(1);
        }
        boolean testMode = args.length == MAX_ARGS && TEST_FLAG.equals(args[2]);
        try {
            assemble(Path.of(args[0]), Path.of(args[1]), testMode);
        } catch (IOException | AsmException e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Ассемблирует файл и записывает машинный код.
     *
     * @param input    исходный файл
     * @param output   двоичный файл-результат
     * @param testMode печатать ли байты команд
     * @return число ассемблированных команд
     * @throws IOException при ошибке чтения или записи
     */
    public static int assemble(Path input, Path output, boolean testMode) throws IOException {
        List<Instruction> program = new AsmParser().parse(Files.readString(input));
        if (testMode) {
            program.forEach(ins -> System.out.println(Encoder.toHex(Encoder.encode(ins))));
        }
        Path parent = output.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.write(output, Encoder.encodeAll(program));
        System.out.println("Ассемблировано команд: " + program.size());
        return program.size();
    }
}
