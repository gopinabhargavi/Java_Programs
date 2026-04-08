package com.version2;
public class Test {
	public static void main(String[] args) {
		
		FoodOrder order;
		
		User bhargavi = new User();
		order = new Swiggy();
		bhargavi.getFood(order);
		
		User saradha = new User();
		order = new Zomato();
		saradha.getFood(order);

		User bhaskar = new User();
		order= new KFC();
		bhaskar.getFood(order);
	}

}
