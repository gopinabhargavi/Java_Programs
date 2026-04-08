package com.map;
import java.util.Collections;
import java.util.TreeMap;
public class TreeMapExample {
	public static void main(String[] args) {
		//TreeMap<String, String> students = new TreeMap<String, String>(Collections.reverseOrder()); 
		TreeMap<String, String> students = new TreeMap<String, String>();
		
//		students.put(null, "Kantri Kowshik");
		students.put("20QU1A1251", "Bobbatla Bavana");
		students.put("20QU1A1201", "Danger Navya");
		students.put("20QU1A1224", "Doreman Gowry");
		students.put("20QU1A1244", "Marie Gold Mounika");
		students.put("20QU1A1217", "Bull Bull Bhargavi");
		students.put("20QU1A1224", "Ganguru Gowry");  //Old value replaced by new value
//		students.put(null, "Rockstar Rithwik");
		students.put("20QU1A1299", null);
		students.put("20QU1A1277", null);
		
		System.out.println(students);
		
		students.replace("20QU1A1299", "Mogali Anand Kumar");
		students.replace("20QU1A1277", "Rockstar Rithwik");
		
		System.out.println(students);
		
		System.out.println(students.get("20QU1A1277"));
		System.out.println(students.get("20QU1A1289"));
		
		System.out.println(students.keySet());
		System.out.println(students.values());
		
		System.out.println(students.containsKey("20QU1A1299"));
		System.out.println(students.containsKey("20QU1A1211"));
		
		System.out.println(students.containsValue("Bobbatla Bavana"));
		System.out.println(students.containsValue("Madida Mounika"));
		
		students.remove("20QU1A1251");
		System.out.println(students);
		
		System.out.println(students.size());
		System.out.println(students.isEmpty());
	}

}
