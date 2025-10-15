package demo_keyboardReader;

import java.util.Scanner;

public class demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your name:");
		String name=sc.nextLine();
		
		System.out.println("Enter your class:");
		String class_name=sc.next();
		
		System.out.println("Enter your mark:");
		float mark=sc.nextFloat();
		
		
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		
		System.out.println("Are you a student?");
		boolean ans=sc.nextBoolean();
		
		System.out.println("Enter your address:");
		String address=sc.nextLine();
		
		
		System.out.println("Details of student:"+name+class_name+address+mark+age+ans);
		
		
		

	}

}
