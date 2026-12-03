package uvm;

/**
 * Модель учебной виртуальной машины: регистры, память команд и память данных.
 *
 * <p>Память команд (байты программы) и память данных (32-битные слова)
 * хранятся в отдельных массивах.
 */
public final class Machine {
    /** Размер памяти данных в словах: адресуется 21-битным полем команды READ. */
    public static final int DATA_SIZE = 1 << 21;

    private final int[] registers = new int[Format.REGISTER_COUNT];
    private final int[] data = new int[DATA_SIZE];
    private final byte[] code;
    private int executed;

    /**
     * Создаёт машину и загружает программу в память команд.
     *
     * @param code машинный код программы
     * @throws VmException если длина кода не кратна размеру команды
     */
    public Machine(byte[] code) {
        if (code.length % Format.INSTRUCTION_SIZE != 0) {
            throw new VmException("размер программы не кратен " + Format.INSTRUCTION_SIZE + " байтам");
        }
        this.code = code.clone();
    }

    /**
     * Основной цикл интерпретатора: чтение команды из памяти команд,
     * перевод в промежуточное представление и выполнение.
     */
    public void run() {
        for (int pc = 0; pc < code.length; pc += Format.INSTRUCTION_SIZE) {
            Instruction ins;
            try {
                ins = Decoder.decode(Decoder.readWord(code, pc));
            } catch (IllegalArgumentException e) {
                throw new VmException("адрес " + pc + ": " + e.getMessage());
            }
            execute(ins);
            executed++;
        }
    }

    /**
     * Выполняет одну команду.
     *
     * @param ins команда
     */
    public void execute(Instruction ins) {
        switch (ins.opcode()) {
            case LOAD_CONST -> registers[ins.b()] = ins.c();
            case READ -> registers[ins.b()] = data[checkAddress(ins.c())];
            case WRITE -> data[checkAddress(registers[ins.d()] + ins.c())] = registers[ins.b()];
            case BITREVERSE -> throw new VmException("команда BITREV будет реализована на этапе 4");
        }
    }

    private static int checkAddress(int address) {
        if (address < 0 || address >= DATA_SIZE) {
            throw new VmException("адрес памяти вне диапазона: " + address);
        }
        return address;
    }

    /**
     * Возвращает значение регистра.
     *
     * @param index номер регистра
     * @return значение
     */
    public int register(int index) {
        return registers[index];
    }

    /**
     * Возвращает слово памяти данных.
     *
     * @param address адрес
     * @return значение
     */
    public int memory(int address) {
        return data[checkAddress(address)];
    }

    /**
     * Возвращает число выполненных команд.
     *
     * @return счётчик команд
     */
    public int executed() {
        return executed;
    }
}
