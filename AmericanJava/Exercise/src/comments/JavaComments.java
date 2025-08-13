package comments;

public class JavaComments {

	/*
	 * This is  a 
	 * multi-line comment
	 * in Java. 
	 * Using (/* > enter)
	 */
	
	
	
	/** This is a Doc (Documentation) comment created by (/** > enter)
	 * 
	 *This is used to define the method or the class
	 * 
	 * @param args
	 */
	public static void main(String[] args) {

		//Prints Hello Java Developer
		//this is a single line comment

//		System.out.println("Hello Java Developer"); Comment using Ctrl+7

		System.out.println("Hello Java Developer");

		/*
		int x = 4;
		int y = 3;
		int z = 0;
		
		System.out.println(z);
		*/
		
		doMultiplication(0, 0);
		
	}
	
	//This is a method that multiplies two values given
	//then returns the result of the multiplication.
	//The following is how a Documentation comment is done.
	
	/**
	 * With this, the parameters of the method, x, y, and the return statement
	 *  were created automatically.
	 *  
	 * This methods multiplies two integer values
	 * @param x : is the first parameter
	 * @param y : is the second parameter
	 * @return : this method returns the multiplication of the x and y values. 
	 * 		
	 */
	
	public static int doMultiplication(int x, int y) {
		
		return x*y;
		
	}
	
}
