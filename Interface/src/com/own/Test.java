package com.own;
public class Test {
	public static void main(String[] args) {
		
		Walkable obj = new Human();
		Jumpable obj1 = new Human();
		Swimable obj2 = new Human();
		
		obj.walk();
		obj1.jump();
		obj2.swim();
		
		System.out.println("------------------");
		
		Walkable obj3 = new Parrot();
		Flyable obj4 = new Parrot();
		
		obj3.walk();
		obj4.fly();
		
		System.out.println("------------------");
		
		Jumpable obj5 = new Frog();
		Swimable obj6 = new Frog();
		
		obj5.jump();
		obj6.swim();
		
	}

}
