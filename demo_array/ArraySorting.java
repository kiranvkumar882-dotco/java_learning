package demo_array;

import java.util.Scanner;

public class ArraySorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i;
		int j;
		
		Scanner sc=new Scanner(System.in);
		int a[]=new int[4];
		
		System.out.println("Enter array elements");
		
		for(int x=0;x<a.length;x++) {
			a[x]=sc.nextInt();	
			
		}
		
		for(int y=0;y<a.length;y++) {
			System.out.println(a[y]);
		}
		
		//sorting
		
		System.out.println("Sorting");
		
		for(i=0;i<4;i++) {
			
			
			for(j=i+1;j<4;j++) {
			
				if(a[i]>a[j]) {
				int temp=a[i];
				a[i]=a[j];
				a[j]=temp;	
				
			}
				
			}
		}
		for(int z=0;z<a.length;z++) {
			System.out.println(a[z]);
			
		}
		
		
		

	}

}
