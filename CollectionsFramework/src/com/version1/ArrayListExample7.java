package com.version1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public class ArrayListExample7 {
	public static void main(String[] args) {

		Integer arr[] = {856,-11, 56, 78, 1, 41, 6, 856, -555};
		
		List<Integer> list = Arrays.asList(arr);
		
		ArrayList<Integer> al = new ArrayList<Integer>(list);
		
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
