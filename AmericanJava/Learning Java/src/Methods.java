
public class Methods {

	public static void main(String[] args) {
		for(String arg : args) {
			System.out.println(arg);
		}
		int result = addTwoNumbers(7, 16);
		System.out.println("The result was: "+ result);
	}
	
	
	public static int whoIsOlder(int age1, int age2) {
		if (age1 > age2) {
			return age1;
		}
		return age2;
	}
	
	public static boolean longerThan5(String word) {
//		if (word.length() >= 6 ) {
//			return true;
//		}
//		return false;
		
//		return word.length() >= 6 ? true : false;
		
		return word.length() >= 6;
		
	}
	
	
	
	
	
	
	
	
	public static int addTwoNumbers(int number1, int number2){
		System.out.println(number1 + number2);
		printName();
		return number1 + number2;
		//if (number1 == 0)
	}
	
	public static void printName() {
		System.out.println("My name is Dave.");
	}
	

}
