package stringclassexample;

import javax.net.ssl.SSLContext;

public class EqualityOfStrings {

	public static void pr(boolean b) {
		System.out.println(b);
	}

	public static void pr1(String s) {
		System.out.println(s);
	}

	public static void pr2(int f) {
		System.out.println(f);
	}

	public static void main(String[] args) {

		
		/*
		pr1("Start at 80. Equality of strings. min. 12:00");
		
		//== equals()
		
		String s1 = new String("Hello developer");
		String s2 = new String("hello developer");
		String s3 = "Hello developer";
		String s4 = "Hello developer";
		String s5 = "Hello" + " developer";
		int f = 5;
		
		pr1("*****************************************");
		pr(s1 == s2 );
		pr(s1 == s3 );
		pr(s1 == s4 );
		pr(s1 == s5 );
		pr(s2 == s3 );
		pr(s2 == s4 );
		pr(s2 == s5 );
		pr(s3 == s4 );
		pr(s3 == s5 );
		pr(s4 == s5 );
		pr2(f);
		
		//pr1("Start at 80. Equality of strings. min. 12:00");
		
		pr1("ID of s1 : "+System.identityHashCode(s1 ));
		System.out.println("ID of s2 : "+System.identityHashCode(s2 ));
		System.out.println("ID of s2 : "+System.identityHashCode(s2 ));
		System.out.println("ID of s2 : "+System.identityHashCode(s2 ));
		System.out.println("ID of s2 : "+System.identityHashCode(s2 ));
		System.out.println("ID of s2 : "+System.identityHashCode(s2 ));
		System.out.println("ID of s3 : "+System.identityHashCode(s3 ));
		System.out.println("ID of s4 : "+System.identityHashCode(s4 ));
		System.out.println("ID of s5 : "+System.identityHashCode(s5));
		
		
		// equals()
		
		
		pr1("*******************equals()**********************");
		pr(s1.equals(s2));
		pr(s1.equals(s3));
		pr(s1.equals(s4));
		pr(s1.equals(s5));
		pr(s2.equals(s3));
		pr(s2.equals(s4));
		pr(s2.equals(s5));
		pr(s3.equals(s4));
		pr(s3.equals(s5));
		pr(s4.equals(s5));
		
		
		
		Integer age1 = 20;
		int age2 = 20;
		
		pr(age1==age2);
		pr(age1.equals(age2));
		
		*/
		
		// arrays
		
		String[] animals1 = new String[] {"Dog", "Cat", "Cow"}; 
		String[] animals2 = {"Dog", "Cat", "Cow"}; 
		String[] animals3 = new String[3];
		animals3[0]="Dog";
		animals3[1]="Cat";
		animals3[2]="Cow";
		String[] animals4 = animals1;
		
		pr(animals1==animals2);
		pr(animals1==animals3);
		pr(animals1==animals4);
		pr(animals2==animals3);
		pr(animals2==animals4);
		pr(animals3==animals4);
		
		
		
		pr1("*******************equals()**********************");
		
		
		pr(animals1==animals2);		
		
		
		
		pr1("Next 80. Immutability of Strings");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
