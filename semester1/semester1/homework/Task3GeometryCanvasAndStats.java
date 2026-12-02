package semester1.semester1.practice12.homework;

import java.util.*;

abstract class Shape {
    private final String id;
    private final String color;

    Shape(String id, String color) { this.id = id; this.color = color; }
    public String getId() { return id; }
    public String getColor() { return color; }
    public abstract double getArea();
    public abstract double getPerimeter();

    static double positive(double v) {
        if (v <= 0) throw new IllegalArgumentException("Розмір має бути > 0");
        return v;
    }

    @Override public boolean equals(Object o) { return o instanceof Shape s && id.equals(s.id); }
    @Override public int hashCode() { return id.hashCode(); }
}

class Circle extends Shape {
    private final double radius;
    Circle(String id, String color, double radius) { super(id, color); this.radius = positive(radius); }
    @Override public double getArea() { return Math.PI * radius * radius; }
    @Override public double getPerimeter() { return 2 * Math.PI * radius; }
    @Override public String toString() { return "Circle[" + getId() + ", " + getColor() + ", r=" + radius + "]"; }
}

class Rectangle extends Shape {
    private final double width, height;
    Rectangle(String id, String color, double width, double height) {
        super(id, color);
        this.width = positive(width);
        this.height = positive(height);
    }
    @Override public double getArea() { return width * height; }
    @Override public double getPerimeter() { return 2 * (width + height); }
    @Override public String toString() { return "Rectangle[" + getId() + ", " + getColor() + ", " + width + "x" + height + "]"; }
}

class RightTriangle extends Shape {
    private final double legA, legB;
    RightTriangle(String id, String color, double legA, double legB) {
        super(id, color);
        this.legA = positive(legA);
        this.legB = positive(legB);
    }
    @Override public double getArea() { return legA * legB / 2; }
    @Override public double getPerimeter() { return legA + legB + Math.hypot(legA, legB); }
    @Override public String toString() { return "RightTriangle[" + getId() + ", " + getColor() + ", " + legA + "x" + legB + "]"; }
}

class GeometryCanvas {
    private final String title;
    private final ArrayList<Shape> shapes = new ArrayList<>();
    private final HashSet<String> usedIds = new HashSet<>();

    GeometryCanvas(String title) { this.title = title; }
    public String getTitle() { return title; }

    public boolean addShape(Shape s) {
        if (s == null || !usedIds.add(s.getId())) return false;
        shapes.add(s);
        return true;
    }

    public int removeSmallShapes(double minArea) {
        int removed = 0;
        Iterator<Shape> it = shapes.iterator();
        while (it.hasNext()) {
            Shape s = it.next();
            if (s.getArea() < minArea) {
                System.out.printf(Locale.US, "  🗑️ Видалено: %s (площа %.2f)%n", s.getId(), s.getArea());
                usedIds.remove(s.getId());
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalArea() {
        double t = 0;
        for (Shape s : shapes) t += s.getArea();
        return t;
    }

    public double getTotalPerimeter() {
        double t = 0;
        for (Shape s : shapes) t += s.getPerimeter();
        return t;
    }

    public HashSet<String> getUniqueColors() {
        HashSet<String> colors = new LinkedHashSet<>();
        for (Shape s : shapes) colors.add(s.getColor());
        return colors;
    }

    public ArrayList<Shape> getShapesCopy() { return new ArrayList<>(shapes); }
}

public class Task3GeometryCanvasAndStats {
    static void stats(String label, GeometryCanvas c) {
        System.out.println("\n[" + label + "]");
        System.out.printf(Locale.US, "  Фігур на полотні: %d | Сумарна площа: %.2f | Сумарний периметр: %.2f%n",
                c.getShapesCopy().size(), c.getTotalArea(), c.getTotalPerimeter());
        System.out.println("  Унікальні кольори [" + c.getUniqueColors().size() + "]: " + c.getUniqueColors());
    }

    public static void main(String[] args) {
        System.out.println("================ 📐 ГЕОМЕТРИЧНЕ ПОЛОТНО: ООП + КОЛЕКЦІЇ 📐 ================");
        GeometryCanvas canvas = new GeometryCanvas("Головне полотно");
        System.out.println("Додавання фігур на '" + canvas.getTitle() + "':");
        for (Shape s : new Shape[]{new Circle("C-1", "Red", 3.0), new Circle("C-1", "Blue", 5.0),
                new Rectangle("R-1", "Blue", 4.0, 5.0), new Rectangle("R-2", "Green", 2.0, 3.0),
                new RightTriangle("T-1", "Red", 3.0, 4.0), new RightTriangle("T-2", "Yellow", 6.0, 8.0)}) {
            System.out.println(canvas.addShape(s) ? "  ✅ Додано: " + s : "  ⚠️ Відхилено (дублікат ID): " + s.getId());
        }
        stats("ДО ОЧИЩЕННЯ", canvas);
        System.out.println("\n>>> Видалення фігур із площею < 10.0 через Iterator.remove()...");
        canvas.removeSmallShapes(10.0);
        stats("ПІСЛЯ ОЧИЩЕННЯ", canvas);

        HashSet<String> c1 = canvas.getUniqueColors();
        HashSet<String> c2 = new LinkedHashSet<>(List.of("Blue", "Yellow", "Purple"));
        HashSet<String> common = new LinkedHashSet<>(c1);
        common.retainAll(c2);
        HashSet<String> only1 = new LinkedHashSet<>(c1);
        only1.removeAll(c2);
        HashSet<String> all = new LinkedHashSet<>(c1);
        all.addAll(c2);
        System.out.println("\n--- Порівняння палітр (HashSet) ---");
        System.out.println("  Палітра полотна 2 [" + c2.size() + "]:       " + c2);
        System.out.println("  Спільні кольори (C1 ∩ C2):   " + common);
        System.out.println("  Тільки на полотні 1 (C1 \\ C2): " + only1);
        System.out.println("  Усі кольори разом (C1 U C2): " + all);
        System.out.println("============================================================================");
    }
}
