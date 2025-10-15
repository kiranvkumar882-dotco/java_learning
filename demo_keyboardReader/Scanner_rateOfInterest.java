package demo_keyboardReader;

import java.util.Scanner;

public class Scanner_rateOfInterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Initial amount");
    
   int i=sc.nextInt();
   
   System.out.println("Enter No: of years");
   int n=sc.nextInt();
   
   System.out.println("Enter Rate of Interest");
   int r=sc.nextInt();
   
   int p=(i*n*r);
   
   System.out.println("Initial amount: "+i);
   System.out.println("No: of years: "+n);
   System.out.println("Enter rate of interest: "+r);
   System.out.println("pricipal amount: "+p);
   
	}

}
