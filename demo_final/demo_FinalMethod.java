package demo_final;

class Student{
	final void display() {
		System.out.println("paarent display");
	}
}

class name extends Student{
	//void display() {
	//	System.out.println("child created");
	//}
	
	
}

public class demo_FinalMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		name n=new name();
		n.display();

	}

}
