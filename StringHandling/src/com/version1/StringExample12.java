package com.version1;
public class StringExample12 {
	public static void main(String[] args) {
	
		String arr[] = {"Pandey Kumari", "Vignesh Shetty", "Navya Kumari", 
						"Gowry Shetty", "Pandey Prashanth", "Gowry Doreman"};
		
		for(String name : arr) {
			if(name.endsWith("Shetty")) {
				System.out.println(name);
			}
		}
		
		System.out.println("===============");
		
		for(String name : arr) {
			if(name.startsWith("Pandey")) {
				System.out.println(name);
			}
		}

	}

}
