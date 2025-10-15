package Super_Demo;

class Animal1{
	Animal1(){
		System.out.println("animal is created");
	}
}

public class demo_SuperUsedInConstructor extends Animal1{
	demo_SuperUsedInConstructor(){
		  super();
		System.out.println("dog is created");
		  
	}



	public static void main(String[] args) {
		
		demo_SuperUsedInConstructor d=new demo_SuperUsedInConstructor();
	  

	}

}

