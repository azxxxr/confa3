package uvm;

/**
 * Перевод машинного кода УВМ обратно в промежуточное представление.
 */
public final class Decoder {
    private Decoder() {
    }

    /**
     * Читает 32-битное слово из памяти команд (младший байт первым).
     *
     * @param code   память команд
     * @param offset адрес первого байта команды
     * @return машинное слово
     */
    public static int readWord(byte[] code, int offset) {
        int word = 0;
        for (int i = 0; i < Format.INSTRUCTION_SIZE; i++) {
            word |= (code[offset + i] & Format.BYTE_MASK) << (i * Format.BYTE_BITS);
        }
        return word;
    }

    /**
     * Разбирает машинное слово на поля.
     *
     * @param word машинное слово
     * @return команда в промежуточном представлении
     * @throws IllegalArgumentException если код операции неизвестен
     */
    public static Instruction decode(int word) {
        Opcode opcode = Opcode.fromCode(word & Format.mask(Format.A_WIDTH));
        int b = (word >>> Format.B_SHIFT) & Format.mask(Format.B_WIDTH);
        int c = (word >>> Format.C_SHIFT) & Format.mask(opcode.cWidth());
        int d = opcode.hasD() ? (word >>> Format.D_SHIFT) & Format.mask(Format.D_WIDTH) : 0;
        return new Instruction(opcode, b, c, d);
    }
}
