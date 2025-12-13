import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Arrays;
public class lab3 {
    public class zad1 {
        public class zad14 {
            private final int floors;

            public zad14(int floors) {
                if (floors <= 0) {
                    throw new IllegalArgumentException("Количество этажей должно быть положительным.");
                }
                this.floors = floors;
            }

            public String toString() {
                if (floors == 1) {
                    return "Дом с " + floors + " этажом";
                } else {
                    return "Дом с " + floors + " этажами";
                }
            }

            public void run() {
                Scanner sc = new Scanner(System.in);
                System.out.print("Введите кол-во этажей: ");

                try {
                    int n = sc.nextInt();
                    try {
                        zad14 house = new zad14(n);
                        System.out.println(house);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Ошибка: введено не целое число.");
                }
            }
        }

        public class zad15 {
            public class handgun {
                private final int maxCapacity = 7;
                private int currentAmmo = 0;

                public int reload(int bullets) {
                    if (bullets < 0) {
                        throw new IllegalArgumentException("Отрицательное число патронов");
                    }
                    int free = maxCapacity - currentAmmo;
                    if (bullets <= free) {
                        currentAmmo += bullets;
                        return 0;
                    } else {
                        currentAmmo = maxCapacity;
                        return bullets - free;
                    }
                }

                public int unload() {
                    int extracted = currentAmmo;
                    currentAmmo = 0;
                    return extracted;
                }

                public String fire() {
                    if (currentAmmo > 0) {
                        currentAmmo--;
                        return "Бах!";
                    }
                    return "Клац!";
                }

                public String toString() {
                    return "Патронов: " + currentAmmo + " / " + maxCapacity;
                }
            }

