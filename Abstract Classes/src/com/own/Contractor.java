package com.own;
public abstract class Contractor {
	public final void buildhouse() {
		basement();
		pillars();
		walls();
		windows();
		System.out.println("construction completed");
	}
	public void basement() {
		System.out.println("basement is constructed...");
	}
	
	public abstract void pillars();
	public abstract void walls();
	
	public void windows() {
		System.out.println("windows are fitted..");
	}
}
