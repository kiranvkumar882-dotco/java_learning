package demo_array;

public class ReturnArrayFromMethod {
	
	static int[] get() {
		
		int arr[]= {5,6,7,8};
		return arr;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr1[]=get();
		
		for(int i=0;i<arr1.length;i++) {
			
			System.out.println(arr1[i]);
			
		}

	}

}
