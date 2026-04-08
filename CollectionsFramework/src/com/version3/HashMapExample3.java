package com.version3;
import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public class HashMapExample3 {
	public static void main(String[] args) {
		
		HashMap<String, String> students = new HashMap<String, String>();
		
		students.put("21QU1A577", "Danger David");
		students.put("21QU1A516", "Variety Vignesh");
		students.put("21QU1A511", "Bull Bull Bhargavi");
		students.put("21QU1A501", "Kantri Koushik");
		
		
		students.put(null, "Danger Navya");
		students.put(null, "Bobbatla Bhavana");
		
		
		students.put("21QU1A588", null);
		students.put("21QU1A599", null);
		
		students.put("21QU1A588", "Sree Vidhya Painter");
		students.put("21QU1A599", "Marie Gold Mounika");
		
		System.out.println(students);
		System.out.println(students.size());

		Set<String> keys = students.keySet();
		
		for(String key : keys) {
			System.out.print(key+" ");
		}
		System.out.println();
		
		Collection<String> values = students.values();
		
		for(String value : values) {
			System.out.print(value+" ");
		}
		System.out.println();
	}

}
