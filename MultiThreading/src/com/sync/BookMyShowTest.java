package com.sync;
public class BookMyShowTest {
	public static void main(String[] args) {
		BookMyShow obj = new BookMyShow(1);
		
		Thread t1 =new Thread(obj, "Bull Bull Bashi");
		Thread t2 =new Thread(obj, "Variety Vignesh");
		Thread t3 =new Thread(obj, "Neha Pandey");
		
		t1.start();
		t2.start();
		t3.start();

	}

}
