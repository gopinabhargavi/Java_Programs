package com.version1;
@FunctionalInterface
public interface Functional {
	void show();
	//void print(); -->gives error
	
	default void ok() {
		
	}
	static void go() {
		
	}

}
