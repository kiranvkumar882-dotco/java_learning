package demo_array;

import java.util.Scanner;

public class addition_multiDarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int [][]a={{1,2},{3,4}};
		int [][]b={{5,6},{7,8}};
		int [][]c=new int [2][2];		
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				c[i][j]=a[i][j]+b[i][j];
			}
			
		}
		for(int x=0;x<2;x++) {
			for(int y=0;y<2;y++) {
				System.out.println(c[x][y]);
			}
		}
		
		
		
		
	}

}
