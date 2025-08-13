package serializadtiondeserialization;

import java.io.Serializable;

public class Person implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 592567045777580924L;
	String name, surname;
	int age;
	boolean married;
	transient long personID;
	transient Weights weight;
	double personWeight;
	
	
	
	
	//construtor
	public Person(String name, String surname, int age, boolean married, long personID, double weight) {
		super();
		this.name = name;
		this.surname = surname;
		this.age = age;
		this.married = married;
		this.personID = personID;
		
		this.weight = new Weights(weight);
		personWeight = this.weight.weight;
	}
	
	@Override
	public String toString() {
		return "\nName: "+ this.name
				+ "\nSurname: "+ this.surname
				+ "\nAge: "+ this.age
				+ "\nMarried: "+ this.married 
				+ "\nPerson ID: "+ this.personID
				+ "\nWeight: "+ this.personWeight;
	}
	
	

}








