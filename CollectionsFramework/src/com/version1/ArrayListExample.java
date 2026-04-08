package com.version1;
import java.util.ArrayList;
public class ArrayListExample {
	public static void main(String[] args) {
	
		ArrayList<String> list = new ArrayList<String>();
	
		list.add("Variety Vignesh"); 	//0
		list.add("Park Jimin");     	//1
		list.add("Joen Jungguk");  		//2
		list.add("Kim Namjoon");   		//3
		
		System.out.println(list.get(0));
		
		System.out.println(list.get(1));
	}

}
