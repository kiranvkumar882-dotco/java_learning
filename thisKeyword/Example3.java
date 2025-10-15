package thisKeyword;
//To pass an argument in the constructor code

class X{
	void show() {
		Y y1=new Y(this);
	}
	
}

class Y{
	Y(X obj){
		System.out.println("Constructor get object of class A");
	}
}

public class Example3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		X x1=new X();
		x1.show();

	}

}
