package uvm;

import java.util.Locale;

/**
 * Команды УВМ варианта 25: код операции, мнемоника и ширина поля C.
 */
public enum Opcode {
    /** Загрузка константы: B — регистр-приёмник, C — константа (9 бит). */
    LOAD_CONST(42, "LOADC", 9, false),
    /** Чтение из памяти: B — регистр-приёмник, C — адрес памяти (21 бит). */
    READ(83, "READ", 21, false),
    /** Запись в память: B — регистр-источник, C — смещение (10 бит), D — базовый регистр. */
    WRITE(122, "WRITE", 10, true),
    /** Унарная операция bitreverse(): B — регистр-источник, C — регистр-приёмник (4 бита). */
    BITREVERSE(47, "BITREV", 4, false);

    private final int code;
    private final String mnemonic;
    private final int cWidth;
    private final boolean hasD;

    Opcode(int code, String mnemonic, int cWidth, boolean hasD) {
        this.code = code;
        this.mnemonic = mnemonic;
        this.cWidth = cWidth;
        this.hasD = hasD;
    }

    /**
     * Возвращает числовой код операции (значение поля A).
     *
     * @return код операции
     */
    public int code() {
        return code;
    }

    /**
     * Возвращает мнемонику команды в языке ассемблера.
     *
     * @return мнемоника
     */
    public String mnemonic() {
        return mnemonic;
    }

    /**
     * Возвращает ширину поля C в битах.
     *
     * @return ширина поля C
     */
    public int cWidth() {
        return cWidth;
    }

    /**
     * Сообщает, есть ли у команды поле D.
     *
     * @return {@code true}, если поле D используется
     */
    public boolean hasD() {
        return hasD;
    }

    /**
     * Находит команду по мнемонике (без учёта регистра букв).
     *
     * @param text мнемоника
     * @return найденная команда
     * @throws IllegalArgumentException если мнемоника неизвестна
     */
    public static Opcode fromMnemonic(String text) {
        String upper = text.toUpperCase(Locale.ROOT);
        for (Opcode op : values()) {
            if (op.mnemonic.equals(upper)) {
                return op;
            }
        }
        throw new IllegalArgumentException("неизвестная мнемоника: " + text);
    }

    /**
     * Находит команду по коду операции.
     *
     * @param code значение поля A
     * @return найденная команда
     * @throws IllegalArgumentException если код неизвестен
     */
    public static Opcode fromCode(int code) {
        for (Opcode op : values()) {
            if (op.code == code) {
                return op;
            }
        }
        throw new IllegalArgumentException("неизвестный код операции: " + code);
    }
}
