package uvm;

import java.util.Objects;

/**
 * Простые проверки для тестов без внешних библиотек.
 */
final class Check {
    private static int failures;

    private Check() {
    }

    static void equal(Object expected, Object actual, String name) {
        if (!Objects.equals(expected, actual)) {
            fail(name, "ожидалось " + expected + ", получено " + actual);
        }
    }

    static void isTrue(boolean condition, String name) {
        if (!condition) {
            fail(name, "условие не выполнено");
        }
    }

    static void throwsError(Class<? extends Throwable> type, Runnable action, String name) {
        try {
            action.run();
        } catch (RuntimeException e) {
            if (!type.isInstance(e)) {
                fail(name, "ожидалось " + type.getSimpleName() + ", получено " + e);
            }
            return;
        }
        fail(name, "ожидалось исключение " + type.getSimpleName());
    }

    static void fail(String name, String details) {
        failures++;
        System.out.println("ТЕСТ УПАЛ: " + name);
        System.out.println("  " + details);
    }

    static int failures() {
        return failures;
    }
}
