package operator;

public class OperatorPresedence {

	public static void main(String[] args) {
		
		int result = 5+4*4;
		System.out.println("Result: "+ result);
		
		result = (5+2)*4;
		System.out.println("Result: "+ result);
		
		int x = 8, y = 4, z=2, sum=0;
		sum= x + --y + --z;
		System.out.println("Result: "+ sum);
		
		int x3= 2+5/2%7*4-2;
		System.out.println(x3);
		
		System.out.print(11/2 );
		System.out.print(11/2.0 );
		System.out.print(11%2 );
		System.out.print(11%2.0 );
		
	}

}
