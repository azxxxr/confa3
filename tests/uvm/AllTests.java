package uvm;

/**
 * Запуск всех тестов.
 */
public final class AllTests {
    private AllTests() {
    }

    /**
     * Точка входа набора тестов.
     *
     * @param args не используются
     * @throws Exception при ошибке подготовки теста
     */
    public static void main(String[] args) throws Exception {
        AsmParserTest.run();
        EncoderTest.run();
        MachineTest.run();
        AluTest.run();
        TaskTest.run();
        if (Check.failures() > 0) {
            System.out.println("Упавших тестов: " + Check.failures());
            System.exit(1);
        }
        System.out.println("Все тесты пройдены");
    }
}
