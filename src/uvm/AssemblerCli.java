package uvm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Консольное приложение ассемблера УВМ.
 *
 * <p>Использование: {@code AssemblerCli <вход.asm> <выход.bin> [--test]}.
 * На этапе 1 программа переводится в промежуточное представление; в режиме
 * тестирования оно выводится на экран в формате полей и значений.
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
            String source = Files.readString(Path.of(args[0]));
            List<Instruction> program = new AsmParser().parse(source);
            if (testMode) {
                program.forEach(ins -> System.out.println(ins.toFields()));
            }
            System.out.println("Разобрано команд: " + program.size());
        } catch (IOException | AsmException e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.exit(1);
        }
    }
}
