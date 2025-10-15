package Demo_Interface;

interface printable{
	void print();
}

class demoInterface implements printable{
	
	public void print() {
		System.out.println("Hello");
	}



	public static void main(String[] args) {
		
		demoInterface obj=new demoInterface();
		obj.print();

	}

}

