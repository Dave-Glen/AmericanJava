package oopconcept;

public class MainTest {

	public static void main(String[] args) {

		Person person = new Person("David", 80);
		
		System.out.println(person);
		
		person.wakeUp();
		person.showWeight();
		person.eat();
		person.showWeight();
		person.doExercise();
		person.showWeight();
		
		
		//ToString()
		Person person2 = new Person("David", 30, 60, 115000);
		
		System.out.println(person2);
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
