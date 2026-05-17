import java.util.Scanner;

/**
 * Класс, моделирующий пистолет и обеспечивающий интерактивное управление через консольный интерфейс.
 * Содержит вложенную модель оружия, цикл обработки команд и защиту от некорректного ввода.
 */
public class Zad5 {

    /**
     * Внутренний класс, представляющий пистолет с фиксированной ёмкостью магазина.
     * Инкапсулирует состояние боезапаса и базовые операции с ним.
     */
    private static class Handgun {

        private final int maxCapacity = 7;
        private int currentAmmo = 0;

        /**
         * Перезаряжает пистолет указанным количеством патронов.
         * Если патронов больше, чем свободных мест, магазин заполняется полностью,
         * а остаток возвращается вызывающему коду.
         *
         * @param bullets количество патронов для перезарядки
         * @return количество патронов, которые не поместились в магазин (0, если все поместились)
         * @throws IllegalArgumentException если передано отрицательное число патронов
         */
        public int reload(int bullets) {
            validateBullets(bullets);
            int free = maxCapacity - currentAmmo;
            if (bullets <= free) {
                currentAmmo += bullets;
                return 0;
            } else {
                currentAmmo = maxCapacity;
                return bullets - free;
            }
        }

        /**
         * Внутренний метод валидации входного значения патронов.
         *
         * @param bullets значение для проверки
         * @throws IllegalArgumentException при bullets < 0
         */
        private void validateBullets(int bullets) {
            if (bullets < 0) {
                throw new IllegalArgumentException("Отрицательное число патронов");
            }
        }

        /**
         * Извлекает все патроны из магазина и обнуляет счётчик.
         *
         * @return количество извлечённых патронов
         */
        public int unload() {
            int extracted = currentAmmo;
            currentAmmo = 0;
            return extracted;
        }

        /**
         * Выполняет выстрел. Уменьшает счётчик патронов на 1, если магазин не пуст.
         *
         * @return "Бах!" при успешном выстреле, "Клац!" при пустом магазине
         */
        public String fire() {
            if (currentAmmo > 0) {
                currentAmmo--;
                return "Бах!";
            }
            return "Клац!";
        }

        /**
         * Возвращает текущее состояние магазина в читаемом формате.
         *
         * @return строка вида "Патронов: X / Y"
         */
        @Override
        public String toString() {
            return "Патронов: " + currentAmmo + " / " + maxCapacity;
        }
    }

    /**
     * Запускает интерактивный цикл обработки пользовательских команд.
     * Повторяет запрос ввода до получения корректной команды или команды выхода.
     */
    private void run() {
        Handgun pistol = new Handgun();
        System.out.println("Пистолет: " + pistol);
        System.out.println("Команды: r N, f, u, s, q");
        System.out.println("r N - зарядить N патронами");
        System.out.println("f - выстрел");
        System.out.println("u - разрядить");
        System.out.println("s - проверка магазина");
        System.out.println("q - выйти из программы");
        System.out.print("Введите команду: ");
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                String cmd = sc.nextLine().trim();
                try {
                    if (cmd.equals("f")) {
                        System.out.println(pistol.fire());
                    } else if (cmd.startsWith("r ")) {
                        int n = Integer.parseInt(cmd.substring(2).trim());
                        int extra = pistol.reload(n);
                        System.out.println(extra == 0
                                ? "Заряжено: " + n
                                : "Заряжено " + (n - extra) + ", " + extra + " осталось.");
                    } else if (cmd.equals("u")) {
                        System.out.println("Извлечено: " + pistol.unload());
                    } else if (cmd.equals("s")) {
                        System.out.println(pistol);
                    } else if (cmd.equals("q")) {
                        break; // Корректный выход из цикла валидации
                    } else {
                        System.out.println("Ошибка: Неверная команда!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: количество патронов должно быть целым числом.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }
        }
    }

    /**
     * Точка входа в программу.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        new Zad5().run();
    }
}