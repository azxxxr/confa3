package uvm;

/**
 * Арифметико-логическое устройство УВМ.
 */
public final class Alu {
    private Alu() {
    }

    /**
     * Операция bitreverse(): переставляет биты 32-битного слова в обратном
     * порядке (бит 0 становится битом 31, бит 1 — битом 30 и т. д.).
     *
     * @param value исходное слово
     * @return слово с обратным порядком бит
     */
    public static int bitReverse(int value) {
        return Integer.reverse(value);
    }
}
