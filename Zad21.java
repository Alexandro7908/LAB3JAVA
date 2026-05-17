import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Класс, предоставляющий интерактивный интерфейс для работы с неизменяемым списком целых чисел.
 * Содержит вложенную модель {@link ImmutableIntList}, методы безопасного ввода и обработки команд.
 */
public class Zad21 {

    /**
     * Внутренний класс, представляющий неизменяемый список целых чисел.
     * Все операции, изменяющие состояние, возвращают новый экземпляр, сохраняя оригинал нетронутым.
     */
    private static final class ImmutableIntList {

        private final int[] values;

        /**
         * Создаёт новый неизменяемый список на основе входного массива.
         * Выполняет глубокое копирование для сохранения инкапсуляции.
         *
         * @param arr исходный массив целых чисел
         * @throws IllegalArgumentException если массив null
         */
        public ImmutableIntList(int[] arr) {
            if (arr == null) {
                throw new IllegalArgumentException("Массив не может быть null");
            }
            this.values = Arrays.copyOf(arr, arr.length);
        }

        /**
         * Возвращает количество элементов в списке.
         *
         * @return размер списка
         */
        public int size() {
            return values.length;
        }

        /**
         * Проверяет, пуст ли список.
         *
         * @return true, если список не содержит элементов
         */
        public boolean isEmpty() {
            return values.length == 0;
        }

        /**
         * Возвращает копию внутреннего массива значений.
         * Возврат копии гарантирует, что внешние изменения не повлияют на состояние объекта.
         *
         * @return копия массива значений
         */
        public int[] getValues() {
            return Arrays.copyOf(values, values.length);
        }

        /**
         * Получает элемент по указанному индексу.
         *
         * @param index индекс элемента
         * @return значение по индексу
         * @throws IndexOutOfBoundsException если индекс выходит за границы [0, size)
         */
        public int get(int index) {
            validateIndex(index);
            return values[index];
        }

        /**
         * Возвращает новый список с заменённым значением по указанному индексу.
         * Исходный список остаётся неизменным.
         *
         * @param index индекс элемента для замены
         * @param newValue новое значение
         * @return новый экземпляр ImmutableIntList с обновлённым значением
         * @throws IndexOutOfBoundsException если индекс выходит за границы [0, size)
         */
        public ImmutableIntList set(int index, int newValue) {
            validateIndex(index);
            int[] newArr = Arrays.copyOf(values, values.length);
            newArr[index] = newValue;
            return new ImmutableIntList(newArr);
        }

        /**
         * Внутренний метод валидации индекса.
         *
         * @param index проверяемое значение индекса
         * @throws IndexOutOfBoundsException если index < 0 или index >= length
         */
        private void validateIndex(int index) {
            if (index < 0 || index >= values.length) {
                throw new IndexOutOfBoundsException("Индекс вне диапазона!");
            }
        }

        /**
         * Возвращает строковое представление списка в формате стандартного массива.
         *
         * @return строка вида "[1, 2, 3]"
         */
        @Override
        public String toString() {
            return Arrays.toString(values);
        }
    }

    /**
     * Запускает интерактивный сеанс работы со списком.
     * Последовательно запрашивает ввод данных, создаёт список и демонстрирует операции get/set.
     */
    private void run() {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Введите количество элементов:");
            int n = readInt(scanner);

            int[] arr = new int[n];
            System.out.println("Введите " + n + " целых чисел:");
            for (int i = 0; i < n; i++) {
                arr[i] = readInt(scanner);
            }

            ImmutableIntList list = new ImmutableIntList(arr);
            System.out.println("\nСоздан список: " + list);

            System.out.println("Введите индекс для получения элемента:");
            int idx = readInt(scanner);
            try {
                System.out.println("Значение: " + list.get(idx));
            } catch (IndexOutOfBoundsException e) {
                System.out.println(e.getMessage());
            }

            System.out.println("\nВведите индекс для замены:");
            int idx2 = readInt(scanner);
            System.out.println("Введите новое значение:");
            int newVal = readInt(scanner);
            try {
                ImmutableIntList changed = list.set(idx2, newVal);
                System.out.println("Исходный список: " + list);
                System.out.println("Новый список:     " + changed);
            } catch (IndexOutOfBoundsException e) {
                System.out.println(e.getMessage());
            }

            System.out.println("\nПустой ли список? " + list.isEmpty());
            System.out.println("Размер: " + list.size());
            System.out.println("Массив значений: " + Arrays.toString(list.getValues()));
        }
    }

    /**
     * Считывает целое число из ввода с циклической повторной попыткой при ошибке.
     *
     * @param scanner экземпляр Scanner для чтения ввода
     * @return корректное целое число, введённое пользователем
     */
    private int readInt(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Введите корректное целое число:");
                scanner.next(); // Очистка некорректного токена из буфера
            }
        }
    }

    /**
     * Точка входа в программу.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        new Zad21().run();
    }
}