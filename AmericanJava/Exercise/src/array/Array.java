package array;

import java.util.Arrays;

public class Array {

	public static void main(String[] args) {

//		Declaration, Instantiate, and Initialize operation		
//		int[] numberArray = new int[5];
		
		
		//Declaration
		int[] numberArray;
		
		//Initiation and Initialization
		numberArray = new int[5];
		
		numberArray[0]=5;
		//numberArray[1]=-4;
		numberArray[2]=7;
		numberArray[3]=2;
		numberArray[4]=-3;
		//numberArray[5]=10;
		
		int result = numberArray[0] + numberArray[1]+numberArray[2]+numberArray[3]+numberArray[4];
		System.out.println("Result: "+ result);
		System.out.println("numberArray = "+ Arrays.toString(numberArray));
		System.out.println("Length of the array: "+ numberArray.length);
		
		int[] numberArray2= {5, -4, 7, -3, 2};
		System.out.println("before altering = "+ Arrays.toString(numberArray2));
		numberArray2[3]=8;
		System.out.println("after altering = "+ Arrays.toString(numberArray2));

		int ages[]= new int[] {15, (int) 16.5, 17};
		System.out.println("ages = " + Arrays.toString(ages));
		
		Object[] mixedArrayObjects = {3, 3.5, 5.8f, "Cat", 'h', false};
		System.out.println("mixedArray = "+ Arrays.toString(mixedArrayObjects));
		
		
		
		
		
		
	}

}
