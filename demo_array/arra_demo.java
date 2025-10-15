package demo_array;

import java.util.Scanner;

public class arra_demo {

	public static void main(String[] args) {
		// 1st way
		int a[]=new int[3];
		a[0]=20;
		a[1]=78;
		a[2]=90;
		
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(a[2]);
		
		//2nd way
		int b[]= {1,2,3,4};
		for (int i=0;i<b.length;i++) {
			System.out.println(b[i]);
		}
			
			//using for each loop
			
			int c[]= {1,2,3,4};
			
			for(int j:c) {
				System.out.println(j);
					
			}
			//using scanner class
			
			int d[]=new int[3];
			Scanner sc=new Scanner(System.in);
			
			System.out.println("Enter array elements:");
			
			for (int z=0;z<d.length;z++) {
				
				d[z]=sc.nextInt();
				
			}
			for (int x=0;x<d.length;x++) {
				System.out.println(d[x]);
				
				
			}
	
				
				
			}
			
		}
	


