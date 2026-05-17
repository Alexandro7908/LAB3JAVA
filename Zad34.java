import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Класс, предоставляющий интерактивный интерфейс для моделирования автоматической винтовки.
 * Содержит вложенную модель {@link AutomaticRifle}, методы безопасного ввода и обработки команд.
 */
public class Zad34 {

    /**
     * Внутренний класс, представляющий автоматическую винтовку с настраиваемой вместимостью и скорострельностью.
     * Инкапсулирует состояние боезапаса и операции: перезарядка, стрельба очередями, стрельба по времени.
     */
    private static final class AutomaticRifle {

        private final int maxCapacity;
        private final int rateOfFire;
        private int currentAmmo;

        /**
         * Конструктор по умолчанию: вместимость 30, скорострельность 30 выстр/сек.
         */
        public AutomaticRifle() {
            this(30, 30);
        }

        /**
         * Конструктор с указанием вместимости.
         * Скорострельность устанавливается как половина вместимости (минимум 1).
         *
         * @param capacity вместимость магазина
         */
        public AutomaticRifle(int capacity) {
            this(capacity, Math.max(1, capacity / 2));
        }

        /**
         * Основной конструктор с полной настройкой параметров.
         *
         * @param capacity вместимость магазина
         * @param rateOfFire скорострельность (выстрелов в секунду)
         * @throws IllegalArgumentException если параметры не положительны
         */
        public AutomaticRifle(int capacity, int rateOfFire) {
            validatePositive(capacity, "Вместимость обоймы должна быть положительной.");
            validatePositive(rateOfFire, "Скорострельность должна быть положительной.");
            this.maxCapacity = capacity;
            this.rateOfFire = rateOfFire;
            this.currentAmmo = 0;
        }

        /**
         * Внутренний метод валидации положительного числа.
         *
         * @param value проверяемое значение
         * @param message сообщение об ошибке
         * @throws IllegalArgumentException если value <= 0
         */
        private void validatePositive(int value, String message) {
            if (value <= 0) {
                throw new IllegalArgumentException(message);
            }
        }

        /**
         * Перезаряжает винтовку указанным количеством патронов.
         *
         * @param bullets количество патронов для перезарядки
         * @return количество патронов, которые не поместились в магазин (0, если все поместились)
         * @throws IllegalArgumentException если передано отрицательное число патронов
         */
        public int reload(int bullets) {
            validateNonNegative(bullets, "Отрицательное число патронов");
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
         * Внутренний метод валидации неотрицательного числа.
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
         * Выполняет короткую очередь выстрелов (до скорострельности или до опустошения магазина).
         *
         * @return строка с "Бах!" для каждого выстрела или "Клац!" если патронов нет
         */
        public String fire() {
            StringBuilder sb = new StringBuilder();
            int shots = Math.min(rateOfFire, currentAmmo);
            for (int i = 0; i < shots; i++) {
                sb.append("Бах!");
            }
            currentAmmo -= shots;
            if (shots == 0) {
                sb.append("Клац!");
            }
            return sb.toString().trim();
        }

        /**
         * Выполняет стрельбу в течение указанного количества секунд.
         *
         * @param seconds длительность стрельбы в секундах
         * @return строка с "Бах!\n" для каждого выстрела или "Клац!" если патронов нет
         * @throws IllegalArgumentException если время отрицательное
         */
        public String fireForSeconds(int seconds) {
            validateNonNegative(seconds, "Время не может быть отрицательным");
            if (seconds == 0) {
                return "";
            }
            int totalShots = seconds * rateOfFire;
            int actualShots = Math.min(totalShots, currentAmmo);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < actualShots; i++) {
                sb.append("Бах!\n");
            }
            currentAmmo -= actualShots;
            if (actualShots == 0) {
                sb.append("Клац!");
            }
            return sb.toString().trim();
        }

        /**
         * Возвращает строковое представление состояния винтовки.
         *
         * @return строка с текущим боезапасом и скорострельностью
         */
        @Override
        public String toString() {
            return "Патронов: " + currentAmmo + " / " + maxCapacity + ", Скорострельность: " + rateOfFire + " выстр/сек";
        }
    }

