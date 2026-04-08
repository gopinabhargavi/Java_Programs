package com.socket;
import java.util.Scanner;
public class AlaramExample3 {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter Day");
		String day = obj.next().toLowerCase();
		
		switch(day) {
			case "sunday", "saturday" ->
				System.out.println("Hello Keerthi Wakeup at 10 AM");
				
			case "monday","tuesday","wednesday","thursday","friday"->
				System.out.println("Hello Keerthi Wakeup at 4 AM");
				
			default->
				System.out.println("Hello Bashi please enter valid day..");		
		}
	}
}
