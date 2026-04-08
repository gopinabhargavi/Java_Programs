package com.own;
public class Frog implements Jumpable,Swimable {

	@Override
	public void swim() {
		System.out.println("Frog can swim...");
	}

	@Override
	public void jump() {
		System.out.println("Frog can jump...");
		
	}

}
