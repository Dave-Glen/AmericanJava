package serializadtiondeserialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class TestSerialization {

	public static void main(String[] args) throws IOException {
		
		ArrayList<Person> personList = new ArrayList<Person>();
		
		personList.add(new Person("Dave", "Smith", 20, false, 1, 80.4));
		personList.add(new Person("Michell", "Urban", 22, false, 2, 55.6));
		personList.add(new Person("Mike", "Malloney", 35, true, 3, 78.6));
		personList.add(new Person("Tina", "Turner", 37, true, 4, 120.0));
		
		FileOutputStream fileOut = new FileOutputStream("persom.txt");
		ObjectOutputStream out = new ObjectOutputStream(fileOut);
		out.writeObject(personList);
		
		out.close();
		fileOut.close();
		
		System.out.println("Object has been serialized.");

	}

}






























