package com.version6;
import java.util.Vector;
public class VectorListExample {
	public static void main(String[] args) {
	
		Vector<String> list = new Vector<String>();
	
		list.add("Variety Vignesh"); 	//0
		list.add("Park Jimin");     	//1
		list.add("Joen Jungguk");  		//2
		list.add("Kim Namjoon");   		//3
		
		System.out.println(list.get(0));
		
		System.out.println(list.get(1));
	}

}
