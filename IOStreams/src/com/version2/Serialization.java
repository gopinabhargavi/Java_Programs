package com.version2;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
public class Serialization {
	public static void main(String[] args) {
		
		try(FileOutputStream fos = new FileOutputStream("C:\\Files\\ATM.txt");
			ObjectOutputStream oos = new ObjectOutputStream(fos);
				){
			ATMCard card = new ATMCard("7809256789897", "03/35", 143, 4200);
			oos.writeObject(card);
		}catch(FileNotFoundException e) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}
	}
}
