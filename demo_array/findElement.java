package demo_array;

import java.util.Scanner;

public class findElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]=new int[4];
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter array elements");
		
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();			
		}
		
		int array;
		for(int j=0;j<a.length;j++) {
			
			array=a[j];
			
			System.out.println(array);
		}
		
		System.out.println("Enter element to search");
		
		int element=sc.nextInt();
		for(int x=0;x<a.length;x++) {
			
			if(a[x]==element) {
				System.out.println("elemement found"+"position is: "+x);
				
			}
			
				
				
			}
			
		}
		
			
		}
		

	


