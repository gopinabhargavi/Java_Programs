package com.comparator;
import java.util.TreeSet;
public class TreeSetWithEmployee {
	public static void main(String[] args) {
		Employee obj1 = new Employee(134, "Kakarakayala Keerthi", 65000.00);
		Employee obj2 = new Employee(101, "Doreman Gowry", 34000.00);
		Employee obj3 = new Employee(111, "Bull Bull Bhargavi ", 55000.00);
		Employee obj4 = new Employee(122, "Variety Vignesh", 25000.00);
		
//		TreeSet<Employee> set = new TreeSet<Employee>(new IDComparator());
//		TreeSet<Employee> set = new TreeSet<Employee>(new SalaryComparator());
		TreeSet<Employee> set = new TreeSet<Employee>(new NameComparator());
		set.add(obj1);
		set.add(obj2);
		set.add(obj3);
		set.add(obj4);
		
		for(Employee obj : set) {
			System.out.println(obj);
		}
	}
}
