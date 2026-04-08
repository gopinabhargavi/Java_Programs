package com.version5;
import java.util.LinkedList;
public class LinkedListExample {
	public static void main(String[] args) {
	
		LinkedList<String> list = new LinkedList<String>();
	
		list.add("Variety Vignesh"); 	//0
		list.add("Park Jimin");     	//1
		list.add("Joen Jungguk");  		//2
		list.add("Kim Namjoon");   		//3
		
		System.out.println(list.get(0));
		
		System.out.println(list.get(1));
	}

}
