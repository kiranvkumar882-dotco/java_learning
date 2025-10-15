package thisKeyword;
//to return current class instance or object

class Test{
	Test getObject() {
		return this;
		
	}
	void display() {
		System.out.println("Object returned successfully");
		
	}
}

public class example2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test t1=new Test();
		
		t1.getObject().display();

	}

}
