package com.version5;
import java.util.ArrayList;
import java.util.List;
public class Test {
	public static void main(String[] args) {
		List<Employee> empList = new ArrayList<Employee>();
		
		empList.add(new Employee(444, "Keerthi", "Female", "Java", 75000.00, "Assam"));
		empList.add(new Employee(515, "Bashi", "Male", "Python", 35000.00, "Bihar"));
		empList.add(new Employee(333, "Pandey", "Female", "Java", 65000.00, "Hyderabad"));
		empList.add(new Employee(414, "Bhagyamma", "Female", "Python", 55000.00, "Assam"));
		empList.add(new Employee(666, "Gowry", "Female", "DSA", 95000.00, "Chennai"));
		empList.add(new Employee(111, "Babblu", "Male", "Java", 37000.00, "Bihar"));
		empList.add(new Employee(222, "Hari", "Male", "DSA", 85000.00, "Chennai"));
		empList.add(new Employee(119, "Anjum", "Female", "Python", 67000.00, "Hyderabad"));
		empList.add(new Employee(555, "Anand", "Male", "DSA", 97000.00, "Bihar"));
		empList.add(new Employee(777, "Pallavi", "Male", "Java", 47000.00, "Assam"));
		empList.add(new Employee(888, "Akbar", "Male", "DSA", 69000.00, "Chennai"));
		
		System.out.println("Male employees from Bihar: ");
		empList.stream()
		.filter(emp -> emp.getGender().equals("Male"))
		.filter(emp -> emp.getLocation().equals("Bihar"))
		.forEach(emp -> System.out.println(emp));
		
		System.out.println("Female employees from Assam: ");
		empList.stream()
		.filter(emp -> emp.getGender().equals("Female"))
		.filter(emp -> emp.getLocation().equals("Assam"))
		.forEach(emp -> System.out.println(emp));
		
		System.out.println("Female employees with salary >= 50000.00: ");
		empList.stream()
		.filter(emp -> emp.getGender().equals("Female"))
		.filter(emp -> emp.getSalary() >= 50000.00)
		.forEach(emp -> System.out.println(emp));
		
		System.out.println("Male employees with salary <=50000.00: ");
		empList.stream()
		.filter(emp -> emp.getGender().equals("Male"))
		.filter(emp -> emp.getSalary() <= 50000.00)
		.forEach(emp -> System.out.println(emp));
		
		System.out.println("Display  employees in Ascending order of their salaries: ");
		empList.stream()
			   .sorted(new SalComprator())
		       .forEach(emp -> System.out.println(emp));
		
		System.out.println("Display  employees in Ascending order of their ids: ");
	}  

}
