package com.version4;
public class Test {
	public static void main(String[] args) {
		University obj;
		
		obj = new Affiliated();
		obj.infra();
		obj.questionPaper();
		
		obj= new Autonomus();
		obj.infra();
		obj.questionPaper();
		
		University.sfRatio();

	}

}
