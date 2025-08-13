package loop;

import java.util.Random;
import java.util.Scanner;

public class InfiniteLoop {

	public static void main(String[] args) {
		
		/*
		final boolean isChecked = true;
		
		while (isChecked) {
			System.out.println("David Cowsar is MAKING MONEY!!!!!!!!!!!!");
		}
		
		int a = 5;
	*/
		
		//Number Guessing App
		Random random = new Random();
		int generatedNumber = random.nextInt(101);
		Scanner scanner = new Scanner(System.in);
		System.out.println("Please enter a number between 0 and 100");
		while (true) {
			int userInput=scanner.nextInt();
			
			if (userInput>generatedNumber) {
				System.out.println("Decrease your guess.");
			}else if (userInput<generatedNumber) {
				System.out.println("Increase your guess.");
			}else {
				System.out.println("!!!! Congratulations !!!!");
				break;
			}
		}
		
		scanner.close();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}


}
