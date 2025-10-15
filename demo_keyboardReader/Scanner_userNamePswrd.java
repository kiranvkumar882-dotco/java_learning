package demo_keyboardReader;

import java.util.Scanner;

public class Scanner_userNamePswrd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner obj=new Scanner(System.in);
		
		System.out.println("Enter username: ");
		String UserName=obj.nextLine();
		
		System.out.println("Enter password");
		String password=obj.nextLine();
		
		System.out.println("Username is: "+UserName);
		System.out.println("Passowrd is: "+password);

	}

}
