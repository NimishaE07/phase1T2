abstract class Shape {
    abstract void calculateArea();
}

class Circle extends Shape {
    double radius = 5;

    void calculateArea() {
        System.out.println("Area: " + (3.14 * radius * radius));
    }
}

class Rectangle extends Shape {
    int length = 10, breadth = 5;

    void calculateArea() {
        System.out.println("Area: " + (length * breadth));
    }
}

class Triangle extends Shape {
    int base = 8, height = 6;

    void calculateArea() {
        System.out.println("Area: " + (0.5 * base * height));
    }

    public static void main(String[] args) {
        Shape s;

        s = new Circle();
        s.calculateArea();

        s = new Rectangle();
        s.calculateArea();

        s = new Triangle();
        s.calculateArea();
    }
}