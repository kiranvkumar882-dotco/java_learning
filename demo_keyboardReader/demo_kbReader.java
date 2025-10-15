package demo_keyboardReader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class demo_kbReader {

	
public static void main(String args[]) throws IOException {

	
//	BufferedReader b=new BufferedReader(new InputStreamReader(System.in));
//	System.out.println("Enter name");
//	String name=b.readLine();
//	System.out.println(name);
	
	InputStreamReader i= new InputStreamReader(System.in);
	BufferedReader b=new BufferedReader(i);
	System.out.println("Enter name");
	String name=b.readLine();
	System.out.println(name);
	
	System.out.println("Enter mark");
	String m1=b.readLine();
	int mark1=Integer.parseInt(m1);
	System.out.println(mark1);
	
	
	
	
	
	
}
}

