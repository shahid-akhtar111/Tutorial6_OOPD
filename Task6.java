package Workshop5;

public class Task6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shape s1 = new Circle();
		Shape s2 = new Square();
		Shape s3 = new Triangle();
		Shape s4 = new Rectangle();
		
		s1.draw();
		s2.draw();
		s3.draw();
		s4.draw();
	}
}

//Common Interface
interface Shape{
	void draw();
}

//Circle class
class Circle implements Shape{
	public void draw() {
		System.out.println("Drawing Circle.");
	}
}

//Square class
class Square implements Shape{
	public void draw() {
		System.out.println("Drawing Triangle.");
	}
}

//Triangle class
class Triangle implements Shape{
	public void draw() {
		System.out.println("Drawing Triangle.");
	}
}

//Rectangle class
class Rectangle implements Shape{
	public void draw() {
		System.out.println("Drawing Rectangle.");
	}
}