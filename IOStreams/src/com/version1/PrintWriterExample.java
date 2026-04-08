package com.version1;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
public class PrintWriterExample {
	public static void main(String[] args) {
		try (PrintWriter writer = new PrintWriter("C:\\Files\\RM.txt");){
			String data = "Rm is a good boy\n";
			data = data +"Rm is a leader for bts group\n";
			data = data +"Rm from South Korea.";
			writer.write(data);
		}
		catch(FileNotFoundException e) {
			System.out.println(e);
		}catch(IOException e) {
			System.out.println(e);
		}
	}
}
