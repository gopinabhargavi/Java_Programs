package com.version1;
public class ThreadTest {
	public static void main(String[] args) {
		MyThread obj = new MyThread();
		Thread t1 = new Thread(obj, "Jimin");
		Thread t2 = new Thread(obj, "JK");
		Thread t3 = new Thread(obj, "V");
		
		t1.start();
		t2.start();
		t3.start();

	}

}
