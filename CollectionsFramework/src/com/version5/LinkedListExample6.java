package com.version5;
import java.util.LinkedList;
public class LinkedListExample6 {
	public static void main(String[] args) {
	
		LinkedList<String> list = new LinkedList<String>();
		
		list.add("Variety Vignesh"); 	//0
		list.add("Park Jimin");     	//1
		list.add("Joen Jungguk");  		//2
		list.add("Kim Namjoon");   		//3
		list.add("Kim Soekjin");		//4
		list.add("Min Yoongi");			//5
		
		list.add("Park Jimin");			//6
		list.add("Joen Jungguk"); 		//7
		
		System.out.println(list.contains("jhope"));  // search 		
		System.out.println(list.contains("Variety Vignesh"));
		
		System.out.println(list.isEmpty()); // to check whether an array is empty or not
		list.clear(); // to delete elements...
		System.out.println(list.isEmpty());
		
		for(String x : list) {
			System.out.print(x+ ",");
		}
	}

}
