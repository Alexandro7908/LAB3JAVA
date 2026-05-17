import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Класс, представляющий здание и обеспечивающий интерактивный ввод количества этажей.
 * Содержит логику валидации, склонения слова "этаж" и безопасной обработки пользовательского ввода
 * с циклическим повтором запроса при ошибке.
 */
public class Zad1 {
    /** Количество этажей в здании (неизменяемое поле). */
    private final int floors;

    /**
     * Конструктор здания с обязательной валидацией входного параметра.
     *
     * @param floors количество этажей
     * @throws IllegalArgumentException если переданное значение меньше или равно нулю
     */
    public Zad1(int floors) {
        validateFloors(floors);
        this.floors = floors;
    }

    /**
     * Внутренний метод проверки корректности количества этажей.
     * Выносит бизнес-правило валидации в отдельный приватный метод.
     *
     * @param floors значение для проверки
     * @throws IllegalArgumentException при floors <= 0
     */
    private static void validateFloors(int floors) {
        if (floors <= 0) {
            throw new IllegalArgumentException("Количество этажей должно быть положительным.");
        }
    }

    /**
     * Формирует строковое представление здания с учётом правил русского языка.
     *
     * @return строка вида "Дом с N этажом" или "Дом с N этажами"
     */
    @Override
    public String toString() {
        if (floors == 1) {
            return "Дом с " + floors + " этажом";
        } else {
            return "Дом с " + floors + " этажами";
        }
    }

    /**
     * Метод запуска интерактивного сеанса ввода данных.
     * Использует цикл while для повторного запроса ввода до получения корректного значения.
     * Обрабатывает ошибки формата ввода и нарушения условий валидации.
     */
    private void run() {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.print("Введите кол-во этажей: ");
                try {
                    int n = sc.nextInt();
                    Zad1 house = new Zad1(n);
                    System.out.println(house);
                    break; // Успешный ввод, выход из цикла
                } catch (InputMismatchException e) {
                    System.out.println("Ошибка: введено не целое число.");
                    sc.nextLine(); // Очистка буфера Scanner после некорректного ввода
                } catch (IllegalArgumentException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }
        }
    }

    /**
     * Точка входа в программу.
     * Создаёт временный валидный экземпляр для вызова метода экземпляра run().
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        new Zad1(1).run();
    }
}