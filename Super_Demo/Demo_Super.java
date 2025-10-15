package Super_Demo;

class Animal{
	void eat() {
		System.out.println("eating....");
	}
}
class super_Method extends Animal{
	void eat() {
		System.out.println("eating bread...");
		super.eat();
	}
	void bark() {
		System.out.println("barking....");
	}
}

public class Demo_Super {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		super_Method d=new super_Method();
		d.eat();
		d.bark();
		

	}

}
