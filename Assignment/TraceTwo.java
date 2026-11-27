package Assignment;
class Shape {
    String name() { return "Shape"; }
    double area() { return 0; }
}

class Circle extends Shape {
    double r;
    Circle(double r) { this.r = r; }
    String name() { return "Circle"; }
    double area() { return 3 * r * r; } // 3 keeps the maths simple
}

class Square extends Shape {
    double side;
    Square(double side) { this.side = side; }
    String name() { return "Square"; }
    double area() { return side * side; }
    String corners() { return "I have 4 corners"; }
}

public class TraceTwo {
    static void show(Shape s) { System.out.println("Shape version: " + s.name()); }
    static void show(Square s) { System.out.println("Square version: " + s.name()); }
    static void show(int x) { System.out.println("int version: " + x); }
    static void show(double x) { System.out.println("double version: " + x); }

    public static void main(String[] args) {
        Shape[] shapes = { new Circle(2), new Square(3), new Shape() };
        String report = "";

        for (Shape s : shapes) {
            report += s.name().charAt(0);
            System.out.println(s.name() + " -> " + s.area());
            if (s instanceof Square) {
                Square sq = (Square) s;
                System.out.println(sq.corners());
            }
        }
        System.out.println(report.toLowerCase() + report.length());

        show(shapes[1]);
        show((Square) shapes[1]);
        show('A');
        show(7L);

        String a = "OOP", b = "oop";
        System.out.println(a.equals(b) + " " + a.equalsIgnoreCase(b));
        System.out.println((a + b).indexOf("Po") + " " + (a + b).replace('o', '0'));
    }
}
