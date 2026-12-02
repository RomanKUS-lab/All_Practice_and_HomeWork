package semester1.practice01;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

public class Practice13 {

    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10();
        task11();
        task12();
        task13();
        task14();
        task15();
        task16();
        task17();
        task18();
        task19();
        task20();
        task21();
        task22();
        task23();
        task24();
        task25();
        task26();
        task27();
        task28();
        task29();
        runFinalSummary();
    }

    static void header(int n) {
        System.out.println("\n===== Завдання " + n + " =====");
    }

    // ---------- Блок 1 ----------

    static void task1() {
        header(1);
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Олег", "+380501111111");
        phoneBook.put("Анна", "+380502222222");
        phoneBook.put("Максим", "+380503333333");
        phoneBook.put("Ірина", "+380504444444");

        System.out.println("Анна: " + phoneBook.get("Анна"));
        System.out.println("Тарас: " + phoneBook.get("Тарас")); // null
        phoneBook.put("Олег", "+380509999999");
        phoneBook.remove("Максим");
        System.out.println("Розмір: " + phoneBook.size());
        System.out.println(phoneBook);
    }

    public static double convertToUah(HashMap<String, Double> rates, String currency, double amount) {
        if (!rates.containsKey(currency)) {
            System.out.println("Увага: валюти " + currency + " немає");
            return 0.0;
        }
        return amount * rates.get(currency);
    }

    static void task2() {
        header(2);
        HashMap<String, Double> currencyRates = new HashMap<>();
        currencyRates.put("USD", 41.2);
        currencyRates.put("EUR", 44.8);
        currencyRates.put("GBP", 52.1);

        System.out.println(convertToUah(currencyRates, "USD", 100));
        System.out.println(convertToUah(currencyRates, "PLN", 100));
        System.out.println(currencyRates.getOrDefault("PLN", 0.0));
        System.out.println(currencyRates.containsValue(44.8));
    }

    static void task3() {
        header(3);
        HashMap<String, String> settings = new HashMap<>();
        settings.put("theme", "dark");
        settings.put("lang", "uk");

        System.out.println(settings.putIfAbsent("theme", "light") + " " + settings);
        System.out.println(settings.putIfAbsent("fontSize", "14") + " " + settings);
        System.out.println(settings.replace("lang", "en") + " " + settings);
        System.out.println(settings.replace("missingKey", "123") + " " + settings);
    }

    public static String translate(HashMap<String, String> dict, String word) {
        if (word == null) {
            return "Невідомо";
        }
        return dict.getOrDefault(word.trim().toLowerCase(), "Переклад не знайдено");
    }

    static void task4() {
        header(4);
        HashMap<String, String> dict = new HashMap<>();
        dict.put("apple", "яблуко");
        dict.put("book", "книга");
        dict.put("cat", "кіт");
        dict.put("dog", "собака");
        dict.put("house", "будинок");
        dict.put("water", "вода");

        System.out.println(translate(dict, "Apple"));
        System.out.println(translate(dict, "  BOOK  "));
        System.out.println(translate(dict, "unknown"));
        System.out.println(translate(dict, null));
    }

    public static String login(HashMap<String, String> db, String user, String pass) {
        if (!db.containsKey(user)) {
            return "Користувача не знайдено";
        }
        if (db.get(user).equals(pass)) {
            return "Вхід успішний";
        }
        return "Невірний пароль";
    }

    static void task5() {
        header(5);
        HashMap<String, String> credentials = new HashMap<>();
        credentials.put("admin", "admin123");
        credentials.put("oleg", "qwerty");
        credentials.put("anna", "pass42");
        credentials.put("max", "java25");

        System.out.println(login(credentials, "anna", "pass42"));
        System.out.println(login(credentials, "anna", "wrong"));
        System.out.println(login(credentials, "taras", "123"));
    }

    public static void addPoints(HashMap<String, Integer> map, String client, int points) {
        if (points > 0) {
            map.put(client, map.getOrDefault(client, 0) + points);
        }
    }

    public static boolean spendPoints(HashMap<String, Integer> map, String client, int cost) {
        int balance = map.getOrDefault(client, 0);
        if (cost <= 0 || balance < cost) {
            return false;
        }
        map.put(client, balance - cost);
        return true;
    }

    static void task6() {
        header(6);
        HashMap<String, Integer> bonuses = new HashMap<>();
        addPoints(bonuses, "Анна", 50);
        addPoints(bonuses, "Анна", 30);
        System.out.println(spendPoints(bonuses, "Анна", 100)); // false
        System.out.println(spendPoints(bonuses, "Анна", 60));  // true
        System.out.println(bonuses);
    }

    // ---------- Блок 2 ----------

    static void task7() {
        header(7);
        HashMap<String, Integer> grades = new HashMap<>();
        grades.put("Java", 95);
        grades.put("Math", 82);
        grades.put("SQL", 88);
        grades.put("Git", 100);
        grades.put("English", 75);

        for (String subject : grades.keySet()) {
            System.out.println(subject);
        }
        int sum = 0;
        for (int grade : grades.values()) {
            sum += grade;
        }
        System.out.println("Сума: " + sum + ", середній: " + (double) sum / grades.size());
        for (Map.Entry<String, Integer> e : grades.entrySet()) {
            System.out.printf("%-10s: %3d%n", e.getKey(), e.getValue());
        }
    }

    static void task8() {
        header(8);
        HashMap<String, Double> menu = new HashMap<>();
        menu.put("Борщ", 120.0);
        menu.put("Вареники", 110.0);
        menu.put("Стейк", 390.0);
        menu.put("Салат", 95.0);
        menu.put("Чай", 45.0);
        menu.put("Піца", 220.0);

        Map.Entry<String, Double> max = null;
        Map.Entry<String, Double> min = null;
        double sum = 0;
        for (Map.Entry<String, Double> e : menu.entrySet()) {
            if (max == null || e.getValue() > max.getValue()) {
                max = e;
            }
            if (min == null || e.getValue() < min.getValue()) {
                min = e;
            }
            sum += e.getValue();
        }
        System.out.println("Найдорожча: " + max);
        System.out.println("Найдешевша: " + min);
        System.out.printf("Середня ціна: %.2f%n", sum / menu.size());
    }

    public static void applyPercentChange(HashMap<String, Double> prices, double percent) {
        for (Map.Entry<String, Double> e : prices.entrySet()) {
            e.setValue(e.getValue() * (1 + percent / 100.0));
        }
    }

    static void task9() {
        header(9);
        HashMap<String, Double> prices = new HashMap<>();
        prices.put("Хліб", 30.0);
        prices.put("Молоко", 45.0);
        prices.put("Сир", 180.0);
        prices.put("Масло", 90.0);
        prices.put("Сік", 60.0);

        applyPercentChange(prices, 10);
        applyPercentChange(prices, -5);
        for (Map.Entry<String, Double> e : prices.entrySet()) {
            System.out.printf("%s: %.2f%n", e.getKey(), e.getValue());
        }
    }

    static void task10() {
        header(10);
        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("Ручка", 10);
        stock.put("Зошит", 0);
        stock.put("Олівець", 5);
        stock.put("Гумка", 0);
        stock.put("Лінійка", 3);
        stock.put("Маркер", 7);

        // Виняток демонструємо на копії, щоб не зіпсувати оригінал
        HashMap<String, Integer> demo = new HashMap<>(stock);
        try {
            for (String k : demo.keySet()) {
                demo.remove(k);
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Спіймано ConcurrentModificationException");
        }

        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() <= 0) {
                it.remove();
            }
        }
        System.out.println(stock);
    }

    public static HashMap<String, Integer> filterPassed(HashMap<String, Integer> all, int minScore) {
        HashMap<String, Integer> passed = new HashMap<>();
        for (Map.Entry<String, Integer> e : all.entrySet()) {
            if (e.getValue() >= minScore) {
                passed.put(e.getKey(), e.getValue());
            }
        }
        return passed;
    }

    static void task11() {
        header(11);
        HashMap<String, Integer> results = new HashMap<>();
        results.put("Шевченко", 91);
        results.put("Коваленко", 55);
        results.put("Бондар", 73);
        results.put("Мельник", 60);
        results.put("Ткачук", 42);
        results.put("Кравець", 84);
        results.put("Олійник", 59);

        HashMap<String, Integer> passed = filterPassed(results, 60);
        System.out.println("Всього: " + results.size());
        System.out.println("Склали: " + passed);
    }

    public static ArrayList<String> findCitiesByCountry(HashMap<String, String> map, String targetCountry) {
        ArrayList<String> cities = new ArrayList<>();
        for (Map.Entry<String, String> e : map.entrySet()) {
            if (e.getValue().equals(targetCountry)) {
                cities.add(e.getKey());
            }
        }
        return cities;
    }

    static void task12() {
        header(12);
        HashMap<String, String> countryByCity = new HashMap<>();
        countryByCity.put("Київ", "Україна");
        countryByCity.put("Львів", "Україна");
        countryByCity.put("Варшава", "Польща");
        countryByCity.put("Краків", "Польща");
        countryByCity.put("Берлін", "Німеччина");

        System.out.println(findCitiesByCountry(countryByCity, "Україна"));
        System.out.println(findCitiesByCountry(countryByCity, "Польща"));
    }

    // ---------- Блок 3 ----------

    static void task13() {
        header(13);
        String text = "Java це мова і Java це інструмент і Java це круто";
        HashMap<String, Integer> counts = new HashMap<>();
        for (String word : text.toLowerCase().split(" ")) {
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }
        String top = null;
        for (String word : counts.keySet()) {
            if (top == null || counts.get(word) > counts.get(top)) {
                top = word;
            }
        }
        System.out.println(counts);
        // "java" і "це" зустрічаються однаково часто, виводиться одне з них
        System.out.println("Найчастіше: " + top + " (" + counts.get(top) + ")");
    }

    public static HashMap<Character, Integer> countChars(String text) {
        HashMap<Character, Integer> counts = new HashMap<>();
        for (char c : text.toLowerCase().toCharArray()) {
            if (c != ' ') {
                counts.put(c, counts.getOrDefault(c, 0) + 1);
            }
        }
        return counts;
    }

    public static boolean areAnagrams(String a, String b) {
        return countChars(a).equals(countChars(b));
    }

    static void task14() {
        header(14);
        System.out.println(areAnagrams("listen", "silent"));
        System.out.println(areAnagrams("Java", "avaj"));
        System.out.println(areAnagrams("hello", "world"));
    }

    static void task15() {
        header(15);
        String[] names = {"Анна", "Олег", "Анна", "Ірина", "Анна", "Олег",
                "Ірина", "Анна", "Олег", "Анна", "Ірина", "Анна"};
        ArrayList<String> ballots = new ArrayList<>();
        for (String n : names) {
            ballots.add(n);
        }
        HashMap<String, Integer> tally = new HashMap<>();
        for (String vote : ballots) {
            tally.put(vote, tally.getOrDefault(vote, 0) + 1);
        }
        String winner = null;
        int best = 0;
        for (Map.Entry<String, Integer> e : tally.entrySet()) {
            System.out.printf("%s: %d (%.1f%%)%n", e.getKey(), e.getValue(),
                    e.getValue() * 100.0 / ballots.size());
            if (e.getValue() > best) {
                best = e.getValue();
                winner = e.getKey();
            }
        }
        System.out.println("Переможець: " + winner);
    }

    static void task16() {
        header(16);
        String[] categories = {"Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"};
        double[] amounts = {250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0};
        HashMap<String, Double> total = new HashMap<>();
        for (int i = 0; i < categories.length; i++) {
            total.put(categories[i], total.getOrDefault(categories[i], 0.0) + amounts[i]);
        }
        String top = null;
        for (String c : total.keySet()) {
            if (top == null || total.get(c) > total.get(top)) {
                top = c;
            }
        }
        System.out.println(total);
        System.out.println("Найбільші витрати: " + top);
    }

    public static HashMap<String, Integer> mergeStocks(HashMap<String, Integer> a, HashMap<String, Integer> b) {
        HashMap<String, Integer> result = new HashMap<>(a);
        for (Map.Entry<String, Integer> e : b.entrySet()) {
            result.put(e.getKey(), result.getOrDefault(e.getKey(), 0) + e.getValue());
        }
        return result;
    }

    static void task17() {
        header(17);
        HashMap<String, Integer> warehouseA = new HashMap<>();
        warehouseA.put("Ноутбук", 5);
        warehouseA.put("Миша", 20);
        HashMap<String, Integer> warehouseB = new HashMap<>();
        warehouseB.put("Миша", 15);
        warehouseB.put("Монітор", 7);

        System.out.println(mergeStocks(warehouseA, warehouseB));
        System.out.println("A: " + warehouseA + ", B: " + warehouseB);
    }

    public static boolean canFulfillOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order) {
        for (Map.Entry<String, Integer> e : order.entrySet()) {
            if (warehouse.getOrDefault(e.getKey(), 0) < e.getValue()) {
                return false;
            }
        }
        return true;
    }

    static void processOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order) {
        if (canFulfillOrder(warehouse, order)) {
            for (Map.Entry<String, Integer> e : order.entrySet()) {
                warehouse.put(e.getKey(), warehouse.get(e.getKey()) - e.getValue());
            }
            System.out.println("Виконано. Залишки: " + warehouse);
            return;
        }
        for (Map.Entry<String, Integer> e : order.entrySet()) {
            int missing = e.getValue() - warehouse.getOrDefault(e.getKey(), 0);
            if (missing > 0) {
                System.out.println("Не вистачає: " + e.getKey() + " - " + missing);
            }
        }
    }

    static void task18() {
        header(18);
        HashMap<String, Integer> warehouse = new HashMap<>();
        warehouse.put("Яблуко", 10);
        warehouse.put("Банан", 5);
        HashMap<String, Integer> order = new HashMap<>();
        order.put("Яблуко", 4);
        order.put("Банан", 3);

        processOrder(warehouse, order);
        processOrder(warehouse, order);
    }

    // ---------- Блок 4 ----------

    static class Student {
        private String id;
        private String fullName;
        private double gpa;

        Student(String id, String fullName, double gpa) {
            this.id = id;
            this.fullName = fullName;
            this.gpa = gpa;
        }

        String getId() { return id; }
        double getGpa() { return gpa; }
        void setGpa(double gpa) { this.gpa = gpa; }

        @Override
        public String toString() { return id + " " + fullName + " " + gpa; }
    }

    static void task19() {
        header(19);
        HashMap<String, Student> registry = new HashMap<>();
        Student[] students = {
                new Student("ST-101", "Анна Бондар", 91),
                new Student("ST-102", "Олег Мельник", 74),
                new Student("ST-103", "Ірина Ткачук", 55),
                new Student("ST-104", "Максим Кравець", 48)
        };
        for (Student s : students) {
            registry.put(s.getId(), s);
        }
        Student found = registry.get("ST-102");
        if (found != null) {
            found.setGpa(80);
        }
        Iterator<Map.Entry<String, Student>> it = registry.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().getGpa() < 60.0) {
                it.remove();
            }
        }
        System.out.println(registry.values());
    }

    // Поля final: якби x чи y змінилися, змінився б hashCode(),
    // і HashMap шукала б ключ в іншій комірці.
    static final class Point2D {
        private final int x;
        private final int y;

        Point2D(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Point2D)) return false;
            Point2D p = (Point2D) o;
            return x == p.x && y == p.y;
        }

        @Override
        public int hashCode() { return Objects.hash(x, y); }

        @Override
        public String toString() { return "(" + x + ", " + y + ")"; }
    }

    static void task20() {
        header(20);
        HashMap<Point2D, String> mapCells = new HashMap<>();
        mapCells.put(new Point2D(0, 0), "Ліс");
        mapCells.put(new Point2D(1, 2), "Річка");
        mapCells.put(new Point2D(2, 3), "Місто");
        mapCells.put(new Point2D(4, 1), "Ліс");
        System.out.println(mapCells.get(new Point2D(2, 3)));
    }

    static class ConfigManager {
        private HashMap<String, String> params = new HashMap<>();

        void setParam(String key, String value) {
            if (key != null && !key.isBlank()) {
                params.put(key, value);
            }
        }

        String getParam(String key, String defaultValue) {
            return params.getOrDefault(key, defaultValue);
        }

        HashMap<String, String> getAllParamsCopy() {
            return new HashMap<>(params);
        }
    }

    static void task21() {
        header(21);
        ConfigManager cfg = new ConfigManager();
        cfg.setParam("theme", "dark");
        cfg.setParam("", "ignored");
        HashMap<String, String> copy = cfg.getAllParamsCopy();
        copy.clear();
        System.out.println("Копія: " + copy);
        System.out.println("Оригінал: " + cfg.getAllParamsCopy());
        System.out.println(cfg.getParam("lang", "uk"));
    }

    static class Product {
        private String sku;
        private String name;
        private double price;

        Product(String sku, String name, double price) {
            this.sku = sku;
            this.name = name;
            this.price = price;
        }

        String getSku() { return sku; }
        double getPrice() { return price; }

        @Override
        public String toString() { return name + " " + price; }
    }

    static class StoreCatalog {
        private HashMap<String, Product> productsBySku = new HashMap<>();

        boolean addProduct(Product p) {
            if (productsBySku.containsKey(p.getSku())) {
                return false;
            }
            productsBySku.put(p.getSku(), p);
            return true;
        }

        Product findBySku(String sku) {
            return productsBySku.get(sku);
        }

        void removeExpensive(double maxPrice) {
            Iterator<Map.Entry<String, Product>> it = productsBySku.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().getPrice() > maxPrice) {
                    it.remove();
                }
            }
        }

        double getAveragePrice() {
            if (productsBySku.isEmpty()) {
                return 0.0;
            }
            double sum = 0;
            for (Product p : productsBySku.values()) {
                sum += p.getPrice();
            }
            return sum / productsBySku.size();
        }
    }

    static void task22() {
        header(22);
        StoreCatalog catalog = new StoreCatalog();
        catalog.addProduct(new Product("SKU-1", "Миша", 500));
        catalog.addProduct(new Product("SKU-2", "Ноутбук", 30000));
        catalog.addProduct(new Product("SKU-3", "Клавіатура", 1500));
        System.out.println(catalog.addProduct(new Product("SKU-1", "Дублікат", 1)));
        System.out.println(catalog.findBySku("SKU-2"));
        catalog.removeExpensive(10000);
        System.out.println(catalog.getAveragePrice());
    }

    abstract static class Shape {
        private String id;

        Shape(String id) { this.id = id; }

        String getId() { return id; }

        abstract double getArea();
    }

    static class Circle extends Shape {
        private double radius;

        Circle(String id, double radius) {
            super(id);
            this.radius = radius;
        }

        @Override
        double getArea() { return Math.PI * radius * radius; }
    }

    static class Rectangle extends Shape {
        private double width;
        private double height;

        Rectangle(String id, double width, double height) {
            super(id);
            this.width = width;
            this.height = height;
        }

        @Override
        double getArea() { return width * height; }
    }

    static void task23() {
        header(23);
        HashMap<String, Shape> canvas = new HashMap<>();
        Shape[] shapes = {new Circle("C-1", 3), new Circle("C-2", 1),
                new Rectangle("R-1", 4, 5), new Rectangle("R-2", 2, 3)};
        for (Shape s : shapes) {
            canvas.put(s.getId(), s);
        }
        System.out.println("Площа C-1: " + canvas.get("C-1").getArea());
        double total = 0;
        for (Shape s : canvas.values()) {
            total += s.getArea();
        }
        System.out.println("Сумарна площа: " + total);
        Iterator<Map.Entry<String, Shape>> it = canvas.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().getArea() < 15.0) {
                it.remove();
            }
        }
        System.out.println("Залишились: " + canvas.keySet());
    }

    interface Command {
        void execute();
    }

    static class HelpCommand implements Command {
        public void execute() { System.out.println("Довідка"); }
    }

    static class StatusCommand implements Command {
        public void execute() { System.out.println("Статус: OK"); }
    }

    static class VersionCommand implements Command {
        public void execute() { System.out.println("Версія 1.0"); }
    }

    static void task24() {
        header(24);
        HashMap<String, Command> commands = new HashMap<>();
        commands.put("/help", new HelpCommand());
        commands.put("/status", new StatusCommand());
        commands.put("/version", new VersionCommand());

        String[] input = {"/help", "/status", "/unknown", "/version"};
        for (String name : input) {
            Command cmd = commands.get(name);
            if (cmd != null) {
                cmd.execute();
            }
        }
    }

    // ---------- Блок 5 ----------

    public static void addStudentToGroup(HashMap<String, ArrayList<String>> groups,
                                         String groupName, String studentName) {
        if (!groups.containsKey(groupName)) {
            groups.put(groupName, new ArrayList<>());
        }
        groups.get(groupName).add(studentName);
    }

    static void task25() {
        header(25);
        HashMap<String, ArrayList<String>> groups = new HashMap<>();
        addStudentToGroup(groups, "КН-11", "Анна");
        addStudentToGroup(groups, "КН-11", "Олег");
        addStudentToGroup(groups, "КН-12", "Ірина");
        addStudentToGroup(groups, "КН-12", "Максим");
        addStudentToGroup(groups, "ІПЗ-11", "Тарас");
        addStudentToGroup(groups, "ІПЗ-11", "Марія");
        for (Map.Entry<String, ArrayList<String>> e : groups.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue() + " (" + e.getValue().size() + ")");
        }
    }

    static void registerVisitor(HashMap<String, HashSet<String>> map, String event, String visitor) {
        if (!map.containsKey(event)) {
            map.put(event, new HashSet<>());
        }
        map.get(event).add(visitor);
    }

    static void task26() {
        header(26);
        HashMap<String, HashSet<String>> eventVisitors = new HashMap<>();
        registerVisitor(eventVisitors, "Java Meetup", "Анна");
        registerVisitor(eventVisitors, "Java Meetup", "Олег");
        registerVisitor(eventVisitors, "Java Meetup", "Анна");
        registerVisitor(eventVisitors, "Hackathon", "Анна");
        registerVisitor(eventVisitors, "Hackathon", "Ірина");
        System.out.println(eventVisitors);

        HashSet<String> common = new HashSet<>(eventVisitors.get("Java Meetup"));
        common.retainAll(eventVisitors.get("Hackathon"));
        System.out.println("Спільні: " + common);
    }

    static class Vector2D {
        private double x;
        private double y;

        Vector2D(double x, double y) {
            this.x = x;
            this.y = y;
        }

        double length() { return Math.sqrt(x * x + y * y); }
    }

    static void task27() {
        header(27);
        HashMap<String, Vector2D> vectors = new HashMap<>();
        vectors.put("v1", new Vector2D(3, 4));
        vectors.put("v2", new Vector2D(1, 1));
        vectors.put("v3", new Vector2D(6, 8));
        vectors.put("v4", new Vector2D(0, 2));
        vectors.put("v5", new Vector2D(5, 5));

        HashMap<String, Double> lengths = new HashMap<>();
        String longest = null;
        for (Map.Entry<String, Vector2D> e : vectors.entrySet()) {
            lengths.put(e.getKey(), e.getValue().length());
            if (longest == null || lengths.get(e.getKey()) > lengths.get(longest)) {
                longest = e.getKey();
            }
        }
        System.out.println(lengths);
        System.out.println("Найдовший: " + longest);
    }

    static class Transaction {
        private String client;
        private double amount;

        Transaction(String client, double amount) {
            this.client = client;
            this.amount = amount;
        }

        String getClient() { return client; }
        double getAmount() { return amount; }
    }

    static void task28() {
        header(28);
        ArrayList<Transaction> list = new ArrayList<>();
        list.add(new Transaction("Анна", 1000));
        list.add(new Transaction("Олег", 500));
        list.add(new Transaction("Анна", -200));
        list.add(new Transaction("Ірина", 2000));
        list.add(new Transaction("Олег", 700));
        list.add(new Transaction("Ірина", -1500));
        list.add(new Transaction("Анна", 300));
        list.add(new Transaction("Олег", -300));

        HashMap<String, Double> finalBalances = new HashMap<>();
        HashMap<String, Integer> txCounts = new HashMap<>();
        for (Transaction t : list) {
            finalBalances.put(t.getClient(), finalBalances.getOrDefault(t.getClient(), 0.0) + t.getAmount());
            txCounts.put(t.getClient(), txCounts.getOrDefault(t.getClient(), 0) + 1);
        }
        String richest = null;
        for (String c : finalBalances.keySet()) {
            System.out.println(c + ": баланс " + finalBalances.get(c) + ", операцій " + txCounts.get(c));
            if (richest == null || finalBalances.get(c) > finalBalances.get(richest)) {
                richest = c;
            }
        }
        System.out.println("Найбільший баланс: " + richest);
    }

    public static boolean craftItem(HashMap<String, Integer> inv, HashMap<String, Integer> recipe) {
        if (!canFulfillOrder(inv, recipe)) {
            return false;
        }
        for (Map.Entry<String, Integer> e : recipe.entrySet()) {
            inv.put(e.getKey(), inv.get(e.getKey()) - e.getValue());
        }
        Iterator<Map.Entry<String, Integer>> it = inv.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() == 0) {
                it.remove();
            }
        }
        return true;
    }

    static void task29() {
        header(29);
        HashMap<String, Integer> inventory = new HashMap<>();
        inventory.put("Wood", 5);
        inventory.put("Iron", 3);
        inventory.put("Coal", 2);
        HashMap<String, Integer> swordRecipe = new HashMap<>();
        swordRecipe.put("Iron", 2);
        swordRecipe.put("Wood", 1);

        System.out.println(craftItem(inventory, swordRecipe) + " " + inventory);
        System.out.println(craftItem(inventory, swordRecipe) + " " + inventory);
    }

    static void runFinalSummary() {
        header(30);
        HashMap<String, Product> products = new HashMap<>();
        products.put("A", new Product("A", "Кава", 65));
        products.put("B", new Product("B", "Чай", 45));

        HashMap<String, Integer> frequency = new HashMap<>();
        for (String sku : new String[]{"A", "B", "A"}) {
            frequency.put(sku, frequency.getOrDefault(sku, 0) + 1);
        }

        Iterator<Map.Entry<String, Product>> it = products.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().getPrice() < 50) {
                it.remove();
            }
        }
        System.out.println("Товари: " + new HashMap<>(products)); // захисна копія
        System.out.println("Частоти: " + frequency);

        HashMap<String, Shape> shapes = new HashMap<>();
        shapes.put("C", new Circle("C", 1));
        shapes.put("R", new Rectangle("R", 2, 3));
        for (Map.Entry<String, Shape> e : shapes.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue().getArea()); // поліморфізм
        }
    }
}
