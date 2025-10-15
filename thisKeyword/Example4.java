package thisKeyword;
//to pass an argument in the method
class A1{
	void print(A1 obj) {
		System.out.println("Method called using current obj");
	}
	void callMethod() {
		print(this);
	}
}

public class Example4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A1 a2=new A1();
		a2.callMethod();

	}

}
