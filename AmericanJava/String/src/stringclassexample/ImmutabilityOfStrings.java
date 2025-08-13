package stringclassexample;

public class ImmutabilityOfStrings {
	
	public static void pr(String s) {
		System.out.println(s);
	}
	
	public static void pr2(int i) {
		System.out.println(i);
	}

	public static void main(String[] args) {
		
		
	int age = 20;
	age++;
	System.out.println(age);
	//pr1(age);
	pr2(age);
	
	String message = "Hello";
	message = message.concat(" World");
	pr(message);
	
	String s = "android";
	String s2 = s.toUpperCase();
	pr(s);
	pr(s2);
	
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
