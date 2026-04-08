package com.version1;
public class User {
	public void getFood(Swiggy obj) {
		obj.swiggyOrder();
	}

	public void getFood(Zomato zomato) {
		zomato.zomatoOrder();		
	}

	public void getFood(KFC kfc) {
		kfc.kfcOrder();	
	}

}
