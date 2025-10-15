package demo_abstarct;

abstract class Abst{
	abstract void show();
	//abstract void show1();
	
}

class demo extends Abst{
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		demo obj=new demo();
		obj.show();
	}
		 void show() {
				System.out.println("hai");
			}
		

	}



