package com.socket;
import java.util.Scanner;
public class AlaramExample6 {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter Day");
		String day = obj.next().toLowerCase();
		
		String result ="";
		
		result = switch(day) {
			case "sunday", "saturday":yield
				"Hello Keerthi Wakeup at 10 AM";
				
			case "monday","tuesday","wednesday","thursday","friday" :yield
				"Hello Keerthi Wakeup at 4 AM";
				
			default :yield
				"Hello Bashi please enter valid day..";		
		};
		System.out.println(result.toUpperCase());
	}
}
