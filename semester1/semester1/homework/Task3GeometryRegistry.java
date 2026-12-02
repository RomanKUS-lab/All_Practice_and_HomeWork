package semester1.semester1.practice13.homework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringJoiner;

abstract class Shape {
    private final String id;
    private final String color;

    Shape(String id, String color) {
        this.id = id;
        this.color = color;
    }

    public String getId() { return id; }
    public String getColor() { return color; }
    public abstract String getType();
    public abstract double getArea();

    @Override
    public String toString() {
        return String.format(Locale.US, "%s [%s, площа = %.2f]", getType(), color, getArea());
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(String id, String color, double radius) {
        super(id, color);
        if (radius <= 0) {
            throw new IllegalArgumentException("Радіус має бути > 0");
        }
        this.radius = radius;
    }

    @Override
    public String getType() { return "Коло"; }

    @Override
    public double getArea() { return Math.PI * radius * radius; }
}

class Rectangle extends Shape {
    private final double width;
    private final double height;

    Rectangle(String id, String color, double width, double height) {
        super(id, color);
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Сторони мають бути > 0");
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public String getType() { return "Прямокутник"; }

    @Override
    public double getArea() { return width * height; }
}

class ShapeRegistry {
    private final HashMap<String, Shape> shapesById = new HashMap<>();

    public boolean addShape(Shape s) {
        if (s == null || shapesById.containsKey(s.getId())) {
            return false;
        }
        shapesById.put(s.getId(), s);
        return true;
    }

    public Shape findById(String id) {
        return shapesById.get(id);
    }

    public int removeSmallShapes(double minArea) {
        int removed = 0;
        Iterator<Map.Entry<String, Shape>> it = shapesById.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Shape> entry = it.next();
            if (entry.getValue().getArea() < minArea) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalArea() {
        double total = 0;
        for (Shape s : shapesById.values()) {
            total += s.getArea();
        }
        return total;
    }

    public HashMap<String, Double> getAreaByType() {
        HashMap<String, Double> result = new HashMap<>();
        for (Shape s : shapesById.values()) {
            result.put(s.getType(), result.getOrDefault(s.getType(), 0.0) + s.getArea());
        }
        return result;
    }

    public HashMap<String, Integer> countByColor() {
        HashMap<String, Integer> result = new HashMap<>();
        for (Shape s : shapesById.values()) {
            result.put(s.getColor(), result.getOrDefault(s.getColor(), 0) + 1);
        }
        return result;
    }

    public HashMap<String, Shape> getShapesCopy() {
        return new HashMap<>(shapesById);
    }
}

public class Task3GeometryRegistry {
    public static void main(String[] args) {
        System.out.println("================ 📐 РЕЄСТР ГЕОМЕТРИЧНИХ ФІГУР ================");
        ShapeRegistry registry = new ShapeRegistry();
        registry.addShape(new Circle("C-1", "Синій", 3.0));
        registry.addShape(new Circle("C-2", "Червоний", 1.5));
        registry.addShape(new Rectangle("R-1", "Синій", 5.0, 4.0));
        registry.addShape(new Rectangle("R-2", "Зелений", 2.0, 3.0));
        registry.addShape(new Rectangle("R-3", "Червоний", 6.0, 3.0));
        if (!registry.addShape(new Circle("C-1", "Жовтий", 10.0))) {
            System.out.println("  ⚠️ Відхилено дублікат ID: C-1 вже існує в реєстрі!");
        }

        System.out.printf(Locale.US, "  До очищення: %d фігур | Загальна площа: %.2f%n",
                registry.getShapesCopy().size(), registry.getTotalArea());
        System.out.println("  Пошук за ID \"R-1\": " + registry.findById("R-1"));

        System.out.println("\n--- Очищення малих фігур (площа < 10.0) через Iterator ---");
        HashMap<String, Shape> before = registry.getShapesCopy();
        int removed = registry.removeSmallShapes(10.0);
        before.keySet().removeAll(registry.getShapesCopy().keySet());
        System.out.println("  🗑️ Видалено фігур: " + removed + " (" + String.join(", ", before.keySet()) + ")");
        System.out.printf(Locale.US, "  Залишилось фігур: %d | Загальна площа: %.2f%n",
                registry.getShapesCopy().size(), registry.getTotalArea());

        System.out.println("\n--- Зведена аналітика (HashMap) ---");
        StringJoiner areas = new StringJoiner(", ", "{", "}");
        for (Map.Entry<String, Double> e : registry.getAreaByType().entrySet()) {
            areas.add(String.format(Locale.US, "%s=%.2f", e.getKey(), e.getValue()));
        }
        System.out.println("  Площа за типом:   " + areas);
        System.out.println("  Кількість кольорів: " + registry.countByColor());
        System.out.println("==============================================================");
    }
}
