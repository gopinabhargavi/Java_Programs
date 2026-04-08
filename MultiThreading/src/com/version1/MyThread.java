package com.version1;
public class MyThread implements Runnable {
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		System.out.println(name +" executed..........");
	}
}
