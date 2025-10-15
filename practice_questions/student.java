package practice_questions;

import java.util.Scanner;

public class student {
	student(Scanner sc){
		
		System.out.println("enter name: ");
		String name=sc.nextLine();
	    
		System.out.println("enter age: ");
		int age=sc.nextInt();
		System.out.println("Name of student: "+name);
		System.out.println("Age of student: "+age);
	
	
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	    student sd=new student(sc);

	}

}
