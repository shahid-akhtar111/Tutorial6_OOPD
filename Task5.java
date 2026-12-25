package Workshop_2;

public class Task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog1 d = new Dog1();

	}

}
class Animal1{
	Animal1(){
		System.out.println("Animal created.");
	}
}
class Dog1 extends Animal1{
	Dog1(){
		super();
		System.out.println("Dog created.");
	}
}