package ss11;

abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    public void displayInfo() {
        System.out.println("Tên hình: " + name);
    }
}

interface Drawable {
    void draw();
}

class Rectangle extends Shape implements Drawable {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        super("Hình chữ nhật");
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void draw() {
        System.out.println("Đã vẽ hình chữ nhật");
    }
}

class Circle extends Shape implements Drawable {
    private double radius;

    public Circle(double radius) {
        super("Hình tròn");
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void draw() {
        System.out.println("Đã vẽ hình tròn");
    }
}

public class Kha1 {
    public static void main(String[] args) {

        Shape[] shapes = new Shape[2];

        shapes[0] = new Rectangle(5, 3);
        shapes[1] = new Circle(4);

        for (Shape shape : shapes) {

            shape.displayInfo();

            System.out.println("Diện tích: " + shape.getArea());

            System.out.println("Chu vi: " + shape.getPerimeter());

            Drawable drawable = (Drawable) shape;
            drawable.draw();

            System.out.println("-------------------");
        }
    }
}