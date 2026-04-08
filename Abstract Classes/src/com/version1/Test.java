package com.version1;
public class Test {
	public static void main(String[] args) {
		User bhargavi = new User();
		Swiggy swiggy = new Swiggy();
		bhargavi.getFood(swiggy);
		
		User saradha = new User();
		Zomato zomato = new Zomato();
		saradha.getFood(zomato);

		User bhaskar = new User();
		KFC kfc= new KFC();
		bhaskar.getFood(kfc);
	}

}
