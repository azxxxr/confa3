package uvm;

/**
 * Промежуточное представление одной команды УВМ: код операции и значения полей.
 *
 * @param opcode команда (поле A)
 * @param b      значение поля B
 * @param c      значение поля C
 * @param d      значение поля D (0, если у команды нет поля D)
 */
public record Instruction(Opcode opcode, int b, int c, int d) {

    /**
     * Проверяет, что значения полей помещаются в отведённые им биты.
     */
    public Instruction {
        int dWidth = opcode.hasD() ? Format.D_WIDTH : 0;
        checkField("B", b, Format.B_WIDTH);
        checkField("C", c, opcode.cWidth());
        checkField("D", d, dWidth);
    }

    private static void checkField(String name, int value, int width) {
        if (value < 0 || value > Format.mask(width)) {
            throw new IllegalArgumentException(
                "поле " + name + "=" + value + " не помещается в " + width + " бит");
        }
    }

    /**
     * Возвращает поля команды в формате теста из спецификации,
     * например {@code A=42, B=12, C=136}.
     *
     * @return строковое представление полей
     */
    public String toFields() {
        String text = "A=" + opcode.code() + ", B=" + b + ", C=" + c;
        return opcode.hasD() ? text + ", D=" + d : text;
    }
}
