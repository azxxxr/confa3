package uvm;

import java.util.List;
import java.util.StringJoiner;

/**
 * Транслятор промежуточного представления в машинный код УВМ.
 */
public final class Encoder {
    private Encoder() {
    }

    /**
     * Собирает 32-битное машинное слово команды.
     *
     * @param ins команда
     * @return машинное слово
     */
    public static int toWord(Instruction ins) {
        return ins.opcode().code()
            | ins.b() << Format.B_SHIFT
            | ins.c() << Format.C_SHIFT
            | ins.d() << Format.D_SHIFT;
    }

    /**
     * Кодирует одну команду в 4 байта (младший байт первым).
     *
     * @param ins команда
     * @return байты команды
     */
    public static byte[] encode(Instruction ins) {
        int word = toWord(ins);
        byte[] bytes = new byte[Format.INSTRUCTION_SIZE];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (word >>> (i * Format.BYTE_BITS));
        }
        return bytes;
    }

    /**
     * Кодирует всю программу.
     *
     * @param program список команд
     * @return машинный код программы
     */
    public static byte[] encodeAll(List<Instruction> program) {
        byte[] result = new byte[program.size() * Format.INSTRUCTION_SIZE];
        for (int i = 0; i < program.size(); i++) {
            byte[] bytes = encode(program.get(i));
            System.arraycopy(bytes, 0, result, i * Format.INSTRUCTION_SIZE, bytes.length);
        }
        return result;
    }

    /**
     * Форматирует байты как в тестах спецификации: {@code 0x2A, 0x46, 0x04, 0x00}.
     *
     * @param bytes байты
     * @return строка с байтами
     */
    public static String toHex(byte[] bytes) {
        StringJoiner joiner = new StringJoiner(", ");
        for (byte value : bytes) {
            joiner.add(String.format("0x%02X", value & Format.BYTE_MASK));
        }
        return joiner.toString();
    }
}
