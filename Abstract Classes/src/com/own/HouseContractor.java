package com.own;

public class HouseContractor extends Contractor {

	@Override
	public void pillars() {
		 System.out.println("Concrete pillars are constructed.");
		
	}

	@Override
	public void walls() {
		 System.out.println("Brick walls are constructed.");
		
	}

}
