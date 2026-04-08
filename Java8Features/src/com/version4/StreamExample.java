package com.version4;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class StreamExample {
	public static void main(String[] args) {

		String subjects[] = {"Web Programming", "Java Programming", "Web Services",
							"C Programming", "Web Technologies", "Middleware Technolgies",
							"Scripting Languages", "Python Programming",
							"Data Base Management System", "Data Warehousing",
							"Web Programming", "Java Programming" };
		
		List<String> list = Arrays.asList(subjects);
		
		long count = list.stream().filter(element -> element.startsWith("Data")).count();
		System.out.println("Number of Subjects Starts with Data :"+count);
		
		System.out.println("Subjects Starts with Data: ");
		list.stream().filter(element -> element.startsWith("Data"))
					 .forEach(element -> System.out.println(element));
		
		count = list.stream().count();
		System.out.println("Total Numbers of Subjects: "+count);
		
		count = list.stream().distinct().count();
		System.out.println("Total Numbers of Subjects without Duplicates: "+count);
		
		System.out.println("Subjects ends with Programming and Technologies: ");
		list.stream()
		.filter(element -> element.endsWith("Technologies") || element.endsWith("Programming"))
		.distinct()
		.forEach(element -> System.out.println(element));
		
		System.out.println("Subjects starts with Web and convert them into upper case: ");
		list.stream()
		.filter(element -> element.startsWith("Web"))
		.map(element -> element.toUpperCase())
		.forEach(element -> System.out.println(element));
		
		System.out.println("Elements in Ascending order: ");
		list.stream().sorted().distinct()
		.forEach(element ->System.out.println(element));
		
		System.out.println("Elements in Descending order: ");
		list.stream().sorted(Collections.reverseOrder()).distinct()
		.forEach(element ->System.out.println(element));
	}

}
