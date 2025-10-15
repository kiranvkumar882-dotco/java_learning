package NestedClass;


class Outer{
	private String msg="Hello from outer";
	
	class Inner{
		void show() {
			System.out.println("Inside Member Inner Class");
			System.out.println("outer msg: "+msg);
		}
	}
}

public class MemberInnerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Outer outer=new Outer();
		Outer.Inner inner=outer.new Inner();
		inner.show();

	}

}
