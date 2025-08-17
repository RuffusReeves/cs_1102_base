package cs_1102_base;

public class Begin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1. Basic Syntax Demo.
		System.out.println("Hello, World!");
		// 2. Variables and Data Types Demo.
		int age = 25;			//Integer
		double price = 19.99;	// Decimal number
		char letter = 'A';		// Single Character
		boolean is0n = true;	// True or false
		String name = "Adele";	// Text
		// 3. Conditionals Demo.
		if(age >= 18) {
			System.out.println("Adult");
			}else {
			System.out.println("Minor");
		}
		// 4. Loops Demo.
		for(int i=0; i<5; i++) {
			System.out.println(i);
		}
		// 5. Arrays Demo.
		Object[] things = {age, price, letter, is0n, name};
		System.out.println(things[0]);
		
		Cat c = new Cat("Tom");
		c.eat();			// From Animal
		c.speak();			// From Cat
		Dog d = new Dog("Max");
		d.eat();			// From Animal
		d.speak();			// From Dog

	}
	// 6. Methods Demo.
	public static int square(int x) {
		return x * x;
	}
	// 7. Classes and Objects.
	static class Animal{
		void eat() {System.out.println("Eating");}
	}
	// 8. Inheritance
	static class Dog extends Animal{
		String name;
		Dog(String n){ name=n; }
		void speak() {System.out.println(name+" says Woof!");}
	}
	//
	static class Cat extends Animal{
		String name;
		Cat(String n){ name=n; }
		void speak() { System.out.println("Meow");}
	}
}
