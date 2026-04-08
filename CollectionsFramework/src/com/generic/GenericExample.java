//generic works for objects-->Integer,String
package com.generic;
public class GenericExample {
	public static <T> void display(T arr[]) {
		for(T x : arr) { 		//Auto unboxing
			System.out.println(x);
		}
	}
	public static void main(String[] args) {
		Integer obj1[] = {10, 20, 30, 40, 50};
		display(obj1);
		
		String obj2[] = {"rm", "jin", "jhope", "suga", "jimin", "v", "jk"};
		display(obj2);
		
		Double obj3[] = {12.36, 22.10, 96.23, 78.11, -78.23};
		display(obj3);

	}

}
