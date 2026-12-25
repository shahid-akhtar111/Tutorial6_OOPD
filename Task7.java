package Workshop_2;

public class Task7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Circle c = new Circle();
	     Rectangle r = new Rectangle();

	     System.out.println("Circle area: " + c.area());
	     System.out.println("Rectangle area: " + r.area());

	}

}
abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    double radius = 5;

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length = 4;
    double width = 6;

    double area() {
        return length * width;
    }
}
