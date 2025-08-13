package packagetest;

import java.util.Scanner;

import packageoperation.*;

//import packageoperationtwo.Sum;

public class MainTest {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		System.out.print("Please enter the first number: ");
		int number1 = input.nextInt();
		System.out.print("Please enter the second number: ");
		int number2 = input.nextInt();
		
		packageoperation.Sum sum = new packageoperation.Sum();
		System.out.println(number1 + " + " + number2 + " = " + sum.sumNumbers(number1, number2));
		
		
		Multiply multi = new Multiply();
		System.out.println(number1 + " * " + number2 + " = " + multi.multiplyNumbers(number1, number2));

		
		
		
		
		input.close();
		
		
		
		
		
		
		
		
		
		
	}

}
