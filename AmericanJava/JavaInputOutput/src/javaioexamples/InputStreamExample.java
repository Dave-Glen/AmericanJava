package javaioexamples;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class InputStreamExample {

	public static void main(String[] args) {		
		
		try {
			InputStream inputStream = new FileInputStream("example.txt");
			
			int length = inputStream.available();
			System.out.println("Length: "+ length);
			
			System.out.print("Reading data...");
			
			int eachCharAsDecimal = inputStream.read();
						
			System.out.println();
			System.out.println("Reading completed");
			
			inputStream.close();
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}


























