package uvm;

/**
 * Константы формата команды УВМ (вариант 25).
 *
 * <p>Все команды имеют размер 4 байта. Поле A (код операции) занимает биты 0—6,
 * поле B (номер регистра) — биты 7—10, поле C начинается с бита 11 и имеет
 * разную ширину у разных команд, поле D (только у команды записи) — биты 21—24.
 */
public final class Format {
    /** Размер одной команды в байтах. */
    public static final int INSTRUCTION_SIZE = 4;
    /** Ширина поля A в битах. */
    public static final int A_WIDTH = 7;
    /** Номер младшего бита поля B. */
    public static final int B_SHIFT = 7;
    /** Ширина поля B в битах. */
    public static final int B_WIDTH = 4;
    /** Номер младшего бита поля C. */
    public static final int C_SHIFT = 11;
    /** Номер младшего бита поля D. */
    public static final int D_SHIFT = 21;
    /** Ширина поля D в битах. */
    public static final int D_WIDTH = 4;
    /** Количество регистров (адресуется 4-битным полем). */
    public static final int REGISTER_COUNT = 1 << B_WIDTH;
    /** Число бит в байте. */
    public static final int BYTE_BITS = 8;
    /** Маска одного байта. */
    public static final int BYTE_MASK = 0xFF;

    private Format() {
    }

    /**
     * Возвращает битовую маску заданной ширины.
     *
     * @param width ширина поля в битах (0—31)
     * @return маска из {@code width} младших единичных бит
     */
    public static int mask(int width) {
        return (int) ((1L << width) - 1);
    }
}
