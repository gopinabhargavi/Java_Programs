package com.version2;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
public class DeSerialization {
	public static void main(String[] args) {
		try(FileInputStream fis = new FileInputStream("C:\\Files\\ATM.txt");
			ObjectInputStream ois = new ObjectInputStream(fis);
			){
				ATMCard card = (ATMCard)ois.readObject();
				System.out.println(card);
			}catch(FileNotFoundException e) {
				System.out.println(e);
			}catch(IOException e) {
				System.out.println(e);
			}catch(ClassNotFoundException e) {
				System.out.println(e);
			}
	}
}
