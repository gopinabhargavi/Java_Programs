package com.version5;
import java.util.LinkedList;
public class LinkedListExample4 {
	public static void main(String[] args) {
	
		LinkedList<String> list = new LinkedList<String>();
		
		list.add("Variety Vignesh"); 	//0
		list.add("Park Jimin");     	//1
		list.add("Joen Jungguk");  		//2
		list.add("Kim Namjoon");   		//3
		list.add("Kim Soekjin");		//4
		list.add("Min Yoongi");			//5
		
		list.add("Park jimin");			//6
		list.add("Joen Jungguk"); 		//7
		
		list.set(3,"Kim namjjon Rm");  // to update the value..
		
		for(String x : list) {
			System.out.print(x+ ",");
		}
	}

}
