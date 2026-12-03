package uvm;

/**
 * Ошибка выполнения программы на УВМ.
 */
public class VmException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * Создаёт ошибку выполнения.
     *
     * @param message описание ошибки
     */
    public VmException(String message) {
        super(message);
    }
}
