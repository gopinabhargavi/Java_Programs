package com.he;
import java.util.HashSet;
public class SetWithEmployee {
	public static void main(String[] args) {
		Employee obj1 = new Employee(134, "Kakarakayala Keerthi", 65000.00);
		Employee obj2 = new Employee(101, "Doreman Gowry", 34000.00);
		Employee obj3 = new Employee(111, "Bull Bull Bhargavi ", 55000.00);
		Employee obj4 = new Employee(122, "Variety Vignesh", 25000.00);
		Employee obj5 = new Employee(134, "Kakarakayala Keerthi", 65000.00);
		Employee obj6 = new Employee(101, "Doreman Gowry", 34000.00);
		Employee obj7 = new Employee(111, "Bull Bull Bhargavi ", 55000.00);
		Employee obj8 = new Employee(122, "Variety Vignesh", 25000.00);
		
		HashSet<Employee> set = new HashSet<Employee>();
		set.add(obj1);
		set.add(obj2);
		set.add(obj3);
		set.add(obj4);
		set.add(obj5);
		set.add(obj6);
		set.add(obj7);
		set.add(obj8);
		
		System.out.println(obj1.equals(obj5));
		
		System.out.println(obj1.hashCode());
		System.out.println(obj5.hashCode());
		
		for(Employee obj : set) {
			System.out.println(obj);
		}
	}
}
