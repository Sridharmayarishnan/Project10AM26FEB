package org.stringg;

public class StringType {
	
	public static void main(String[] args) {
		
		String s =  ("Welcome");
		String s1=("Welcome");
		System.out.println(System.identityHashCode(s));
		System.out.println(System.identityHashCode(s1));
		
		System.out.println("-------------------");
		
		
		String s2 = new String("Welcome");
		String s3 = new String ("java");
		System.out.println(System.identityHashCode(s2));
		System.out.println(System.identityHashCode(s3));
		
		
		System.out.println("-------------------");
		
		
		String s4 = ("Welcome");
		String s5 = ("Welcome");
		
		
		System.out.println("Before s4 :"+ s4);
		System.out.println("Before s5 :"+s5);

	String s6 = s4.concat(s5);
	
	
	System.out.println("After s4 :"+ s4);
	System.out.println("After s5 :"+s5);
	System.out.println("s6 :"+s6);
	
	System.out.println(System.identityHashCode(s4));
	System.out.println(System.identityHashCode(s5));
	System.out.println(System.identityHashCode(s6));
	
	
		System.out.println("-------------------");
	
	StringBuffer s7 = new StringBuffer ("Welcome");
	StringBuffer s8 =new StringBuffer ("Welcome");
	
	System.out.println("Before s7 :"+ s7);
	System.out.println("Before s8 :"+s8);
	
	s8.append(s7);
	System.out.println("After s7 :"+ s7);
	System.out.println("After s8 :"+s8);
	
	
	System.out.println(System.identityHashCode(s7));
	System.out.println(System.identityHashCode(s8));
	
	System.out.println("-------------------");
	
	String s9 = ("Welcome");
	String s10 = ("Welcome");
	System.out.println(s9.equals(s10));
	System.out.println(s9==s10);
	
	System.out.println("-------------------");
	
	String s11 = new String("Welcome");
	String s12 = new String ("Welcome");
	System.out.println(s11.equals(s12));
	System.out.println(s11==s12);
	
	
	}

}
