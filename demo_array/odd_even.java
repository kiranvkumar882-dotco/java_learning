package demo_array;

import java.util.Scanner;

public class odd_even {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]=new int[10];
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter array elements");
		
		for(int i=0;i<a.length;i++) {
			
			a[i]=sc.nextInt();
			
			
		}
		
		for(int j=0;j<a.length;j++) {
			
			System.out.println(a[j]);
			
		}
		
		System.out.println("Even num are");
		
		for (int x=0;x<a.length;x++) {
			
			
			if(a[x]%2==0) {
				
				System.out.println(a[x]);
				
				
			}
			
		}
		
		System.out.println("Odd num are");
		
		for (int x=0;x<a.length;x++) {
			
			
			if(a[x]%2!=0) {
				
				System.out.println(a[x]);
				
				
			}
			
		}
		
		
		
		
		
		

	}

}
