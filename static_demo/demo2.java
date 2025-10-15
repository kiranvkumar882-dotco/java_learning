package static_demo;


public class demo2 {
	static int count=0;
	public void increment() {
		count++;
		System.out.println(count);
	}
	public void change() {
		count=count+5;
		System.out.println("count is"+count);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		demo2 obj=new demo2();
		obj.increment();
		obj.change();
		
		

	}

}
