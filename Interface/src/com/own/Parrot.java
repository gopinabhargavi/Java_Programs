package com.own;
public class Parrot implements Flyable, Walkable {

	@Override
	public void walk() {
		System.out.println("Parrots can walk.......");
	}

	@Override
	public void fly() {
		System.out.println("Parrots can fly.......");	
	}
	
}
