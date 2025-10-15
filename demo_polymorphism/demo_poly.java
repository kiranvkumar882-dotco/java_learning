package demo_polymorphism;

class x{
	void display() {
		System.out.println("Display from x");
		
		
		
	}
	
}

class demo_poly extends x{
	
	void display() {
		
		System.out.println("Display from B");
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		demo_poly  obj=new demo_poly();
		obj.display();

	}
	
}

