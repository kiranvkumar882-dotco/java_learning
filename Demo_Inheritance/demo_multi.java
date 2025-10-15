package Demo_Inheritance;

class A1{
	void display() {
		
		
		System.out.println("Hello from A");
		
	}
}
	 class B1 extends A1{
		
		void show(){
			
			System.out.println("Hello from B");
			
			
			
			
		}
	}
		
		class demo_multi extends B1{
			
			void showMsg() {
				
				System.out.println("Hello from c");
				
			
				
				
			}
			public static void main(String[] args) {
				// TODO Auto-generated method stub
				demo_multi obj=new demo_multi();
				obj.display();
				obj.show();
				obj.showMsg();
			
			
			
		
		
		
	}
		}
	
	
	
	
	
	
	



