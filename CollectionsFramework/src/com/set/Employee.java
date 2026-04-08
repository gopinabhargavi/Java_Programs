package com.set;
public class Employee implements Comparable<Employee> {
	private int id;
	private String name;
	private double salary;
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
//	@Override
//	public int compareTo(Employee o) {
//		if(this.salary > o.salary) {
//			return 1;
//		}else if(this.salary < o.salary) {
//			return -1;
//		}else {
//			return 0;
//		}
//	}
	@Override
	public int compareTo(Employee o) {
		if(this.id > o.id) {
			return 1;
		}else if(this.id < o.id) {
			return -1;
		}else {
			return 0;
		}
	}
}
