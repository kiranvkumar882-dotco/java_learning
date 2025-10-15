package demo_array;

import java.util.Scanner;

public class array_rev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]=new int[4];
		
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter elements");
		
		for(int i=0;i<a.length;i++) {
			
			a[i]=sc.nextInt();
		}
//		
		System.out.println("Array elements are");
		
		for(int j=0;j<a.length;j++) {
			
			System.out.println(a[j]);
			
		}
		
		System.out.println("Reversing");
		
		for(int x=a.length-1;x>=0;x--) {
			
			System.out.println(a[x]);
		
			
			
		}

	}

}
