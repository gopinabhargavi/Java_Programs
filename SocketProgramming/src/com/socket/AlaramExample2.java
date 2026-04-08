package com.socket;
import java.util.Scanner;
public class AlaramExample2 {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter Day");
		String day = obj.next().toLowerCase();
		
		switch(day) {
			case "sunday", "saturday":
				System.out.println("Hello Keerthi Wakeup at 10 AM");
				break;
			case "monday","tuesday","wednesday","thursday","friday":
				System.out.println("Hello Keerthi Wakeup at 4 AM");
				break;
			default:
				System.out.println("Hello Bashi please enter valid day..");		
		}
	}
}
