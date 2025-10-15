package Demo_Interface;

interface printable5{
	void print();
}

interface showable extends printable5{
	void show();
}
class demo_interfaceInheritance implements showable{
	public void show() {
		System.out.println("hello from show");
	}
	public void print() {
		System.out.println("hello from welcome");
	}
	
	public static void main(String[] args) {
		demo_interfaceInheritance i1=new demo_interfaceInheritance();
		i1.show();
		i1.print();
	}
}
