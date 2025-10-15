package Demo_Inheritance;

class A{
	void display() {
	System.out.println("Parent class");

	
}
}
	class B extends A{
		
		void show() {
			
			System.out.println("Child class");
			
			
		}
		
	}

public class demo_single {
	public static void main(String args[]) {
		B obj=new B();
		obj.display();
		obj.show();
		
		
		
	}
		
		
	}


