package com.set;

import java.util.TreeSet;
import java.util.Collections;
import java.util.Set;

public class TreeSetExample {
	public static void main(String[] args) {
		Set<String> set = new TreeSet<String>();
		
//		Set<String> set = new TreeSet<String>(Collections.reverseOrder());
		
//		set.add(null);
		set.add("Kim Namjoon");
		set.add("Kim Seokjin");
		set.add("Min Yoongi");
		set.add("Jung Hoesok");
		set.add("Park Jimin");
		
		set.add("Jung Hoesok");
		set.add("Park Jimin");
//		set.add(null);
		
		for(String x : set) {
			System.out.println(x);
		}
		
		System.out.println(set.contains("Kim Namjoon"));
		System.out.println(set.isEmpty());
		System.out.println(set.remove("Kim Seokjin"));
		System.out.println(set.remove("Jk"));

	}

}
