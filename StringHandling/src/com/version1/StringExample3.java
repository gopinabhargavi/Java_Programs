package com.version1;
public class StringExample3 {
	public static void main(String[] args) {
		
		String name = "Veera Venkata Kanaka Maha Variety Varshith Baba";
		
		String arr[] = name.split(" ");
		
		System.out.println(arr.length);
		
		for(String x : arr) {
			System.out.println(x);
		}
	}

}
