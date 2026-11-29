package uvm;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Транслятор текста на языке ассемблера в промежуточное представление.
 *
 * <p>Синтаксис команд:
 * <pre>
 * LOADC  rB, константа        ; rB = константа
 * READ   rB, [адрес]          ; rB = mem[адрес]
 * WRITE  [rD + смещение], rB  ; mem[rD + смещение] = rB
 * BITREV rC, rB               ; rC = bitreverse(rB)
 * </pre>
 * Комментарий начинается с символа {@code ;}. Числа — десятичные или
 * шестнадцатеричные с префиксом {@code 0x}.
 */
public final class AsmParser {
    private static final char COMMENT = ';';
    private static final String NUM = "(0x[0-9a-f]+|\\d+)";
    private static final String REG = "r(\\d+)";
    private static final String SEP = "\\s*,\\s*";
    private static final Pattern LOAD_CONST = compile(REG + SEP + NUM);
    private static final Pattern READ = compile(REG + SEP + "\\[\\s*" + NUM + "\\s*\\]");
    private static final Pattern WRITE =
        compile("\\[\\s*" + REG + "\\s*(?:\\+\\s*" + NUM + "\\s*)?\\]" + SEP + REG);
    private static final Pattern BITREVERSE = compile(REG + SEP + REG);
    private static final int HEX_RADIX = 16;
    private static final String HEX_PREFIX = "0x";

    private static Pattern compile(String regex) {
        return Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
    }

    /**
     * Разбирает текст программы.
     *
     * @param source исходный текст
     * @return список команд в промежуточном представлении
     * @throws AsmException при синтаксической ошибке
     */
    public List<Instruction> parse(String source) {
        List<Instruction> result = new ArrayList<>();
        String[] lines = source.split("\\R", -1);
        for (int i = 0; i < lines.length; i++) {
            String text = stripComment(lines[i]).trim();
            if (!text.isEmpty()) {
                result.add(parseLine(text, i + 1));
            }
        }
        return result;
    }

    private static String stripComment(String line) {
        int pos = line.indexOf(COMMENT);
        return pos < 0 ? line : line.substring(0, pos);
    }

    private Instruction parseLine(String text, int lineNumber) {
        String[] parts = text.split("\\s+", 2);
        String operands = parts.length == 1 ? "" : parts[1].trim();
        try {
            Opcode opcode = Opcode.fromMnemonic(parts[0]);
            return parseOperands(opcode, operands);
        } catch (IllegalArgumentException e) {
            throw new AsmException(lineNumber, e.getMessage());
        }
    }

    private Instruction parseOperands(Opcode opcode, String operands) {
        return switch (opcode) {
            case LOAD_CONST -> {
                Matcher m = match(LOAD_CONST, opcode, operands);
                yield new Instruction(opcode, number(m.group(1)), number(m.group(2)), 0);
            }
            case READ -> {
                Matcher m = match(READ, opcode, operands);
                yield new Instruction(opcode, number(m.group(1)), number(m.group(2)), 0);
            }
            case WRITE -> {
                Matcher m = match(WRITE, opcode, operands);
                int offset = m.group(2) == null ? 0 : number(m.group(2));
                yield new Instruction(opcode, number(m.group(3)), offset, number(m.group(1)));
            }
            case BITREVERSE -> {
                Matcher m = match(BITREVERSE, opcode, operands);
                yield new Instruction(opcode, number(m.group(2)), number(m.group(1)), 0);
            }
        };
    }

    private static Matcher match(Pattern pattern, Opcode opcode, String operands) {
        Matcher m = pattern.matcher(operands);
        if (!m.matches()) {
            throw new IllegalArgumentException(
                "неверные операнды команды " + opcode.mnemonic() + ": '" + operands + "'");
        }
        return m;
    }

    private static int number(String text) {
        String lower = text.toLowerCase(Locale.ROOT);
        if (lower.startsWith(HEX_PREFIX)) {
            return Integer.parseInt(lower.substring(HEX_PREFIX.length()), HEX_RADIX);
        }
        return Integer.parseInt(lower);
    }
}
