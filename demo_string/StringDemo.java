package demo_string;

public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//charAt()
		String name="hello";
		char ch=name.charAt(3);
		System.out.println(ch);
		
		//concat
		String str="java";
		str=str.concat(" is a programming language");
		System.out.println(str);
		
		//contains
		String name1="do you know me";
		System.out.println(name1.contains("do you"));
		
		//endswith
		String s1="java by java";
		System.out.println(s1.endsWith("a"));
		System.out.println(s1.endsWith("p"));
		
		
	    //equals
		String s2="java";
		String s3="java";
		System.out.println(s2.equals(s3));
		
		//compareTo
		String s4="Sachin";
		String s5="Sachin";
		String s6="Natan";
		System.out.println(s4.compareTo(s5));
		System.out.println(s4.compareTo(s6));
		System.out.println(s6.compareTo(s5));
		
		//equalsIgnoreCase
		String s7="hello";
		String s8="Hello";
		System.out.println(s7.equalsIgnoreCase(s8));
		
		//startsWith
		String s9="Hello";
		System.out.println(s9.startsWith("H"));
		System.out.println(s9.startsWith("h"));
//		
		//getBytes()
		String a1="ABCD";
		byte[] b=a1.getBytes();
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
			
		}
		
		//getChars
		String a2="hello";
		char[] ch1=new char[10];
		a2.getChars(1, 3, ch1, 0);
        System.out.println(ch1);		
		
        //indexOf
        String a3="earthh is a planet, that is our planet";
        System.out.println(a3.indexOf("planet"));
        
        //isEmpty
        String a4="";
        System.out.println(a4.isEmpty());
        
        //lastIndexOf
		String a5="It is what it is...";
		int b1=a5.lastIndexOf("is");
		System.out.println(b1);
		
		//join
		String joinString1=String.join("-","welcome","to","java");
		System.out.println(joinString1);
		//length
		System.out.println(joinString1.length());
		//replace
		String replaceString=joinString1.replace('o', 's');
		System.out.println(replaceString);
		//replaceAll
		String replaceAll=a5.replaceAll("is", "was");
		System.out.println(replaceAll);
		
		//split
		String []words=a5.split(" ");
		for (String i:words) {
			System.out.println(i);
		}
		
		//startsWith and endsWithh
		System.out.println(a2.startsWith("h"));
		
		System.out.println(a2.endsWith("o"));
		
		//toLowerCase and toUpperCase
		String a6=a2.toUpperCase();
		System.out.println(a6);
		
		String a7="JAVA";
		String aLower=a7.toLowerCase();
		System.out.println(aLower);
		
		//trim
		String a8="Hi there, How are you  ";
		String tr=a8.trim();
		System.out.println(tr);
		
		//valueOf
		int c=98;
		System.out.println(String.valueOf(c));
		
		//substring
		String c1="Java is a language";
		System.out.println(c1.substring(2,8));
		
		

	}

}
