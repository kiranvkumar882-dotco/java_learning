package NestedClass;

class Outer1{
	void display() {
		String localMsg="Hello from local variable";
		
		//Local Inner Class inside method
				
		class LocalInner{
			void show() {
				System.out.println("Inside local inner class");
				System.out.println("Message:"+localMsg);
			}
		}
		
		//Object of local inner class can be created only here
		LocalInner inner=new LocalInner();
		inner.show();
	}
}

public class LocalInnerDemo {

	public static void main(String[] args) {
		
		Outer1 outer=new Outer1();
		outer.display();
		// TODO Auto-generated method stub

	}

}
