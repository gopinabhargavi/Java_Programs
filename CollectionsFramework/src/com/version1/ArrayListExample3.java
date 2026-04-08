package com.version1;
import java.util.ArrayList;
public class ArrayListExample3 {
	public static void main(String[] args) {
	
		ArrayList<String> list = new ArrayList<String>();
		
		list.add("Variety Vignesh"); 	//0
		list.add("Park Jimin");     	//1
		list.add("Joen Jungguk");  		//2
		list.add("Kim Namjoon");   		//3
		list.add("Kim Soekjin");		//4
		list.add("Min Yoongi");			//5
		
		list.add("Park jimin");			//6
		list.add("Joen Jungguk"); 		//7
		
//		list.add--->add to the end of the list
		
		list.add(2, "Kim Teahyung");  // at specific position
		
		for(String x : list) {
			System.out.print(x+ ",");
		}
	}

}
