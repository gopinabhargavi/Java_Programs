package com.version9;
public class NestedTryExample {
	public static void main(String[] args) {
		
		String names[] = {"park jimin", null, "joen junguk", null, 
						  "jung hoesk", "kim namjoon", null, "kim soekjin",
						   null, "kim Teahyung", null, "Min yoongi", null , 
						   "bts"}; 
		for(String name : names) {
			try {
				System.out.println(name.toUpperCase());
				try {
					char ch = name.charAt(6);
					System.out.println(ch);
				}
				catch(StringIndexOutOfBoundsException e) {
					System.out.println("No 6th index....");
				}
			}catch(NullPointerException e) {
				System.out.println("Cant convert null into uppercase...");
			}
		}
	}

}
