package com.iterator;
import java.util.ListIterator;
import java.util.List;
public class ListIteratorExample {
	public static void main(String[] args) {
		
		List<Integer> list = List.of(10, 20, 30,40, 50);
		
		ListIterator<Integer> it = list.listIterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		System.out.println("========");
		
		while(it.hasPrevious()) {
			System.out.println(it.previous());
		}

	}

}
