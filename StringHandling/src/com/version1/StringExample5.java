package com.version1;
public class StringExample5 {
	public static void main(String[] args) {
		String name1 ="Danger Navya"; //String Literal
		String name2 ="Danger Navya"; //String Literal
		
		String name3 = new String("Variety Keerthi"); //String Object
		String name4 = new String("Variety Keerthi"); //String Object
		
		System.out.println(name1.equals(name2)); //content check
		System.out.println(name1 == name2); // memory-->but here it stores in same memory(String Constant Pool)
		
		System.out.println(name3.equals(name4)); //content check
		System.out.println(name3 == name4);  // memory--->stores in different location(heap memory)

	}

}
