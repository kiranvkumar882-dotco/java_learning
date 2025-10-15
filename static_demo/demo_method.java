package static_demo;

public class demo_method {
	int multiple(int a,int b) {
		return a*b;
	}
	
	static int add(int a,int b) {//with parameter and return type
		return a+b;
	}
	static void sum() {//without parameter without return type
		int a=10;
		int b=20;
		System.out.println(a+b);
	}
	
	static void sub(int a,int b) {//with parameter without return type
		System.out.println(a-b);
		
	}
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(add(2,3));
		
		demo_method obj=new demo_method();
		System.out.println(obj.multiple(5, 4));
		sub(70,60);
		sum();

	}

}
