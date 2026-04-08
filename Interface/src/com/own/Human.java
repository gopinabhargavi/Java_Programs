package com.own;
public class Human implements Walkable,Jumpable,Swimable {
	@Override
	public void swim() {
		System.out.println("Human can Swim.....");
	}

	@Override
	public void jump() {
		System.out.println("Human can Jump.....");		
	}

	@Override
	public void walk() {
		System.out.println("Human can walk......");		
	}

}
