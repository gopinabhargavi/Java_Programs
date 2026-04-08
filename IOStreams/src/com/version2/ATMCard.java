package com.version2;
import java.io.Serializable;
public class ATMCard implements Serializable{
	private String number;
	private String exp;
	private int cvv;
    transient private int pin;
	public ATMCard(String number, String exp, int cvv, int pin) {
		super();
		this.number = number;
		this.exp = exp;
		this.cvv = cvv;
		this.pin = pin;
	}
	@Override
	public String toString() {
		return "ATMCard [number=" + number + ", exp=" + exp + ", cvv=" + cvv + ", pin=" + pin + "]";
	}
	
}
