package com.map;
import java.util.LinkedHashMap;
import java.util.Map;
public class GetOrDefaultExample {
	public static void main(String[] args) {
		
		String message = "Kim Namjoon, Kim Soekjin, Min Yoongi, Kim Teahyung, Min Jimin";
		
		char arr[] = message.toCharArray();
		
		LinkedHashMap<Character, Integer> fc = new LinkedHashMap<Character, Integer>();
		
		for(char ch : arr) {
			fc.put(ch, fc.getOrDefault(ch, 0)+1);
		}
		
		for(Map.Entry<Character, Integer> entry : fc.entrySet()) {
			System.out.println(entry.getKey() +" : "+ entry.getValue());
		}
	}

}
