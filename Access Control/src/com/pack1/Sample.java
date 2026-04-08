package com.pack1;
public class Sample {
	private void show() {
		System.out.println("show");
	}
	void print() {
//show(); accessible
		System.out.println("print");
	}
	protected void clear() {
		System.out.println("clear");
	}
	public void ok() {
		System.out.println("ok");
	}
}
