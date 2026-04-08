package com.own;

import java.util.Scanner;

public class KilometerToMiles {

	public static void main(String[] args) {

		Scanner obj = new Scanner(System.in);
		System.out.println("enter a value in kilo");
		double kmph = obj.nextDouble();
		
		System.out.println("enter a value in miles");
		double mph = obj.nextDouble();
		
		System.out.println("kilos into miles "+KiloToMiles.kmphTOmph(kmph));
		System.out.println(KiloToMiles.mphTOkmph(mph));

	}

}
