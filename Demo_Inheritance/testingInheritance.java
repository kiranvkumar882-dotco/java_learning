package Demo_Inheritance;

class Animal{
	
	void eat() {
		
		System.out.println("Eating");
		
		
	}
	
	
	
}

class Dog extends Animal{
	
	void bark() {
		
		System.out.println("barking");
			
		
		
	}
	
	
	
}


class Cat extends Animal{
	
	void meow() {
		
		System.out.println("meowing");
		
		
	}
	
	
	
}

public class testingInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cat obj1=new Cat();
		obj1.eat();
		obj1.meow();

	}

}
