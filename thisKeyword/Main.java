package thisKeyword;
//To pass object as an argument

class A {
	void show() {
		B b=new B();
		b.display(this);
		
	}
}

class B{
	void display(A obj) {
		
		System.out.println("Received object from Class A");
	}
	
}

public class Main{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
A a1=new A();
a1.show();
	}
	}



