package com.mtech;
public class Student {
	private int id;
	private String name;
	private double ssc;
	private double inter;
	private double btech;
	public Student(int id, String name, double ssc, double inter, double btech) {
		super();
		this.id = id;
		this.name = name;
		this.ssc = ssc;
		this.inter = inter;
		this.btech = btech;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", ssc=" + ssc + ", inter=" + inter + ", btech=" + btech + "]";
	}
	
	
}
