package semester1.practice12;

import java.util.*;

public class Practice12 {

    public static void main(String[] args) {
        task1(); task2(); task3(); task4(); task5(); task6(); task7(); task8();
        task9(); task10(); task11(); task12(); task13(); task14(); task15(); task16();
        task17(); task18(); task19(); task20(); task21(); task22(); task23(); task24();
        task25(); task26(); task27(); task28(); task29(); task30(); task31(); task32();
        task33(); task34(); task35(); task36(); task37(); task38(); task39();
        runFinalSummary();
    }

    static void header(int n) { System.out.println("\n===== Завдання " + n + " ====="); }

    // ---------- Блок 1 ----------

    static void task1() {
        header(1);
        Set<String> langs = new HashSet<>();
        for (String l : new String[]{"Java", "Python", "C++", "Java", "Kotlin", "Python"}) {
            System.out.println(l + " -> " + langs.add(l));
        }
        System.out.println("size=" + langs.size() + ", Java=" + langs.contains("Java") + ", Rust=" + langs.contains("Rust"));
        langs.remove("C++");
        System.out.println(langs);
    }

    static void task2() {
        header(2);
        List<String> cities = List.of("Львів", "Київ", "Одеса", "Дніпро", "Харків", "Київ", "Львів", "Чернівці");
        System.out.println(new HashSet<>(cities));       // порядок не гарантований (залежить від хешів)
        System.out.println(new LinkedHashSet<>(cities)); // порядок першого додавання
        System.out.println(new TreeSet<>(cities));       // відсортовано за кодами символів
    }

    public static List<String> deduplicatePreserveOrder(List<String> input) {
        return new ArrayList<>(new LinkedHashSet<>(input));
    }

    static void task3() {
        header(3);
        List<String> rawLogs = new ArrayList<>(List.of("192.168.1.10", "10.0.0.1", "192.168.1.10", "10.0.0.2",
                "172.16.0.5", "10.0.0.1", "192.168.1.10", "8.8.8.8", "1.1.1.1", "8.8.8.8", "10.0.0.3", "10.0.0.4"));
        List<String> unique = deduplicatePreserveOrder(rawLogs);
        System.out.println("До: " + rawLogs.size() + ", після: " + unique.size()
                + ", відкинуто: " + (rawLogs.size() - unique.size()));
        System.out.println(unique);
    }

    public static String findFirstDuplicate(List<String> ids) {
        Set<String> seen = new HashSet<>();
        for (String id : ids) {
            if (!seen.add(id)) return id;
        }
        return null;
    }

    static void task4() {
        header(4);
        System.out.println(findFirstDuplicate(List.of("R1", "R2", "R3", "R2", "R1")));
        System.out.println(findFirstDuplicate(List.of("R1", "R2", "R3")));
    }

    static void task5() {
        header(5);
        String text = "Java is fast, Java is safe! Collections: List, Set, and Iterator.";
        String[] words = text.replaceAll("\\p{Punct}", "").toLowerCase().trim().split("\\s+");
        TreeSet<String> unique = new TreeSet<>(Arrays.asList(words));
        System.out.printf("Слів: %d, унікальних: %d, перше: %s, останнє: %s, різноманіття: %.1f%%%n",
                words.length, unique.size(), unique.first(), unique.last(), unique.size() * 100.0 / words.length);
    }

    public static boolean registerPromoCode(Set<String> activeCodes, String code) {
        if (code == null || code.isBlank()) return false;
        return activeCodes.add(code.trim().toUpperCase());
    }

    static void task6() {
        header(6);
        for (Set<String> set : List.of(new HashSet<String>(), new LinkedHashSet<String>())) {
            System.out.println(set.add(null) + " " + set.add(null) + " size=" + set.size());
        }
        try {
            new TreeSet<String>().add(null);
        } catch (NullPointerException e) {
            System.out.println("TreeSet не приймає null");
        }
        Set<String> codes = new HashSet<>();
        System.out.println(registerPromoCode(codes, "sale10"));
        System.out.println(registerPromoCode(codes, "SALE10"));
        System.out.println(registerPromoCode(codes, "  "));
        System.out.println(registerPromoCode(codes, null));
    }

    static void task7() {
        header(7);
        TreeSet<Double> t = new TreeSet<>(List.of(-4.5, 0.0, 12.3, 18.7, 22.1, 25.0, 31.4, 36.6, 40.2, 15.5));
        System.out.println("min=" + t.first() + ", max=" + t.last());
        System.out.println("< 20: " + t.headSet(20.0));
        System.out.println(">= 25: " + t.tailSet(25.0));
        System.out.println("[15; 32): " + t.subSet(15.0, 32.0));
        System.out.println("floor(20)=" + t.floor(20.0) + ", ceiling(20)=" + t.ceiling(20.0));
    }

    static long timeContains(Collection<Integer> c) {
        long start = System.nanoTime();
        int found = 0;
        // 5 000 наявних (95 000..99 999) і 5 000 відсутніх (100 000..104 999)
        for (int i = 95_000; i < 105_000; i++) {
            if (c.contains(i)) found++;
        }
        long time = System.nanoTime() - start;
        assert found == 5_000;
        return time;
    }

