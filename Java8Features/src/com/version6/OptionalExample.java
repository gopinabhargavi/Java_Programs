package com.version6;

import java.util.Optional;

public class OptionalExample {
	public static void main(String[] args) {
		
		String names[] = {"Bhagyamma", null, "Pandey", null, "Sree Vidhya TL", null,
						  "Bobbatla Bhavana", "Doreman Gowry", null, "Andrew Akash",
						   null, "Dhasing Divya", null, "Anjum Prajapathi", null};
		 
//		for(String name : names) {
//			if(name!= null) {
//				System.out.println(name.toUpperCase());
//			}else {
//				System.out.println("Null value found");
//			}
//		}
		
//		for(String name : names) {
//			try{
//				System.out.println(name.toUpperCase());
//			}catch(NullPointerException e){
//				System.out.println("Null value found");
//			}
//		}-

//		for(String name : names) {
//			Optional<String> optional = Optional.ofNullable(name);
//			optional.ifPresent(v -> System.out.println(v.toUpperCase()));
//		}
		
		for(String name : names) {
			Optional<String> optional = Optional.ofNullable(name);
			optional.ifPresentOrElse(v -> System.out.println(v.toUpperCase()), () -> System.out.println("Null value found"));
		}
	}

}
