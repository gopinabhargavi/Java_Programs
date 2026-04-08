package com.btech;
public class Student {
	private int id;
	private String name;
	private double ssc;
	private double inter;
	public Student(int id, String name, double ssc, double inter) {
		super();
		this.id = id;
		this.name = name;
		this.ssc = ssc;
		this.inter = inter;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", ssc=" + ssc + ", inter=" + inter + "]";
	}
	
	
}
