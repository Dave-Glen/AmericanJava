package boxing;

public class AutoBoxingUnBoxing {

	public static void main(String[] args) {
		
		Double db = 12.8; //autoboxing of double
		double d = db; //autounboxing of double
		System.out.println(db + " "+d);
		
		Integer in = 5; 
		int i = in;
		System.out.println(in + " "+ i);
		
		Character ch = 'b';
		char c = ch;
		System.out.println(ch + " " + c);
		
		Double d1 = 7.0;
		double d2 = d1;
				System.err.println(d2);

	}

}
