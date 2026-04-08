package com.socket;
import java.util.Scanner;
public class AlaramExample4 {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter Day");
		String day = obj.next().toLowerCase();
		
		String result ="";
		
		switch(day) {
			case "sunday", "saturday" ->
				result = "Hello Keerthi Wakeup at 10 AM";
				
			case "monday","tuesday","wednesday","thursday","friday"->
				result = "Hello Keerthi Wakeup at 4 AM";
				
			default->
				result = "Hello Bashi please enter valid day..";		
		}
		System.out.println(result.toUpperCase());
	}
}
