package NestedClass;

abstract class Animal{
	abstract void sound();
}

public class AnonymousInnerDemo {

	public static void main(String[] args) {
		
		//Anonymous Inner Class
		Animal a=new Animal() {
			void sound() {
				System.out.println("Roar from anonymous Inner class");
			}
		};
		a.sound();
			
		}
				

	}


