package Demo_Interface;

interface printable4{
	static void show2() {
		System.out.println("hello from show2");
	}
}

interface printable3{
	private void display() {
		System.out.println("hello from display");
	}
	
	default void display1() {
		display();
	}
}

interface printable2{
	default void show() {
		System.out.println("hello from show");
	}
}


class demo_interface2 implements printable3,printable2,printable4{//interface supports multiple inheritance
	
	public static void main(String[] args) {
		demo_interface2 obj1=new demo_interface2();
		obj1.show();
		obj1.display1();
		printable4.show2();
	}
	
	
}


