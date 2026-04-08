package com.own;
public class Test {
	public static void main(String[] args) {
		Contractor contractor;
		
		contractor = new GlassHouseContractor();
		contractor.basement();
		contractor.pillars();
		contractor.walls();
		contractor.windows();
		System.out.println("-----------");
		
		contractor = new WoodHouseContractor();
		contractor.basement();
		contractor.pillars();
		contractor.walls();
		contractor.windows();
		System.out.println("-------");
		contractor = new HouseContractor();
		contractor.basement();
		contractor.pillars();
		contractor.walls();
		contractor.windows();
	}

}
