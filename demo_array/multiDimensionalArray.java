package demo_array;

import java.util.Scanner;

public class multiDimensionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [][]a=new int[2][2];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array elements");
		for(int i=0;i<a.length;i++) {
			
			for(int j=0;j<a.length;j++) {
				
				a[i][j]=sc.nextInt();
				
				
			}
		}
		for(int x=0;x<a.length;x++) {
			for(int y=0;y<a.length;y++) {
				System.out.println(a[x][y]);
			}
			
		}
		//System.out.println(a[0][0]); to find element using index

	}

}
