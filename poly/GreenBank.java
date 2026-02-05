package org.poly;

public class GreenBank extends RbiBank{

public void savings() {
		System.out.println("Savings is 7%");
	}
public void current() {
	System.out.println("Current is 9%");
	}
	
public   void deposit() {
		
System.out.println("Deposit is 10%");
	}
	
	public static void main(String[] args) {
		
		GreenBank d = new GreenBank ();
		d.savings();
		d.current();
		d.deposit();
		d.fixed();
		
		
		
		System.out.println("--------------------");
		RbiBank s = new GreenBank();
		
		s.savings();
		s.current();
				
	}
}
