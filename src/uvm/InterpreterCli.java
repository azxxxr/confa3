package uvm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Консольное приложение интерпретатора УВМ.
 *
 * <p>Использование: {@code InterpreterCli <программа.bin> <дамп.csv> <начало-конец>}.
 */
public final class InterpreterCli {
    private static final int ARGS = 3;

    private InterpreterCli() {
    }

    /**
     * Точка входа интерпретатора.
     *
     * @param args путь к программе, путь к файлу дампа, диапазон адресов
     */
    public static void main(String[] args) {
        if (args.length != ARGS) {
            System.err.println("Использование: run <программа.bin> <дамп.csv> <начало-конец>");
            System.exit(1);
        }
        try {
            Machine machine = execute(Path.of(args[0]), Path.of(args[1]), args[2]);
            System.out.println("Выполнено команд: " + machine.executed());
            System.out.println("Дамп памяти " + args[2] + " сохранён в " + args[1]);
        } catch (IOException | RuntimeException e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Загружает программу, выполняет её и сохраняет дамп памяти.
     *
     * @param program путь к двоичному файлу программы
     * @param dump    путь к CSV-файлу дампа
     * @param range   диапазон адресов {@code начало-конец}
     * @return машина после выполнения программы
     * @throws IOException при ошибке чтения или записи
     */
    public static Machine execute(Path program, Path dump, String range) throws IOException {
        int[] bounds = MemoryDump.parseRange(range);
        Machine machine = new Machine(Files.readAllBytes(program));
        machine.run();
        MemoryDump.write(machine, dump, bounds);
        return machine;
    }
}
