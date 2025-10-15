package NestedClass;

class hello{
	void greet() {
		System.out.println("Hello from normal class");
	}
}

public class AnonymousDemo2 {

	public static void main(String[] args) {
		hello h=new hello() {
			void greet() {
				System.out.println("hello from overridden");//method overridden
			}
		};
		h.greet();
				

	}

}
