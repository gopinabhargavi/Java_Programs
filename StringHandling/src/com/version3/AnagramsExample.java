package com.version3;

import java.util.Arrays;

public class AnagramsExample {
	public static void checkAnagrams(String str1, String str2) {
		if(str1.length() != str2.length()) {
			System.out.println("Not Anagrams");
			return;
		}
		str1 = str1.toLowerCase();
		str2 = str2.toLowerCase();
		
		char arr1[] = str1.toCharArray();
		char arr2[] = str2.toCharArray();
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		boolean result = Arrays.equals(arr1, arr2);
		if(result) {
			System.out.println("Anagrams");
		}else {
			System.out.println("Not Anagrams");
		}
	}
	
	public static void main(String[] args) {
		checkAnagrams("Silent", "Listen");
		checkAnagrams("Earth", "Heart");
		checkAnagrams("Hari", "Hara");
		checkAnagrams("Bobbatlu", "Chapathi");

	}

}
