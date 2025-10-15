package demo_string;

public class demo_immutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//immutable
		String n="kiran";
		n.concat("V Kumar");
		System.out.println(n);
		
		//hash code to get location
		
		String n1="kiran";
		String n2="kumar";
		System.out.println(n.hashCode());
		System.out.println(n1.hashCode());
		System.out.println(n2.hashCode());
		
		

	}

}
