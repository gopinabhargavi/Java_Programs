package com.version1;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class OutputStreamExample {
	public static void main(String[] args) {
		try (FileOutputStream fos = new FileOutputStream("C:\\Files\\Jin.txt");
			 DataOutputStream dos = new DataOutputStream(fos);
				){
			String data = "Jin is a good boy\n";
			data = data +"Jin likes to play with jk\n";
			data = data +"Jin from South Korea.";
			dos.writeBytes(data);
		}
		catch(FileNotFoundException e) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}
	}
}
