package com.queue;

import java.util.Collections;
import java.util.PriorityQueue;

public class PriorityQueueExample {
	public static void main(String[] args) {
		
//		PriorityQueue<Integer> queue = new PriorityQueue<Integer>();
		
		PriorityQueue<Integer> queue = new PriorityQueue<Integer>(Collections.reverseOrder());
		
		queue.add(89);
		queue.add(14);
		queue.add(-17);
		queue.add(52);
		queue.add(-45);
		queue.add(63);
		
		while(queue.size() > 0) {
			System.out.println(queue.remove());
		}
		
//		wont' work in queuepriority
//		for(int x : queue) {
//			System.out.println(x);
//		}
	}

}
