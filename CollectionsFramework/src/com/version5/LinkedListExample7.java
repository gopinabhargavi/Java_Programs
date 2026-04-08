package com.version5;
import java.util.LinkedList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public class LinkedListExample7 {
	public static void main(String[] args) {

		Integer arr[] = {856,-11, 56, 78, 1, 41, 6, 856, -555};
		
		List<Integer> list = Arrays.asList(arr);
		
		LinkedList<Integer> al = new LinkedList<Integer>(list);
		
		for(int x : al) {
			System.out.print(x+" ");
		}

		System.out.println();
		
		Collections.sort(al);
		for(int x : al) {
			System.out.print(x+" ");
		}
		
		System.out.println();
		
		Collections.reverse(al);
		for(int x : al) {
			System.out.print(x+" ");
		}
		
	}

}
