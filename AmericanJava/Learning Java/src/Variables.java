import java.util.function.BooleanSupplier;

public class Variables {

	public static void main(String[] args) {
		int i = 1;
		System.out.println(i);
		int j;
		j = 2;
		System.out.println(j);
		System.out.println(i+j);
		long myVariable = 17;
		long anotherVariable = 3000000000L;
		double  myDouble = 17.3;
		float myFloat = 17.3F;
		//		var someOther = 17;
		//		someOther= 14.2; 
		int first = 50;
		int second = 100;
		int third = first;
		first = 65;

		System.out.println("first " + first);
		System.out.println("Second " + second);
		System.out.println("third " + third);

		int expect2 = second / third;
		System.out.println("100 devided by 50 is " + expect2);

		double expect3 = (double)second / first;
		System.out.println("100 devided by 65 is " + expect3);

		System.out.println(first + 1);
		System.out.println(first - 1);
		System.out.println(first + 7);

		int myAge = 21;
		myAge++;
		System.out.println(myAge);
		System.out.println(--myAge);
		System.out.println(myAge);

		myAge += 5;
		System.out.println(myAge);

		myAge -= 1;
		System.out.println(myAge);

		int result = 26 / 7;
		System.out.println(result);

		int modulus = 26 % 7; 
		System.out.println(modulus);

		//nxt 12. Boolean char array 

		boolean younger = false;
		
		char fistName='D';
		
		int[] myArray = {1, 2, 3, 4, 5};
		System.out.println(myArray[0]);
		myArray[3] = 17;
		System.out.println(myArray[3]);
		
		//CHAPTER 5
		
		





	}




}
