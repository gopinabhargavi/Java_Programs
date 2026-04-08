package com.version2;
public class SBExample2 {
	public static void main(String[] args) {
		
		String message = "Hari Hara Tiffin Center Hari Hara Xerox Center";
		message = message.replace("Hari Hara", "Neha Pandey");
		System.out.println(message);

		StringBuffer sb = new StringBuffer("Bashi is a good girl Bashi from SRGEC");
		sb.replace(0, 5, "Bhagyamma");
		System.out.println(sb);
	}

}
