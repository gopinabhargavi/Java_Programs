package com.interthread;
public class Producer extends Thread{
	private CubbyHole cb;
	public Producer(CubbyHole cb) {
		super();
		this.cb = cb;
	}
	public void run() {
		for(int i = 1; i <= 10; i++) {
			System.out.println("Producer inserted item "+i);
			cb.put(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
}
