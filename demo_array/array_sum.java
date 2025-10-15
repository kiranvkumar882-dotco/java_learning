package demo_array;

import java.util.Scanner;

public class array_sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]=new int[5];
		int sum=0;
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter array elements");
		
		for(int i=0;i<a.length;i++) {
			
			a[i]=sc.nextInt();
			
		}
		
		for(int j=0;j<a.length;j++) {
			
			sum=sum+a[j];
			
			
		}
		System.out.println("sum of num="+sum);
		

	}

}
