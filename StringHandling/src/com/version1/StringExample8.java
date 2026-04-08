package com.version1;
public class StringExample8 {
	public static void main(String[] args) {
		
		String email1 ="pandey@gmail.com";
		String email2 ="pandey@gmail.com";
		String email3 ="PANDEY@GMAIL.com";
		
		System.out.println(email1.compareTo(email2));  //0(based on ASCII values)
		System.out.println(email1.compareTo(email3));	//32
		
		System.out.println(email1.compareToIgnoreCase(email2));	//0
		System.out.println(email1.compareToIgnoreCase(email3));	//0
	}

}