            public void run() {
                handgun pistol = new handgun();
                System.out.println("Пистолет: " + pistol);
                System.out.println("Команды: r N, f, u, s, q");
                System.out.println("r N - зарядить N патронами");
                System.out.println("f - выстрел");
                System.out.println("u - разрядить");
                System.out.println("s - проверка магазина");
                System.out.println("q - выйти из программы");


                Scanner sc = new Scanner(System.in);
                while (true) {
                    String cmd = sc.nextLine().trim();
                    try {
                        if (cmd.equals("f")) {
                            System.out.println(pistol.fire());
                        } else if (cmd.startsWith("r ")) {
                            int n = Integer.parseInt(cmd.substring(2));
                            int extra = pistol.reload(n);
                            System.out.println(extra == 0
                                    ? "Заряжено: " + n
                                    : "Заряжено " + (n - extra) + ", " + extra + " осталось.");
                        } else if (cmd.equals("u")) {
                            System.out.println("Извлечено: " + pistol.unload());
                        } else if (cmd.equals("s")) {
                            System.out.println(pistol);
                        } else if (cmd.equals("q")) {
                            break;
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
    }

    public class zad2 {
        public final class ImmutableIntList {

            private final int[] values;

            public int size() {
                return values.length;
            }

            public boolean isEmpty() {
                return values.length == 0;
            }

            public int[] getValues() {
                return Arrays.copyOf(values, values.length);
            }

            // Конструкторы

            // 1)
            public ImmutableIntList(int[] arr) {
                this.values = Arrays.copyOf(arr, arr.length);
            }

            // 2)
//            public ImmutableIntList(int... arr) {
//                this.values = Arrays.copyOf(arr, arr.length);
//            }

            // 3)
//            public ImmutableIntList(ImmutableIntList other) {
//                this.values = other.getValues();
//            }

            public int get(int index) {
                if (index < 0 || index >= values.length)
                    throw new IndexOutOfBoundsException("Индекс вне диапазона!");
                return values[index];
            }

            public ImmutableIntList set(int index, int newValue) {
                if (index < 0 || index >= values.length)
                    throw new IndexOutOfBoundsException("Индекс вне диапазона!");

                int[] newArr = Arrays.copyOf(values, values.length);
                newArr[index] = newValue;
                return new ImmutableIntList(newArr);
            }

            public String toString() {
                return Arrays.toString(values);
            }
        }
        public void run() {

            Scanner scanner = new Scanner(System.in);

            System.out.println("Введите количество элементов:");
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
            } catch (Exception e) {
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
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            System.out.println("\nПустой ли список? " + list.isEmpty());
            System.out.println("Размер: " + list.size());
            System.out.println("Массив значений: " + Arrays.toString(list.getValues()));
        }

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
    }
    public class zad3 {

        public class automaticrifle {
            private final int maxCapacity;
            private final int rateOfFire;
            private int currentAmmo;

            public automaticrifle() {
                this(30, 30);
            }

            public automaticrifle(int capacity) {
                this(capacity, Math.max(1, capacity / 2));
            }

            public automaticrifle(int capacity, int rateOfFire) {
                if (capacity <= 0) {
                    throw new IllegalArgumentException("Вместимость обоймы должна быть положительной.");
                }
                if (rateOfFire <= 0) {
                    throw new IllegalArgumentException("Скорострельность должна быть положительной.");
                }
                this.maxCapacity = capacity;
                this.rateOfFire = rateOfFire;
                this.currentAmmo = 0;
            }

            public int reload(int bullets) {
                if (bullets < 0) {
                    throw new IllegalArgumentException("Отрицательное число патронов");
                }
                int free = maxCapacity - currentAmmo;
                if (bullets <= free) {
                    currentAmmo += bullets;
                    return 0;
                } else {
                    currentAmmo = maxCapacity;
                    return bullets - free;
                }
            }

            public int unload() {
                int extracted = currentAmmo;
                currentAmmo = 0;
                return extracted;
            }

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

            public String fireForSeconds(int seconds) {
                if (seconds < 0) {
                    throw new IllegalArgumentException("Время не может быть отрицательным");
                }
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

            public String toString() {
                return "Патронов: " + currentAmmo + " / " + maxCapacity + ", Скорострельность: " + rateOfFire + " выстр/сек";
            }
        }

        public void run() {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Выберите способ создания автомата:");
            System.out.println("1 - по умолчанию (вместимость 30, скорострельность 30)");
            System.out.println("2 - указать вместимость (скорострельность = половине вместимости)");
            System.out.println("3 - указать вместимость и скорострельность вручную");

            automaticrifle rifle = null;

            while (rifle == null) {
                try {
                    System.out.print("Введите номер варианта (1/2/3): ");
                    int choice = scanner.nextInt();
                    scanner.nextLine();

                    switch (choice) {
                        case 1:
                            rifle = new automaticrifle();
                            break;
                        case 2:
                            System.out.print("Введите вместимость обоймы (целое положительное число): ");
                            int cap = scanner.nextInt();
                            scanner.nextLine();
                            rifle = new automaticrifle(cap);
                            break;
                        case 3:
                            System.out.print("Введите вместимость обоймы (целое положительное число): ");
                            int c = scanner.nextInt();
                            System.out.print("Введите скорострельность (целое положительное число, выстр/сек): ");
                            int r = scanner.nextInt();
                            scanner.nextLine();
                            rifle = new automaticrifle(c, r);
                            break;
                        default:
                            System.out.println("Ошибка: допустимы только 1, 2 или 3.");
                            continue;
                    }
                    System.out.println("Автомат создан: " + rifle);
                } catch (InputMismatchException e) {
                    System.out.println("Ошибка: введите целое число.");
                    scanner.nextLine();
                } catch (IllegalArgumentException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }

            System.out.println("\nДоступные команды:");
            System.out.println("r N   - зарядить N патронов");
            System.out.println("f     - короткая очередь (по скорострельности)");
            System.out.println("t N   - стрелять N секунд");
            System.out.println("u     - разрядить полностью");
            System.out.println("s     - показать статус");
            System.out.println("q     - выйти");

            while (true) {
                System.out.print(" ");
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    continue;
                }

                try {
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
                        System.out.println("Выход.");
                        break;
                    } else {
                        System.out.println("Неизвестная команда.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: после команды r или t должно следовать целое число.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }
        }
    }
    public class zad4 {
        abstract class Weapon {
            private int ammo;

            public Weapon(int ammo) {
                if (ammo < 0) throw new RuntimeException("Количество патронов не может быть отрицательным");
                this.ammo = ammo;
            }

            abstract void shoot();

            public int ammo() {
                return ammo;
            }

            public boolean getAmmo() {
                if (ammo == 0) {
                    return false;
                }
                ammo--;
                return true;
            }

            public int load(int ammo) {
                if (ammo < 0) throw new RuntimeException("Нельзя загрузить отрицательное количество патронов");
                int previous = this.ammo;
                this.ammo = ammo;
                return previous;
            }
        }
        public class zad3 {

            public class handgun extends Weapon {
                private final int maxCapacity = 7;

                public handgun() {
                    super(0);
                }
                public int reload(int bullets) {
                    if (bullets < 0) {
                        throw new IllegalArgumentException("Отрицательное число патронов");
                    }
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

                public int unload() {
                    int extracted = ammo();
                    load(0);
                    return extracted;
                }

                public String fire() {
                    if (getAmmo()) {
                        return "Бах!";
                    }
                    return "Клац!";
                }

                public void shoot() {
                    System.out.println(fire());
                }

                public String toString() {
                    return "Патронов: " + ammo() + " / " + maxCapacity;
                }
            }

            public void run() {
                handgun pistol = new handgun();
                System.out.println("Пистолет: " + pistol);
                System.out.println("Команды: r N, f, u, s, q");
                System.out.println("r N - зарядить N патронами");
                System.out.println("f - выстрел");
                System.out.println("u - разрядить");
                System.out.println("s - проверка магазина");
                System.out.println("q - выйти из программы");

                Scanner sc = new Scanner(System.in);
                while (true) {
                    String cmd = sc.nextLine().trim();
                    try {
                        if (cmd.equals("f")) {
                            System.out.println(pistol.fire());
                        } else if (cmd.startsWith("r ")) {
                            int n = Integer.parseInt(cmd.substring(2));
                            int extra = pistol.reload(n);
                            System.out.println(extra == 0
                                    ? "Заряжено: " + n
                                    : "Заряжено " + (n - extra) + ", " + extra + " осталось.");
                        } else if (cmd.equals("u")) {
                            System.out.println("Извлечено: " + pistol.unload());
                        } else if (cmd.equals("s")) {
                            System.out.println(pistol);
                        } else if (cmd.equals("q")) {
                            break;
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
    }
    public class zad58 {
        public interface ShooterWeapon {
            void shoot();
            String getName();
            String toString();
        }

        public class WeaponWrapper implements ShooterWeapon {
            private lab3.zad4.Weapon w;

            public WeaponWrapper(lab3.zad4.Weapon w) {
                this.w = w;
            }

            public void shoot() {
                w.shoot();
            }

            public String getName() {
                return w.getClass().getSimpleName();
            }

            public String toString() {
                return w.toString();
            }
        }

        public class AutoWrapper implements ShooterWeapon {
            private lab3.zad3.automaticrifle auto;

            public AutoWrapper(lab3.zad3.automaticrifle auto) {
                this.auto = auto;
            }

            public void shoot() {
                System.out.println(auto.fire());
            }

            public String getName() {
                return auto.getClass().getSimpleName();
            }

            public String toString() {
                return auto.toString();
            }
        }

        public class Shooter {
            private String name;
            private ShooterWeapon weapon;

            public Shooter(String name) {
                if (name == null || name.trim().isEmpty()) {
                    throw new IllegalArgumentException("Имя не может быть пустым");
                }
                this.name = name;
                this.weapon = null;
            }

            public ShooterWeapon getWeapon() {
                return weapon;
            }

            public void setWeapon(ShooterWeapon weapon) {
                this.weapon = weapon;
            }

            public void shoot() {
                if (weapon != null) {
                    System.out.print(name + ": ");
                    weapon.shoot();
                } else {
                    System.out.println(name + ": не может учавствовать в перестрелке");
                }
            }

            public String toString() {
                return "Стрелок '" + name + "', оружие: " +
                        (weapon == null ? "отсутствует" : weapon.getName());
            }
        }

        public void run() {
            Shooter noWeapon = new Shooter("Иван");
            Shooter withPistol = new Shooter("Пётр");
            Shooter withAuto = new Shooter("Алексей");

            lab3 outer = lab3.this;

            lab3.zad4 z4 = outer.new zad4();
            lab3.zad4.zad3 firearms4 = z4.new zad3();
            lab3.zad4.zad3.handgun pistol = firearms4.new handgun();
            pistol.reload(2);

            lab3.zad3 z3 = outer.new zad3();
            lab3.zad3.automaticrifle auto = z3.new automaticrifle();
            auto.reload(5);

            withPistol.setWeapon(new WeaponWrapper(pistol));
            withAuto.setWeapon(new AutoWrapper(auto));

            System.out.println("Созданы стрелки:");
            System.out.println(noWeapon);
            System.out.println(withPistol);
            System.out.println(withAuto);
            System.out.println();

            System.out.println("Все стрелки стреляют по одному разу:");
            noWeapon.shoot();
            withPistol.shoot();
            withAuto.shoot();

            System.out.println("\nСостояние оружия после выстрелов:");
            System.out.println(withPistol.getWeapon());
            System.out.println(withAuto.getWeapon());
        }
    }
    public class zad6 {

        public class Point {
            private final double x;
            private final double y;

            public Point(double x, double y) {
                this.x = x;
                this.y = y;
            }

            public double getX() {
                return x;
            }

            public double getY() {
                return y;
            }

            public String toString() {
                return "{" + x + ";" + y + "}";
            }

            public boolean equals(Object obj) {
                if (this == obj) return true;
                if (obj == null || getClass() != obj.getClass()) return false;
                Point other = (Point) obj;
                return Double.compare(this.x, other.x) == 0 &&
                        Double.compare(this.y, other.y) == 0;
            }

            public int hashCode() {
                long xBits = Double.doubleToLongBits(x);
                long yBits = Double.doubleToLongBits(y);
                return (int)(xBits ^ (xBits >>> 32)) * 31 +
                        (int)(yBits ^ (yBits >>> 32));
            }
        }

        public void run() {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Сравнение двух точек на плоскости");
            System.out.println("Две точки считаются одинаковыми, если их координаты X и Y совпадают.");

            Point p1 = inputPoint(scanner, 1);
            if (p1 == null) return;

            Point p2 = inputPoint(scanner, 2);
            if (p2 == null) return;

            System.out.println();
            System.out.println("Результат сравнения:");
            System.out.println("Точка 1: " + p1);
            System.out.println("Точка 2: " + p2);

            if (p1.equals(p2)) {
                System.out.println("Точки совпадают.");
            } else {
                System.out.println("Точки различаются.");
                if (p1.getX() != p2.getX()) {
                    System.out.println("Координата X разная: " + p1.getX() + " != " + p2.getX());
                }
                if (p1.getY() != p2.getY()) {
                    System.out.println("Координата Y разная: " + p1.getY() + " != " + p2.getY());
                }
            }

            System.out.println("Хэш-код точки 1: " + p1.hashCode());
            System.out.println("Хэш-код точки 2: " + p2.hashCode());
            System.out.println("Хэш-коды совпадают: " + (p1.hashCode() == p2.hashCode()));

            scanner.close();
        }

        private Point inputPoint(Scanner scanner, int number) {
            try {
                System.out.print("Введите координату X для точки " + number + ": ");
                double x = scanner.nextDouble();
                System.out.print("Введите координату Y для точки " + number + ": ");
                double y = scanner.nextDouble();
                return new Point(x, y);
            }   catch (InputMismatchException e) {
                System.out.println("Ошибка: введите число.");
                }

            return null;
        }
    }


    void main(String[] args) {
//        new lab3().new zad2().run();
//        new lab3().new zad1().new zad14(1).run();
//        new lab3().new zad1().new zad15().run();
//        new lab3().new zad4().new zad3().run();
//        new lab3().new zad58().run();
        new lab3().new zad6().run();

    }
}