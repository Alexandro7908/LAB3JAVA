import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Класс, предоставляющий интерактивный интерфейс для работы с пистолетом,
 * реализованным через абстрактный базовый класс {@link Weapon}.
 * Содержит модель оружия, валидацию ввода и обработку консольных команд.
 */
public class Zad41 {

    /**
     * Абстрактный базовый класс, представляющий оружие с боезапасом.
     * Определяет общий контракт для всех видов оружия: стрельба, проверка патронов, перезарядка.
     */
    private static abstract class Weapon {
        /** Текущее количество патронов. */
        private int ammo;

        /**
         * Создаёт экземпляр оружия с указанным количеством патронов.
         *
         * @param ammo начальное количество патронов
         * @throws RuntimeException если передано отрицательное значение
         */
        public Weapon(int ammo) {
            validateNonNegative(ammo, "Количество патронов не может быть отрицательным");
            this.ammo = ammo;
        }

        /**
         * Абстрактный метод стрельбы. Должен быть реализован в наследниках.
         */
        abstract void shoot();

        /**
         * Возвращает текущее количество патронов.
         *
         * @return количество патронов
         */
        public int ammo() {
            return ammo;
        }

        /**
         * Пытается израсходовать один патрон.
         *
         * @return true, если патрон был израсходован; false, если магазин пуст
         */
        public boolean getAmmo() {
            if (ammo == 0) {
                return false;
            }
            ammo--;
            return true;
        }

        /**
         * Загружает указанное количество патронов, заменяя текущее значение.
         *
         * @param ammo новое количество патронов
         * @return предыдущее количество патронов до замены
         * @throws RuntimeException если передано отрицательное значение
         */
        public int load(int ammo) {
            validateNonNegative(ammo, "Нельзя загрузить отрицательное количество патронов");
            int previous = this.ammo;
            this.ammo = ammo;
            return previous;
        }

        /**
         * Внутренний метод валидации неотрицательного числа.
         *
         * @param value проверяемое значение
         * @param message сообщение об ошибке
         * @throws RuntimeException если value < 0
         */
        private void validateNonNegative(int value, String message) {
            if (value < 0) {
                throw new RuntimeException(message);
            }
        }
    }

    /**
     * Класс, представляющий пистолет с фиксированной ёмкостью магазина.
     * Наследует базовую логику боезапаса от {@link Weapon}.
     */
    private static final class Handgun extends Weapon {
        /** Максимальная вместимость магазина. */
        private final int maxCapacity = 7;

        /**
         * Создаёт пустой пистолет (0 патронов).
         */
        public Handgun() {
            super(0);
        }

        /**
         * Перезаряжает пистолет указанным количеством патронов.
         * Если патронов больше, чем свободных мест, магазин заполняется полностью,
         * а остаток возвращается вызывающему коду.
         *
         * @param bullets количество патронов для перезарядки
         * @return количество патронов, которые не поместились (0, если все поместились)
         * @throws IllegalArgumentException если передано отрицательное число
         */
        public int reload(int bullets) {
            validateNonNegative(bullets, "Отрицательное число патронов");
            int current = ammo();
            int free = maxCapacity - current;
            if (bullets <= free) {
                load(current + bullets);
                return 0;
            } else {
                load(maxCapacity);
                return bullets - free;
            }
        }

        /**
         * Внутренний метод валидации неотрицательного числа для методов пистолета.
         *
         * @param value проверяемое значение
         * @param message сообщение об ошибке
         * @throws IllegalArgumentException если value < 0
         */
        private void validateNonNegative(int value, String message) {
            if (value < 0) {
                throw new IllegalArgumentException(message);
            }
        }

        /**
         * Извлекает все патроны из магазина.
         *
         * @return количество извлечённых патронов
         */
        public int unload() {
            int extracted = ammo();
            load(0);
            return extracted;
        }

        /**
         * Выполняет один выстрел, расходуя патрон через {@link #getAmmo()}.
         *
         * @return "Бах!" при успешном выстреле, "Клац!" при пустом магазине
         */
        public String fire() {
            if (getAmmo()) {
                return "Бах!";
            }
            return "Клац!";
        }

        /**
         * Реализация абстрактного метода {@link #shoot()}.
         * Выводит результат выстрела в консоль.
         */
        @Override
        public void shoot() {
            System.out.println(fire());
        }

        /**
         * Возвращает строковое представление состояния магазина.
         *
         * @return строка вида "Патронов: X / Y"
         */
        @Override
        public String toString() {
            return "Патронов: " + ammo() + " / " + maxCapacity;
        }
    }

    /**
     * Запускает интерактивный сеанс управления пистолетом.
     * Выводит справку и обрабатывает команды в цикле до выхода.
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
                String cmd = readCommand(sc);
                try {
                    processCommand(pistol, cmd);
                    if (cmd.equals("q")) {
                        break;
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
     * Считывает команду пользователя с повторным запросом при пустом вводе.
     *
     * @param scanner экземпляр Scanner
     * @returntrimmed строка команды
     */
    private String readCommand(Scanner scanner) {
        while (true) {
            String cmd = scanner.nextLine().trim();
            if (!cmd.isEmpty()) {
                return cmd;
            }
        }
    }

    /**
     * Обрабатывает введённую команду и выполняет соответствующее действие.
     *
     * @param pistol экземпляр пистолета
     * @param cmd строка команды
     */
    private void processCommand(Handgun pistol, String cmd) {
        if (cmd.equals("f")) {
            System.out.println(pistol.fire());
        } else if (cmd.startsWith("r ")) {
            int n = parseArgument(cmd.substring(2));
            int extra = pistol.reload(n);
            System.out.println(extra == 0
                    ? "Заряжено: " + n
                    : "Заряжено " + (n - extra) + ", " + extra + " осталось.");
        } else if (cmd.equals("u")) {
            System.out.println("Извлечено: " + pistol.unload());
        } else if (cmd.equals("s")) {
            System.out.println(pistol);
        } else if (cmd.equals("q")) {

        } else {
            System.out.println("Ошибка: Неверная команда!");
        }
    }

    /**
     * Парсит целое число из строки аргумента команды.
     *
     * @param arg строка с числом
     * @return распарсенное целое число
     * @throws NumberFormatException при ошибке парсинга
     */
    private int parseArgument(String arg) {
        return Integer.parseInt(arg.trim());
    }

    /**
     * Точка входа в программу.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        new Zad41().run();
    }
}