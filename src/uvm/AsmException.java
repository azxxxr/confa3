package uvm;

/**
 * Ошибка разбора исходного текста программы на языке ассемблера.
 */
public class AsmException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * Создаёт ошибку с указанием номера строки.
     *
     * @param line    номер строки исходного файла (с 1)
     * @param message описание ошибки
     */
    public AsmException(int line, String message) {
        super("строка " + line + ": " + message);
    }
}
