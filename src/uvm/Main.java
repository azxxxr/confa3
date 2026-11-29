package uvm;

import java.util.Arrays;

/**
 * Точка входа: выбор режима работы по первому аргументу.
 */
public final class Main {
    private static final String USAGE = """
        Использование:
          asm <вход.asm> <выход.bin> [--test]   ассемблировать программу""";

    private Main() {
    }

    /**
     * Запускает ассемблер.
     *
     * @param args режим и его аргументы
     */
    public static void main(String[] args) {
        if (args.length == 0 || !"asm".equals(args[0])) {
            System.err.println(USAGE);
            System.exit(2);
        }
        AssemblerCli.main(Arrays.copyOfRange(args, 1, args.length));
    }
}
