package stringclassexample;

public class StringExample {
	
	public static void print(String s) {
		System.out.println(s);
	}

	public static void main(String[] args) {
		
		//string literal
		String lit1 = "Hello";
		String lit2 = "World";
		
		System.out.println(lit1);
		print(lit2);
		
		//String Object
		String ob1 = new String("Hellosss");
		String ob2 = new String("Worldssss");
		
		print(ob1);
		print(ob2);
		
		//concatenate
		print(lit1 + " "+lit2);
		print(ob1+" "+ob2);
		
		String num1="3";
		String num2="4";
		print(num1+num2);
		
		
		
		int n1=3;
		int n2=4;
		System.out.println(n1+n2);
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
