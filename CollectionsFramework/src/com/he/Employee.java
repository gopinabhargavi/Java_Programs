package com.he;
public class Employee {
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
	@Override
	public boolean equals(Object o) {
		if(o == null) {
			return false;
		}else if(this.getClass() != o.getClass()) {
			return false;
		}else {
			Employee obj = (Employee)o;
			if(this.id == obj.id && this.name == obj.name && this.salary == obj.salary) { 
				return true;
			}else {
				return false;
			}
		}
	}
	@Override
	public int hashCode() {
		int hashcode = 17;
		hashcode = hashcode + id * 7;
		hashcode = hashcode +name.hashCode() * 7;
		hashcode = hashcode + (int)salary * 7;
		return id+name.hashCode()+(int)salary;
	}
	
}