    static void task8() {
        header(8);
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 100_000; i++) list.add(i);
        Set<Integer> set = new HashSet<>(list);
        long a = timeContains(list);
        long b = timeContains(set);
        System.out.printf("ArrayList: %.2f мс, HashSet: %.2f мс, швидше у %.0f разів%n",
                a / 1e6, b / 1e6, (double) a / b);
    }

    // ---------- Блок 2 ----------

    static class SetMathUtils {
        static <T> Set<T> union(Set<T> a, Set<T> b) {
            Set<T> r = new LinkedHashSet<>(a);
            r.addAll(b);
            return r;
        }
        static <T> Set<T> intersection(Set<T> a, Set<T> b) {
            Set<T> r = new LinkedHashSet<>(a);
            r.retainAll(b);
            return r;
        }
        static <T> Set<T> difference(Set<T> a, Set<T> b) {
            Set<T> r = new LinkedHashSet<>(a);
            r.removeAll(b);
            return r;
        }
        static <T> Set<T> symmetricDifference(Set<T> a, Set<T> b) {
            return difference(union(a, b), intersection(a, b));
        }
    }

    static void task9() {
        header(9);
        Set<Integer> a = new HashSet<>(List.of(1, 2, 3, 4, 5));
        Set<Integer> b = new HashSet<>(List.of(4, 5, 6, 7, 8));
        System.out.println("union " + SetMathUtils.union(a, b));
        System.out.println("intersection " + SetMathUtils.intersection(a, b));
        System.out.println("difference " + SetMathUtils.difference(a, b));
        System.out.println("symmetric " + SetMathUtils.symmetricDifference(a, b));
        System.out.println("a=" + a + ", b=" + b);
        assert a.size() == 5 && b.size() == 5;
    }

    static double jaccard(Set<String> a, Set<String> b) {
        if (a.isEmpty() && b.isEmpty()) return 1.0;
        return (double) SetMathUtils.intersection(a, b).size() / SetMathUtils.union(a, b).size();
    }

    static void task10() {
        header(10);
        Set<String> vacancy = Set.of("Java", "SQL", "Git", "Spring");
        List<Set<String>> candidates = List.of(Set.of("Java", "SQL", "Git"),
                Set.of("Python", "Docker", "Git"), Set.of("Java", "Spring", "Docker", "SQL", "Git"));
        for (int i = 0; i < candidates.size(); i++) {
            System.out.printf("Кандидат %d: %.1f%%, бракує %s%n", i + 1,
                    jaccard(candidates.get(i), vacancy) * 100, SetMathUtils.difference(vacancy, candidates.get(i)));
        }
    }

    static boolean hasAccess(Set<String> userPerms, Set<String> requiredPerms) {
        return userPerms.containsAll(requiredPerms);
    }

    static Set<String> getMissingPermissions(Set<String> userPerms, Set<String> requiredPerms) {
        return SetMathUtils.difference(requiredPerms, userPerms);
    }

    static void task11() {
        header(11);
        Set<String> user = Set.of("READ", "WRITE", "EXPORT");
        for (Set<String> req : List.of(Set.of("READ", "WRITE"), Set.of("READ", "DELETE"), Set.<String>of())) {
            System.out.println(req + " -> " + hasAccess(user, req) + ", бракує " + getMissingPermissions(user, req));
        }
    }

    static class BrokenPoint2D {
        private final int x, y;
        BrokenPoint2D(int x, int y) { this.x = x; this.y = y; }
    }

    static final class ValidPoint2D {
        private final int x, y;
        ValidPoint2D(int x, int y) { this.x = x; this.y = y; }
        @Override public boolean equals(Object o) {
            return o instanceof ValidPoint2D p && x == p.x && y == p.y;
        }
        @Override public int hashCode() { return Objects.hash(x, y); }
        @Override public String toString() { return "(" + x + "," + y + ")"; }
    }

    static void task12() {
        header(12);
        Set<BrokenPoint2D> broken = new HashSet<>();
        Set<ValidPoint2D> valid = new HashSet<>();
        for (int[] p : new int[][]{{0, 0}, {3, 4}, {0, 0}, {3, 4}}) {
            broken.add(new BrokenPoint2D(p[0], p[1]));
            valid.add(new ValidPoint2D(p[0], p[1]));
        }
        System.out.println("Broken: " + broken.size() + ", Valid: " + valid.size());
        System.out.println("Broken contains (3,4): " + broken.contains(new BrokenPoint2D(3, 4)));
        System.out.println("Valid contains (3,4): " + valid.contains(new ValidPoint2D(3, 4)));
    }

    static class StudentRecord {
        private final String studentId;
        private String fullName;
        private double gpa;
        StudentRecord(String studentId, String fullName, double gpa) {
            this.studentId = studentId; this.fullName = fullName; this.gpa = gpa;
        }
        double getGpa() { return gpa; }
        @Override public boolean equals(Object o) {
            return o instanceof StudentRecord s && studentId.equals(s.studentId);
        }
        @Override public int hashCode() { return studentId.hashCode(); }
        @Override public String toString() { return studentId + " " + fullName + " " + gpa; }
    }

    static void task13() {
        header(13);
        Set<StudentRecord> set = new HashSet<>();
        for (StudentRecord s : List.of(new StudentRecord("S1", "Анна", 91), new StudentRecord("S2", "Олег", 78),
                new StudentRecord("S3", "Ірина", 85), new StudentRecord("S4", "Максим", 66),
                new StudentRecord("S1", "Анна", 99))) {
            System.out.println(s + " -> " + set.add(s));
        }
        System.out.println("Розмір: " + set.size());
    }

    static class MutableTag {
        private String label;
        MutableTag(String label) { this.label = label; }
        void setLabel(String label) { this.label = label; }
        @Override public boolean equals(Object o) {
            return o instanceof MutableTag t && label.equals(t.label);
        }
        @Override public int hashCode() { return label.hashCode(); }
    }

    static void task14() {
        header(14);
        Set<MutableTag> set = new HashSet<>();
        MutableTag t = new MutableTag("java");
        set.add(t);
        System.out.println(set.contains(t));
        t.setLabel("kotlin");
        System.out.println("contains=" + set.contains(t) + ", remove=" + set.remove(t) + ", size=" + set.size());
        // Правильно: remove -> зміна -> add
        Set<MutableTag> safe = new HashSet<>();
        MutableTag u = new MutableTag("java");
        safe.add(u);
        safe.remove(u);
        u.setLabel("kotlin");
        safe.add(u);
        System.out.println("Безпечно: contains=" + safe.contains(u));
    }

    static class ServerNode implements Comparable<ServerNode> {
        private final String hostName;
        private final int pingMs;
        private final double cpuLoad;
        ServerNode(String hostName, int pingMs, double cpuLoad) {
            this.hostName = hostName; this.pingMs = pingMs; this.cpuLoad = cpuLoad;
        }
        String getHostName() { return hostName; }
        double getCpuLoad() { return cpuLoad; }
        @Override public int compareTo(ServerNode o) {
            int c = Integer.compare(pingMs, o.pingMs);
            return c != 0 ? c : hostName.compareTo(o.hostName);
        }
        @Override public boolean equals(Object o) {
            return o instanceof ServerNode s && compareTo(s) == 0;
        }
        @Override public int hashCode() { return Objects.hash(pingMs, hostName); }
        @Override public String toString() { return hostName + "(" + pingMs + "мс, " + cpuLoad + "%)"; }
    }

    static void task15() {
        header(15);
        List<ServerNode> nodes = List.of(new ServerNode("alpha", 20, 55), new ServerNode("beta", 10, 40),
                new ServerNode("gamma", 20, 30));
        System.out.println(new TreeSet<>(nodes));
        TreeSet<ServerNode> byCpu = new TreeSet<>(Comparator.comparingDouble(ServerNode::getCpuLoad)
                .reversed().thenComparing(ServerNode::getHostName));
        byCpu.addAll(nodes);
        System.out.println(byCpu);
    }

    static final class IntVector2D {
        private final int dx, dy;
        IntVector2D(int dx, int dy) { this.dx = dx; this.dy = dy; }
        int dotProduct(IntVector2D o) { return dx * o.dx + dy * o.dy; }
        double norm() { return Math.hypot(dx, dy); }
        @Override public boolean equals(Object o) {
            return o instanceof IntVector2D v && dx == v.dx && dy == v.dy;
        }
        @Override public int hashCode() { return Objects.hash(dx, dy); }
        @Override public String toString() { return "<" + dx + "," + dy + ">"; }
    }

    static void task16() {
        header(16);
        IntVector2D[] arr = {new IntVector2D(1, 0), new IntVector2D(0, 1), new IntVector2D(1, 1),
                new IntVector2D(-1, 1), new IntVector2D(1, 0), new IntVector2D(0, 0)};
        List<IntVector2D> v = new ArrayList<>(new LinkedHashSet<>(Arrays.asList(arr)));
        for (int i = 0; i < v.size(); i++) {
            for (int j = i + 1; j < v.size(); j++) {
                if (v.get(i).norm() > 0 && v.get(j).norm() > 0 && v.get(i).dotProduct(v.get(j)) == 0) {
                    System.out.println(v.get(i) + " ⟂ " + v.get(j));
                }
            }
        }
    }

    // ---------- Блок 3 ----------

    public static <T> void printViaIterator(Iterable<T> collection, String title) {
        System.out.println(title);
        Iterator<T> it = collection.iterator();
        int n = 1;
        while (it.hasNext()) System.out.println(n++ + ". " + it.next());
    }

    static void task17() {
        header(17);
        List<String> planets = new ArrayList<>(List.of("Меркурій", "Венера", "Земля", "Марс"));
        printViaIterator(planets, "ArrayList");
        printViaIterator(new HashSet<>(planets), "HashSet");
        printViaIterator(new LinkedHashSet<>(planets), "LinkedHashSet");
        printViaIterator(new TreeSet<>(planets), "TreeSet");
    }

    static void task18() {
        header(18);
        List<Integer> numbers = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        try {
            for (Integer n : numbers) {
                if (n % 2 != 0) numbers.remove(n);
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("ConcurrentModificationException: список змінено під час for-each");
        }
        List<Integer> fresh = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        Iterator<Integer> it = fresh.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 != 0) it.remove();
        }
        System.out.println(fresh);
    }

    static class UserSession {
        private final String token;
        private final int idleMinutes;
        UserSession(String token, int idleMinutes) { this.token = token; this.idleMinutes = idleMinutes; }
        @Override public boolean equals(Object o) {
            return o instanceof UserSession s && token.equals(s.token);
        }
        @Override public int hashCode() { return token.hashCode(); }
    }

    public static int purgeExpiredSessions(Set<UserSession> sessions, int maxIdleMinutes) {
        int removed = 0;
        Iterator<UserSession> it = sessions.iterator();
        while (it.hasNext()) {
            if (it.next().idleMinutes > maxIdleMinutes) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    static void task19() {
        header(19);
        Set<UserSession> sessions = new HashSet<>();
        int[] idle = {2, 15, 30, 45, 60, 90, 120};
        for (int i = 0; i < idle.length; i++) sessions.add(new UserSession("t" + i, idle[i]));
        System.out.println("Видалено: " + purgeExpiredSessions(sessions, 30) + ", залишилось: " + sessions.size());
    }

    static void task20() {
        header(20);
        List<String> stations = new ArrayList<>(List.of("Вокзальна", "Університет", "Театральна", "Хрещатик", "Арсенальна"));
        ListIterator<String> lit = stations.listIterator();
        while (lit.hasNext()) {
            String s = lit.next();
            System.out.println(lit.previousIndex() + ": " + s);
        }
        System.out.println("Назад:");
        while (lit.hasPrevious()) System.out.println(lit.previous());
    }

    static void task21() {
        header(21);
        List<String> commands = new ArrayList<>(List.of("START", "LOAD", "ERROR_TEMP", "PROCESS", "STOP"));
        ListIterator<String> lit = commands.listIterator();
        while (lit.hasNext()) {
            String c = lit.next();
            if (c.equals("ERROR_TEMP")) lit.set("RETRY");
            if (c.equals("LOAD")) lit.add("VALIDATE");
        }
        System.out.println(commands);
        assert commands.equals(List.of("START", "LOAD", "VALIDATE", "RETRY", "PROCESS", "STOP"));
    }

    static boolean isOutlier(Double v) {
        return v == null || Double.isNaN(v) || v < 0 || v > 100.0;
    }

    static int cleanWithIterator(List<Double> data) {
        int removed = 0;
        Iterator<Double> it = data.iterator();
        while (it.hasNext()) {
            if (isOutlier(it.next())) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    static void cleanWithRemoveIf(List<Double> data) {
        data.removeIf(v -> v == null || Double.isNaN(v) || v < 0 || v > 100.0);
    }

    static void task22() {
        header(22);
        List<Double> raw = List.of(12.5, Double.NaN, 45.0, -3.0, 99.9, 150.0, 60.0, 0.0, 33.3, -1.0, 100.0, 101.0);
        List<Double> a = new ArrayList<>(raw), b = new ArrayList<>(raw);
        System.out.println("Видалено: " + cleanWithIterator(a));
        cleanWithRemoveIf(b);
        System.out.println("Однаковий результат: " + a.equals(b) + " " + a);
        System.out.println("Середнє: " + a.stream().mapToDouble(Double::doubleValue).average().orElse(0));
    }

    public static int removeDuplicatesInPlace(List<String> list) {
        Set<String> seen = new HashSet<>();
        Iterator<String> it = list.iterator();
        int removed = 0;
        while (it.hasNext()) {
            if (!seen.add(it.next())) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    static void task23() {
        header(23);
        List<String> tags = new ArrayList<>(List.of("oop", "java", "set", "java", "iterator", "oop", "list", "set"));
        System.out.println("Видалено: " + removeDuplicatesInPlace(tags) + " " + tags);
    }

    static Integer nextOrNull(Iterator<Integer> it) { return it.hasNext() ? it.next() : null; }

    static List<Integer> mergeSorted(List<Integer> a, List<Integer> b) {
        Iterator<Integer> ia = a.iterator(), ib = b.iterator();
        Integer x = nextOrNull(ia), y = nextOrNull(ib);
        List<Integer> out = new ArrayList<>();
        while (x != null || y != null) {
            int v;
            if (y == null || (x != null && x <= y)) {
                v = x;
                x = nextOrNull(ia);
            } else {
                v = y;
                y = nextOrNull(ib);
            }
            if (out.isEmpty() || out.get(out.size() - 1) != v) out.add(v);
        }
        return out;
    }

    static void task24() {
        header(24);
        List<Integer> r = mergeSorted(List.of(1, 4, 7, 12, 20), List.of(2, 4, 9, 12, 15, 25));
        System.out.println(r);
        assert r.equals(List.of(1, 2, 4, 7, 9, 12, 15, 20, 25));
    }

    // ---------- Блок 4 ----------

    static final class ArithmeticProgression implements Iterable<Double> {
        private final double first, step;
        private final int count;
        ArithmeticProgression(double first, double step, int count) {
            if (count < 0) throw new IllegalArgumentException("count < 0");
            this.first = first; this.step = step; this.count = count;
        }
        @Override public Iterator<Double> iterator() {
            return new Iterator<>() {
                private int k;
                @Override public boolean hasNext() { return k < count; }
                @Override public Double next() {
                    if (!hasNext()) throw new NoSuchElementException();
                    return first + k++ * step;
                }
            };
        }
    }

    static void task25() {
        header(25);
        double sum = 0;
        for (double v : new ArithmeticProgression(2, 3, 10)) sum += v;
        double formula = 10 * (2 * 2 + 9 * 3) / 2.0;
        System.out.println(sum + " = " + formula);
        assert sum == formula;
    }

    static final class Song {
        private final String title, artist;
        private final int durationSec;
        Song(String title, String artist, int durationSec) {
            this.title = title; this.artist = artist; this.durationSec = durationSec;
        }
        @Override public boolean equals(Object o) {
            return o instanceof Song s && title.equals(s.title) && artist.equals(s.artist);
        }
        @Override public int hashCode() { return Objects.hash(title, artist); }
    }

    static class Playlist implements Iterable<Song> {
        private final Set<Song> tracks = new LinkedHashSet<>();
        boolean add(Song s) { return tracks.add(s); }
        Set<Song> getTracksCopy() { return new LinkedHashSet<>(tracks); }
        @Override public Iterator<Song> iterator() { return Collections.unmodifiableSet(tracks).iterator(); }
    }

    static void task26() {
        header(26);
        Playlist p = new Playlist();
        p.add(new Song("Song A", "X", 200));
        p.add(new Song("Song B", "Y", 180));
        System.out.println("Дублікат: " + p.add(new Song("Song A", "X", 999)));
        p.getTracksCopy().clear();
        int total = 0;
        for (Song s : p) total += s.durationSec;
        System.out.println("Тривалість: " + total + " с");
    }

    abstract static class AbstractShape {
        protected final String name;
        AbstractShape(String name) { this.name = name; }
        abstract double area();
    }

    interface Scalable { void scale(double factor); }

    static class Circle extends AbstractShape implements Scalable {
        private double r;
        Circle(double r) { super("Коло"); this.r = r; }
        @Override double area() { return Math.PI * r * r; }
        @Override public void scale(double f) { r *= f; }
    }

    static class Rectangle extends AbstractShape implements Scalable {
        private double w, h;
        Rectangle(double w, double h) { super("Прямокутник"); this.w = w; this.h = h; }
        @Override double area() { return w * h; }
        @Override public void scale(double f) { w *= f; h *= f; }
    }

    static final class FixedStampSquare extends AbstractShape {
        private final double side;
        FixedStampSquare(double side) { super("Штамп"); this.side = side; }
        @Override double area() { return side * side; }
    }

    static void task27() {
        header(27);
        List<AbstractShape> shapes = new ArrayList<>(List.of(new Circle(1), new Circle(3), new Rectangle(2, 3),
                new Rectangle(5, 4), new FixedStampSquare(3), new FixedStampSquare(5)));
        Iterator<AbstractShape> it = shapes.iterator();
        while (it.hasNext()) {
            if (it.next().area() < 15.0) it.remove();
        }
        for (AbstractShape s : shapes) {
            if (s instanceof Scalable sc) sc.scale(1.5);
            System.out.printf("%s: %.2f%n", s.name, s.area());
        }
    }

    abstract static class FinancialAsset {
        private final String ticker;
        protected double investedAmount;
        FinancialAsset(String ticker, double investedAmount) {
            this.ticker = ticker; this.investedAmount = investedAmount;
        }
        abstract double annualYieldPercent();
        final double calculateAnnualProfit() { return investedAmount * annualYieldPercent() / 100; }
        @Override public final boolean equals(Object o) {
            return o instanceof FinancialAsset a && ticker.equals(a.ticker);
        }
        @Override public final int hashCode() { return ticker.hashCode(); }
    }

    static class GovernmentBond extends FinancialAsset {
        private final double rate;
        GovernmentBond(String t, double amount, double rate) { super(t, amount); this.rate = rate; }
        @Override double annualYieldPercent() { return rate; }
    }

    static class TechStock extends FinancialAsset {
        private final double growth;
        TechStock(String t, double amount, double growth) { super(t, amount); this.growth = growth; }
        @Override double annualYieldPercent() { return growth; }
    }

    static void task28() {
        header(28);
        Set<FinancialAsset> assets = new HashSet<>();
        assets.add(new GovernmentBond("UA-BOND", 10000, 16));
        assets.add(new GovernmentBond("US-BOND", 5000, 4));
        assets.add(new TechStock("NVDA", 8000, 25));
        System.out.println("Дублікат NVDA: " + assets.add(new TechStock("NVDA", 1, 1)));
        Iterator<FinancialAsset> it = assets.iterator();
        while (it.hasNext()) {
            if (it.next().annualYieldPercent() < 5) it.remove();
        }
        double profit = 0;
        for (FinancialAsset a : assets) profit += a.calculateAnnualProfit();
        System.out.println("Річний прибуток: " + profit);
    }

    static class PrimeNumberGenerator implements Iterable<Integer> {
        private final int maxLimit;
        PrimeNumberGenerator(int maxLimit) { this.maxLimit = maxLimit; }
        private static boolean isPrime(int n) {
            if (n < 2) return false;
            for (int d = 2; d <= Math.sqrt(n); d++) {
                if (n % d == 0) return false;
            }
            return true;
        }
        @Override public Iterator<Integer> iterator() {
            return new Iterator<>() {
                private int candidate = 2;
                @Override public boolean hasNext() {
                    while (candidate <= maxLimit && !isPrime(candidate)) candidate++;
                    return candidate <= maxLimit;
                }
                @Override public Integer next() {
                    if (!hasNext()) throw new NoSuchElementException();
                    return candidate++;
                }
            };
        }
    }

    static void task29() {
        header(29);
        Set<Integer> primes = new LinkedHashSet<>();
        for (int p : new PrimeNumberGenerator(100)) primes.add(p);
        System.out.println(primes);
        for (int p : primes) {
            if (primes.contains(84 - p)) {
                System.out.println("84 = " + p + " + " + (84 - p));
                break;
            }
        }
    }

    interface ElementFilter<T> { boolean accept(T element); }

    static class FilteredIterator<T> implements Iterator<T> {
        private final Iterator<T> source;
        private final ElementFilter<T> filter;
        private T nextItem;
        private boolean found;
        FilteredIterator(Iterator<T> source, ElementFilter<T> filter) {
            this.source = source; this.filter = filter;
            advance();
        }
        private void advance() {
            found = false;
            while (source.hasNext()) {
                T e = source.next();
                if (filter.accept(e)) {
                    nextItem = e;
                    found = true;
                    return;
                }
            }
        }
        @Override public boolean hasNext() { return found; }
        @Override public T next() {
            if (!found) throw new NoSuchElementException();
            T result = nextItem;
            advance();
            return result;
        }
    }

    static void task30() {
        header(30);
        List<StudentRecord> students = List.of(new StudentRecord("S1", "Анна", 95),
                new StudentRecord("S2", "Олег", 70), new StudentRecord("S3", "Ірина", 90));
        Iterator<StudentRecord> a = new FilteredIterator<>(students.iterator(), s -> s.getGpa() >= 90);
        while (a.hasNext()) System.out.println(a.next());
        Set<Integer> nums = new LinkedHashSet<>(List.of(3, 7, 10, 14, 20, 21));
        Iterator<Integer> b = new FilteredIterator<>(nums.iterator(), n -> n % 7 == 0);
        while (b.hasNext()) System.out.println(b.next());
    }

    static final class Book {
        private final String isbn, title;
        private final int year;
        Book(String isbn, String title, int year) { this.isbn = isbn; this.title = title; this.year = year; }
        int getYear() { return year; }
        String getTitle() { return title; }
        @Override public boolean equals(Object o) { return o instanceof Book b && isbn.equals(b.isbn); }
        @Override public int hashCode() { return isbn.hashCode(); }
        @Override public String toString() { return title + " (" + year + ")"; }
    }

    static void task31() {
        header(31);
        Set<Book> unique = new HashSet<>(List.of(new Book("1", "Clean Code", 2008), new Book("2", "Effective Java", 2018)));
        unique.add(new Book("2", "Дублікат", 2000));
        unique.add(new Book("3", "Java Concurrency", 2021));
        unique.add(new Book("4", "Modern Java", 2018));
        TreeSet<Book> sorted = new TreeSet<>(Comparator.comparingInt(Book::getYear).reversed()
                .thenComparing(Book::getTitle));
        sorted.addAll(unique);
        Iterator<Book> it = sorted.iterator();
        while (it.hasNext()) {
            if (it.next().getYear() < 2015) it.remove();
        }
        System.out.println(sorted);
    }

    abstract static class AbstractSensor {
        private final String sensorId;
        private boolean active;
        AbstractSensor(String sensorId, boolean active) { this.sensorId = sensorId; this.active = active; }
        boolean isActive() { return active; }
        String getSensorId() { return sensorId; }
        @Override public boolean equals(Object o) {
            return o instanceof AbstractSensor s && sensorId.equals(s.sensorId);
        }
        @Override public int hashCode() { return sensorId.hashCode(); }
    }

    interface Calibratable { void calibrate(); }

    static class TempSensor extends AbstractSensor implements Calibratable {
        TempSensor(String id, boolean active) { super(id, active); }
        @Override public void calibrate() { System.out.println("Калібрування " + getSensorId()); }
    }

    static class MotionSensor extends AbstractSensor {
        MotionSensor(String id, boolean active) { super(id, active); }
    }

    static class SmokeSensor extends AbstractSensor implements Calibratable {
        SmokeSensor(String id, boolean active) { super(id, active); }
        @Override public void calibrate() { System.out.println("Калібрування " + getSensorId()); }
    }

    static class SmartHomeHub implements Iterable<AbstractSensor> {
        private final Set<AbstractSensor> sensors = new LinkedHashSet<>();
        void add(AbstractSensor s) { sensors.add(s); }
        void removeOfflineSensors() {
            Iterator<AbstractSensor> it = sensors.iterator();
            while (it.hasNext()) {
                if (!it.next().isActive()) it.remove();
            }
        }
        void calibrateAllSupported() {
            for (AbstractSensor s : this) {
                if (s instanceof Calibratable c) c.calibrate();
            }
        }
        @Override public Iterator<AbstractSensor> iterator() { return sensors.iterator(); }
    }

    static void task32() {
        header(32);
        SmartHomeHub hub = new SmartHomeHub();
        hub.add(new TempSensor("T1", true));
        hub.add(new MotionSensor("M1", true));
        hub.add(new SmokeSensor("S1", false));
        hub.add(new SmokeSensor("S2", true));
        hub.removeOfflineSensors();
        hub.calibrateAllSupported();
    }

    // ---------- Блок 5 ----------

    static Set<String> mutualFriends(Set<String> u1, Set<String> u2) {
        return SetMathUtils.intersection(u1, u2);
    }

    static Set<String> suggestedFriends(String user, Set<String> myFriends, Set<String> friendOfFriendSet) {
        Set<String> r = SetMathUtils.difference(friendOfFriendSet, myFriends);
        r.remove(user);
        return r;
    }

    static int uniqueNetworkSize(List<Set<String>> allGroups) {
        Set<String> all = new HashSet<>();
        for (Set<String> g : allGroups) all.addAll(g);
        return all.size();
    }

    static void task33() {
        header(33);
        Set<String> alex = Set.of("Maria", "Bohdan");
        Set<String> maria = Set.of("Alex", "Bohdan", "Olena");
        Set<String> bohdan = Set.of("Alex", "Maria");
        Set<String> olena = Set.of("Maria");
        System.out.println("Спільні Alex/Maria: " + mutualFriends(alex, maria));
        System.out.println("Можливо, ви знаєте: " + suggestedFriends("Alex", alex, SetMathUtils.union(maria, bohdan)));
        System.out.println("Мережа: " + uniqueNetworkSize(List.of(alex, maria, bohdan, olena)));
    }

    static void task34() {
        header(34);
        int[][] m = {{1, 5, 0, 8, 3}, {2, 5, 7, 0, 1}, {9, 4, 4, 6, 2}, {3, 0, 8, 10, 11}};
        TreeSet<Integer> all = new TreeSet<>();
        Set<Integer> first = new HashSet<>(), last = new HashSet<>();
        List<String> zeros = new ArrayList<>();
        for (int r = 0; r < m.length; r++) {
            for (int c = 0; c < m[r].length; c++) {
                all.add(m[r][c]);
                if (r == 0) first.add(m[r][c]);
                if (r == m.length - 1) last.add(m[r][c]);
                if (m[r][c] == 0) zeros.add(r + "," + c);
            }
        }
        ListIterator<String> lit = zeros.listIterator();
        while (lit.hasNext()) {
            String[] p = lit.next().split(",");
            lit.set("[row=" + p[0] + ", col=" + p[1] + "]");
        }
        System.out.println(all);
        System.out.println("Перший ∩ останній: " + SetMathUtils.intersection(first, last));
        System.out.println(zeros);
    }

    static final class EmailMessage {
        private final String id, senderDomain, subject;
        private final double spamScore;
        EmailMessage(String id, String senderDomain, String subject, double spamScore) {
            this.id = id; this.senderDomain = senderDomain; this.subject = subject; this.spamScore = spamScore;
        }
    }

    static void task35() {
        header(35);
        Set<String> blacklist = Set.of("spam.com", "scam.net");
        List<EmailMessage> inbox = new ArrayList<>(List.of(new EmailMessage("1", "uni.edu", "Розклад", 0.1),
                new EmailMessage("2", "spam.com", "Приз", 0.5), new EmailMessage("3", "mail.com", "Акція", 0.9),
                new EmailMessage("1", "uni.edu", "Розклад", 0.1), new EmailMessage("4", "work.ua", "Вакансія", 0.2),
                new EmailMessage("5", "scam.net", "Банк", 0.95)));
        Set<String> seen = new HashSet<>();
        int domain = 0, spam = 0, dup = 0;
        Iterator<EmailMessage> it = inbox.iterator();
        while (it.hasNext()) {
            EmailMessage e = it.next();
            if (blacklist.contains(e.senderDomain)) { it.remove(); domain++; }
            else if (e.spamScore >= 0.8) { it.remove(); spam++; }
            else if (!seen.add(e.id)) { it.remove(); dup++; }
        }
        System.out.println("Доставлено: " + inbox.size() + ", домен: " + domain + ", спам: " + spam + ", дублікати: " + dup);
        for (EmailMessage e : inbox) System.out.println("  " + e.subject);
    }

    static final class Interval implements Comparable<Interval> {
        private final double start, end;
        Interval(double start, double end) {
            if (start > end) throw new IllegalArgumentException("start > end");
            this.start = start; this.end = end;
        }
        @Override public int compareTo(Interval o) {
            int c = Double.compare(start, o.start);
            return c != 0 ? c : Double.compare(end, o.end);
        }
        @Override public boolean equals(Object o) { return o instanceof Interval i && compareTo(i) == 0; }
        @Override public int hashCode() { return Objects.hash(start, end); }
        @Override public String toString() { return "[" + start + "; " + end + "]"; }
    }

    static List<Interval> merge(TreeSet<Interval> set) {
        List<Interval> out = new ArrayList<>();
        Iterator<Interval> it = set.iterator();
        if (!it.hasNext()) return out;
        Interval cur = it.next();
        while (it.hasNext()) {
            Interval n = it.next();
            if (n.start <= cur.end) {
                cur = new Interval(cur.start, Math.max(cur.end, n.end));
            } else {
                out.add(cur);
                cur = n;
            }
        }
        out.add(cur);
        return out;
    }

    static void task36() {
        header(36);
        TreeSet<Interval> set = new TreeSet<>(List.of(new Interval(1, 4)));
        for (double[] p : new double[][]{{2, 6}, {8, 10}, {9, 12}, {1, 4}, {3, 5}, {11, 12}}) {
            set.add(new Interval(p[0], p[1]));
        }
        List<Interval> merged = merge(set);
        double length = 0;
        for (Interval i : merged) length += i.end - i.start;
        System.out.println(merged + ", довжина " + length);
        assert length == 9;
    }

    abstract static class AbstractFlight {
        private final String flightCode;
        private final int delayMinutes;
        AbstractFlight(String flightCode, int delayMinutes) {
            this.flightCode = flightCode; this.delayMinutes = delayMinutes;
        }
        @Override public boolean equals(Object o) {
            return o instanceof AbstractFlight f && flightCode.equals(f.flightCode);
        }
        @Override public int hashCode() { return flightCode.hashCode(); }
    }

    interface InternationalFlight { String getDestinationCountry(); }

    static class DomesticFlight extends AbstractFlight {
        DomesticFlight(String code, int delay) { super(code, delay); }
    }

    static class InternationalCharterFlight extends AbstractFlight implements InternationalFlight {
        private final String country;
        InternationalCharterFlight(String code, int delay, String country) { super(code, delay); this.country = country; }
        @Override public String getDestinationCountry() { return country; }
    }

    static void task37() {
        header(37);
        Set<AbstractFlight> schedule = new LinkedHashSet<>(List.of(new DomesticFlight("D1", 20),
                new InternationalCharterFlight("I1", 200, "Італія"), new InternationalCharterFlight("I2", 30, "Польща"),
                new InternationalCharterFlight("I3", 0, "Єгипет")));
        Iterator<AbstractFlight> it = schedule.iterator();
        while (it.hasNext()) {
            if (it.next().delayMinutes > 180) it.remove();
        }
        Set<String> countries = new TreeSet<>();
        for (AbstractFlight f : schedule) {
            if (f instanceof InternationalFlight i) countries.add(i.getDestinationCountry());
        }
        System.out.println(countries);
    }

    static final class TradeOrder {
        private final String orderId, pair;
        private final double price, volume;
        TradeOrder(String orderId, String pair, double price, double volume) {
            this.orderId = orderId; this.pair = pair; this.price = price; this.volume = volume;
        }
        @Override public boolean equals(Object o) { return o instanceof TradeOrder t && orderId.equals(t.orderId); }
        @Override public int hashCode() { return orderId.hashCode(); }
    }

    static void task38() {
        header(38);
        Set<String> binance = Set.of("BTC/USDT", "ETH/USDT", "SOL/USDT");
        Set<String> kraken = Set.of("BTC/USDT", "ETH/USDT", "ADA/USDT");
        Set<String> common = SetMathUtils.intersection(binance, kraken);
        System.out.println("Арбітраж: " + common);
        System.out.println("Тільки Binance: " + SetMathUtils.difference(binance, kraken));
        System.out.println("Тільки Kraken: " + SetMathUtils.difference(kraken, binance));
        System.out.println("A △ B: " + SetMathUtils.symmetricDifference(binance, kraken));
        List<TradeOrder> orders = new ArrayList<>(List.of(new TradeOrder("1", "BTC/USDT", 60000, 0.5),
                new TradeOrder("2", "SOL/USDT", 150, 10), new TradeOrder("3", "ETH/USDT", 3000, 0),
                new TradeOrder("4", "ETH/USDT", 3000, 2)));
        Iterator<TradeOrder> it = orders.iterator();
        while (it.hasNext()) {
            TradeOrder o = it.next();
            if (!common.contains(o.pair) || o.volume <= 0) it.remove();
        }
        double liquidity = 0;
        for (TradeOrder o : orders) liquidity += o.price * o.volume;
        System.out.println("Ліквідність: " + liquidity);
    }

    abstract static class RpgHero {
        private final String name;
        protected int hp;
        private final Set<String> activeBuffs = new HashSet<>();
        RpgHero(String name, int hp) { this.name = name; this.hp = hp; }
        boolean addBuff(String b) { return activeBuffs.add(b); }
    }

    interface Poisonable { boolean isPoisoned(); void tickPoison(); }

    interface Regenerating { void healTurn(); }

    static class Warrior extends RpgHero implements Regenerating {
        Warrior() { super("Warrior", 100); }
        @Override public void healTurn() { hp += 5; }
    }

    static class Mage extends RpgHero implements Poisonable {
        Mage() { super("Mage", 50); }
        @Override public boolean isPoisoned() { return true; }
        @Override public void tickPoison() { hp -= 30; }
    }

    static class Ranger extends RpgHero {
        Ranger() { super("Ranger", 70); }
    }

    static void task39() {
        header(39);
        List<RpgHero> party = new ArrayList<>(List.of(new Warrior(), new Mage(), new Ranger()));
        for (int turn = 1; turn <= 3; turn++) {
            System.out.println("Хід " + turn);
            Iterator<RpgHero> it = party.iterator();
            while (it.hasNext()) {
                RpgHero h = it.next();
                System.out.println("  " + h.name + " HASTE накладено: " + h.addBuff("HASTE"));
                if (h instanceof Poisonable p && p.isPoisoned()) p.tickPoison();
                if (h.hp > 0 && h instanceof Regenerating r) r.healTurn();
                if (h.hp <= 0) {
                    System.out.println("  " + h.name + " вибуває");
                    it.remove();
                }
            }
        }
        for (RpgHero h : party) System.out.println(h.name + " hp=" + h.hp);
    }

    static void runFinalSummary() {
        header(40);
        List<ValidPoint2D> raw = List.of(new ValidPoint2D(1, 1), new ValidPoint2D(2, 2), new ValidPoint2D(1, 1));
        Set<ValidPoint2D> a = new HashSet<>(raw);
        Set<ValidPoint2D> b = Set.of(new ValidPoint2D(2, 2), new ValidPoint2D(5, 5));
        System.out.println("∪ " + SetMathUtils.union(a, b));
        System.out.println("∩ " + SetMathUtils.intersection(a, b));
        Iterator<ValidPoint2D> it = a.iterator();
        while (it.hasNext()) {
            if (it.next().x < 2) it.remove();
        }
        System.out.println("Після очищення: " + a);
        for (double v : new ArithmeticProgression(1, 1, 3)) System.out.println(v);
        for (AbstractShape s : List.of(new Circle(1), new FixedStampSquare(2))) {
            if (s instanceof Scalable sc) sc.scale(2);
            System.out.printf("%s: %.2f%n", s.name, s.area());
        }
    }
}
