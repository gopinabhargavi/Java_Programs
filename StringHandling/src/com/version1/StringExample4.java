package com.version1;
public class StringExample4 {
	public static void main(String[] args) {
		
		String message = "Gowry is good girl Gowry from Bihar";
		
		int index = message.indexOf("good");
		System.out.println(index);
		
		index = message.indexOf("Gowry");
		System.out.println(index);
		
		index = message.lastIndexOf("Gowry");
		System.out.println(index);

	}

}
