package com.map;
import java.util.HashMap;
import java.util.Map;
public class HashMapExample2 {
	public static void main(String[] args) {
		HashMap<String, String> students = new HashMap<String, String>();
		
		students.put(null, "Kantri Kowshik");
		students.put("20QU1A1251", "Bobbatla Bavana");
		students.put("20QU1A1277", "Danger Navya");
		students.put("20QU1A1224", "Doreman Gowry");
		students.put("20QU1A1244", "Marie Gold Mounika");
		students.put("20QU1A1217", "Bull Bull Bhargavi");
		students.put("20QU1A1224", "Ganguru Gowry");  //Old value replaced by new value
		students.put(null, "Rockstar Rithwik");
		students.put("20QU1A1299", null);
		students.put("20QU1A1277", null);
		
		students.replace("20QU1A1299", "Mogali Anand Kumar");
		students.replace("20QU1A1277", "Rockstar Rithwik");
		
		System.out.println(students);
		
		for(Map.Entry<String, String> entry : students.entrySet()) {
			System.out.println(entry.getKey() +" : "+ entry.getValue());
		}
	
	}

}
