package NestedClass;

class outer{
	private String message="hello from outer";
	
	//static nested class
	static class staticNested{
		void display() {//since method is non static we cannot call the method directly
			System.out.println("Inside the static nested class");
		}
	}
	
	class Inner{
		void display() {
			System.out.println("Inside inner class");
			System.out.println("Accessing outer message"+message);
		}
	}
}
public class demo_nestedClass {

	public static void main(String[] args) {
		
		//Creating object for static nested class
		
		outer.staticNested nestedObj=new outer.staticNested();
		nestedObj.display();
		
		//Creating object for inner class(need outer object first)
		
		outer outerObj=new outer();
		outer.Inner innerObj=outerObj.new Inner();
		innerObj.display();
	}

}
