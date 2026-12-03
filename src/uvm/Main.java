package uvm;

import java.util.Arrays;

/**
 * Точка входа: выбор режима работы по первому аргументу.
 */
public final class Main {
    private static final String USAGE = """
        Использование:
          asm <вход.asm> <выход.bin> [--test]       ассемблировать программу
          run <программа.bin> <дамп.csv> <от-до>    выполнить программу""";

    private Main() {
    }

    /**
     * Запускает ассемблер или интерпретатор.
     *
     * @param args режим и его аргументы
     */
    public static void main(String[] args) {
        String mode = args.length == 0 ? "" : args[0];
        String[] rest = args.length == 0 ? args : Arrays.copyOfRange(args, 1, args.length);
        switch (mode) {
            case "asm" -> AssemblerCli.main(rest);
            case "run" -> InterpreterCli.main(rest);
            default -> {
                System.err.println(USAGE);
                System.exit(2);
            }
        }
    }
}
