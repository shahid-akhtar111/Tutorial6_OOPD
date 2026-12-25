package Workshop_2;

public class Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d =new Dog();
		Cat c = new Cat();
		d.sound();
		c.sound();

	}

}
class Animals{
	void sound() {
		System.out.println("Animal makes sound.");
	}
}
class Dog extends Animals{
	@Override
	void sound() {
		System.out.println("Bark.");
	}
}
class Cat extends Animals{
	@Override
	void sound() {
		System.out.println("Meow.");
	}
}