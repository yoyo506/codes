
abstract class Shape {

    
    abstract double calculateArea();

    
    void display() {
        System.out.println("This is a shape.");
    }
}


class Circle extends Shape {
    double radius;

    
    Circle(double radius) {
        this.radius = radius;
    }

   
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}


public class AbstractDemo {
    public static void main(String[] args) {

        
        Circle c = new Circle(5.0);

        
        c.display();  // from abstract class
        double area = c.calculateArea(); // implemented in subclass

        System.out.println("Area of circle: " + area);
    }
}