    /**
     * Запускает интерактивный сеанс создания и управления винтовкой.
     * Сначала запрашивает способ создания объекта, затем переходит в цикл обработки команд.
     */
    private void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            AutomaticRifle rifle = createRifleWithValidation(scanner);
            System.out.println("Автомат создан: " + rifle);

            printCommandHelp();

            while (true) {
                System.out.print(" ");
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    continue;
                }

                try {
                    processCommand(rifle, input);
                    if (input.equals("q")) {
                        System.out.println("Выход.");
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: после команды r или t должно следовать целое число.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }
        }
    }

    /**
     * Циклически запрашивает у пользователя способ создания винтовки до получения валидного ввода.
     *
     * @param scanner экземпляр Scanner для чтения ввода
     * @return созданный экземпляр AutomaticRifle
     */
    private AutomaticRifle createRifleWithValidation(Scanner scanner) {
        System.out.println("Выберите способ создания автомата:");
        System.out.println("1 - по умолчанию (вместимость 30, скорострельность 30)");
        System.out.println("2 - указать вместимость (скорострельность = половине вместимости)");
        System.out.println("3 - указать вместимость и скорострельность вручную");

        AutomaticRifle rifle = null;

        while (rifle == null) {
            try {
                System.out.print("Введите номер варианта (1/2/3): ");
                int choice = readInt(scanner);
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        rifle = new AutomaticRifle();
                        break;
                    case 2:
                        System.out.print("Введите вместимость обоймы (целое положительное число): ");
                        int cap = readInt(scanner);
                        scanner.nextLine();
                        rifle = new AutomaticRifle(cap);
                        break;
                    case 3:
                        System.out.print("Введите вместимость обоймы (целое положительное число): ");
                        int c = readInt(scanner);
                        System.out.print("Введите скорострельность (целое положительное число, выстр/сек): ");
                        int r = readInt(scanner);
                        scanner.nextLine();
                        rifle = new AutomaticRifle(c, r);
                        break;
                    default:
                        System.out.println("Ошибка: допустимы только 1, 2 или 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введите целое число.");
                scanner.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        return rifle;
    }

    /**
     * Выводит справку по доступным командам.
     */
    private void printCommandHelp() {
        System.out.println("\nДоступные команды:");
        System.out.println("r N   - зарядить N патронов");
        System.out.println("f     - короткая очередь (по скорострельности)");
        System.out.println("t N   - стрелять N секунд");
        System.out.println("u     - разрядить полностью");
        System.out.println("s     - показать статус");
        System.out.println("q     - выйти");
        System.out.print("Введите команду: ");
    }

    /**
     * Обрабатывает введённую пользователем команду.
     *
     * @param rifle экземпляр винтовки
     * @param input строка команды
     */
    private void processCommand(AutomaticRifle rifle, String input) {
        if (input.equals("f")) {
            System.out.println(rifle.fire());
        } else if (input.startsWith("r ")) {
            String numPart = input.substring(2).trim();
            int n = Integer.parseInt(numPart);
            int extra = rifle.reload(n);
            if (extra == 0) {
                System.out.println("Заряжено " + n + " патронов.");
            } else {
                System.out.println("Заряжено " + (n - extra) + " патронов, " + extra + " не поместились.");
            }
        } else if (input.startsWith("t ")) {
            String numPart = input.substring(2).trim();
            int seconds = Integer.parseInt(numPart);
            String result = rifle.fireForSeconds(seconds);
            if (result.isEmpty()) {
                System.out.println("Нет стрельбы (время = 0).");
            } else {
                System.out.println(result);
            }
        } else if (input.equals("u")) {
            int extracted = rifle.unload();
            System.out.println("Извлечено " + extracted + " патронов.");
        } else if (input.equals("s")) {
            System.out.println(rifle);
        } else if (input.equals("q")) {

        } else {
            System.out.println("Неизвестная команда.");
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
                scanner.next();
            }
        }
    }

    /**
     * Точка входа в программу.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        new Zad34().run();
    }
}