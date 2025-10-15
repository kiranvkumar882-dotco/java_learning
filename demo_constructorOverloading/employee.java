package demo_constructorOverloading;

public class employee {

	employee(){
		
	System.out.println("Employee details: ");
	
	
	
}
	employee(String name){
		
		System.out.println("employee name :"+name);
		
		
	}
	
	employee(String nCompany,int id){
		
		System.out.println("Company name: "+nCompany);
		System.out.println("employee id: "+id);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		employee emp=new employee();
		employee emp1=new employee("kiran");
		employee emp2=new employee("allianz",8127);

	}

}
