package javaioexamples;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.util.Scanner;
import java.io.Writer;

public class CopyingAFile {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Please enter a file name: ");
		String newFileName = scanner.nextLine();
		
		try {
			Reader reader = new FileReader("C:\\Users\\dave\\.eclipse\\org.eclipse.oomph.setup.installer\\installRoot.txt");
			Writer writer = new FileWriter("C:\\Users\\dave\\.eclipse\\org.eclipse.oomph.setup.installer\\" + newFileName + ".txt");
			
			if (reader.ready()) {
				
				System.out.println("Data is reading...");
				
				int characterRead;
				
				do {
					
					characterRead = reader.read();
					
					if (characterRead != -1) {
						
						writer.write(characterRead);
						
					}
					
				} while (characterRead != -1);
				
				System.out.println("The file copied. ");
			}
			
			reader.close();
			writer.close();
			scanner.close();
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

}
