package Workshop_2;

public class Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Eagle e = new Eagle();
		Animal a = new Animal();
		e.fly();
		a.eat();
	}
}

interface Flyable {
	void fly();
}
class Bird implements Flyable{
	public void fly() {
		System.out.println("Birds can fly.");	
	}
}
class Animal{
	void eat() {
		System.out.println("Animals can eat.");
	}
}
class Eagle extends Animal implements Flyable{
	public void fly() {
		System.out.println("Eagle can fly.");
	}
}
