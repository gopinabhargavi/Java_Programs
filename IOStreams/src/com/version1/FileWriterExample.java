package com.version1;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class FileWriterExample {
	public static void main(String[] args) {
		try (FileWriter writer = new FileWriter("C:\\Files\\Jk.txt");){
			String data = "JK is a good boy\n";
			data = data +"Jk likes to cook\n";
			data = data +"Jk from Korea.";
			writer.write(data);
		}
		catch(FileNotFoundException e) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}
	}
}
