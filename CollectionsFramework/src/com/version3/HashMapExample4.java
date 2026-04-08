package com.version3;
import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public class HashMapExample4 {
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
		
		System.out.println(students.containsKey("21QUIA143"));
		System.out.println(students.containsValue("Doremon Gowry"));
		
		System.out.println(students.containsKey("21QU1A501"));
		System.out.println(students.containsValue("Variety Vignesh"));

		
	}

}
