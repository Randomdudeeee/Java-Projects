import java.util.Scanner;

public abstract class myShape{
    public abstract void calculateArea();
}

class Triangle extends myShape{
    public int base = 25;
    public int height = 10;
    @Override
    public void calculateArea() {
        double result = base * height * 0.5;
        System.out.println(result);
    }
}

class Circle extends myShape{
    public double radius;
    public Circle(double radius) {
        this.radius=radius;
    }
    @Override
    public void calculateArea() {
        double result = radius * radius * Math.PI;
        System.out.println(result);
    }
}

class Parallelogram extends myShape{
    public int width = 50;
    public int length = 30;
    @Override
    public void calculateArea() {
        int result = width * length;
        System.out.println(result);
    }
}

class Shape {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        myShape ref;
        ref = new Triangle();
        System.out.println("Trangle area:");
        ref.calculateArea();
        System.out.println("Circle area:");
        System.out.println("Input Radius");
        double r = scanner.nextDouble();
        ref = new Circle(r);
        ref.calculateArea();
        System.out.println("Parallelogram area:");
        ref = new Parallelogram();
        ref.calculateArea();
        scanner.close();
    }
}