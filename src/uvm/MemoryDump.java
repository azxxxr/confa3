package uvm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Дамп памяти данных УВМ в формате CSV.
 */
public final class MemoryDump {
    private static final String HEADER = "address,value";

    private MemoryDump() {
    }

    /**
     * Разбирает диапазон адресов вида {@code начало-конец} (границы включительно).
     *
     * @param text строка диапазона, например {@code 100-111}
     * @return массив из двух элементов: начало и конец
     * @throws IllegalArgumentException при неверном формате или порядке границ
     */
    public static int[] parseRange(String text) {
        String[] parts = text.trim().split("\\s*-\\s*");
        if (parts.length != 2) {
            throw new IllegalArgumentException("диапазон должен иметь вид начало-конец: " + text);
        }
        int from = Integer.parseInt(parts[0]);
        int to = Integer.parseInt(parts[1]);
        if (from < 0 || to < from || to >= Machine.DATA_SIZE) {
            throw new IllegalArgumentException("неверный диапазон адресов: " + text);
        }
        return new int[] {from, to};
    }

    /**
     * Формирует CSV с содержимым памяти; значения выводятся как беззнаковые 32-битные числа.
     *
     * @param machine машина
     * @param from    первый адрес
     * @param to      последний адрес (включительно)
     * @return текст CSV
     */
    public static String toCsv(Machine machine, int from, int to) {
        StringBuilder sb = new StringBuilder(HEADER).append('\n');
        for (int address = from; address <= to; address++) {
            sb.append(address).append(',')
                .append(Integer.toUnsignedString(machine.memory(address))).append('\n');
        }
        return sb.toString();
    }

    /**
     * Записывает CSV-дамп в файл.
     *
     * @param machine машина
     * @param output  файл дампа
     * @param range   диапазон адресов {начало, конец}
     * @throws IOException при ошибке записи
     */
    public static void write(Machine machine, Path output, int[] range) throws IOException {
        Path parent = output.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.writeString(output, toCsv(machine, range[0], range[1]));
    }
}
