package javaioexamples;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

public class ReaderExample {

	public static void main(String[] args) throws IOException, InterruptedException {

	Reader reader = new FileReader("test.text");
	System.out.println("Reading data...");
	
	int characterRead;
	
	if (reader.ready()) {
		
			
		do {
			characterRead = reader.read();
			
			if(characterRead != -1) {
				
				System.out.print((char)characterRead);
				Thread.sleep(300L);
				
			}
			
		}while(characterRead != -1);
		
	}
	
		System.out.println();
		System.out.println("Reading completed.");
		
		reader.close();
		
		
	}

}

























