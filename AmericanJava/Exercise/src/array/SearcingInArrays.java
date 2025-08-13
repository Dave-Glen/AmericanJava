package array;

import java.util.Arrays;

public class SearcingInArrays {

	public static void main(String[] args) {

		
		System.out.println();
		System.out.println();
		System.out.println();
		int[] numbers = {0,12,4,16,18,10};
		int indexOfEight = Arrays.binarySearch(numbers, 8);
		System.out.println("index of eight: "+ indexOfEight);

		System.out.println();
		System.out.println();
		System.out.println();

		int indexOfSeven = Arrays.binarySearch(numbers, 7);
		System.out.println("index of seven: "+ indexOfSeven);

		System.out.println();
		System.out.println();
		System.out.println();

		Arrays.sort(numbers);
		int indexOfFour = Arrays.binarySearch(numbers, 4);
		System.out.println("index of 4: "+ indexOfFour);
		
		
		String[] animal = {"Cat","Cow","Dog","Elephant","Lion","Monkey"};
		int indexOfDog = Arrays.binarySearch(animal, "Dog");
		System.out.println("index of Dog: "+ indexOfDog);
		
		int indexOfAnt = Arrays.binarySearch(animal, "Ant");
		System.out.println("index of Ant: "+ indexOfAnt);
		
		
		

	}

}
