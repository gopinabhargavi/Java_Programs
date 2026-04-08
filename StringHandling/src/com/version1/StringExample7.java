package com.version1;
public class StringExample7 {
	public static void main(String[] args) {
		
		String email1 ="pandey@gmail.com";
		String email2 ="pandey@gmail.com";
		String email3 ="PANDEY@GMAIL.com";
		
		System.out.println(email1.equals(email2));  //true
		System.out.println(email1.equals(email3));	//false
		
		System.out.println(email1.equalsIgnoreCase(email2));	//true
		System.out.println(email1.equalsIgnoreCase(email3));	//true
	}

}
