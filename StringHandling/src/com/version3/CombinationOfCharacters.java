package com.version3;
public class CombinationOfCharacters {
	public static void combine(String s1, String s2) {
		int length1 = s1.length();
		int length2 = s2.length();
		
		int maxlength = length1 > length2 ? length1 : length2;
		
		String combinedString = "";
		
		for(int i = 0; i < maxlength; i++) {
			if(i < s1.length()) {
				combinedString = combinedString + s1.charAt(i);
			}
			if(i < s2.length()) {
				combinedString = combinedString + s2.charAt(i);
			}
		}
		
		System.out.println(combinedString);
	}
	public static void main(String[] args) {
		combine("Neha","Pandey");
		combine("Bobbatla","Hari");
		combine("Anjum","Prajapathi");
		

	}

}
