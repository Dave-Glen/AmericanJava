package stringclassexample;

import java.util.Arrays;

public class UsefulMethodsOfString {
	
	public static void pr(String s) {
		System.out.println(s);
	}

	public static void main(String[] args) {
		
		String s1 = "Java Developers";
		String s2 = "Hello";
		String s3 = "hello";
		
		//charAt()
		System.out.println(s1.charAt(0));
		System.out.println(s1.charAt(4));
		System.out.println(s1.charAt(2));
		System.out.println(s1.charAt(9));
		System.out.println(s1.indexOf("lop"));
		System.out.println(s1.indexOf("lop", 12));
		
		//Substring()
		System.out.println(s1.substring(5));
		System.out.println(s1.substring(5, 12));
		
		//equalsIgnoreCase()
		System.out.println(s2.equalsIgnoreCase(s3));
		
		//startsWith()
		System.out.println(s2.startsWith("h".toUpperCase()));
		
		//endsWith()
		System.out.println(s1.endsWith("ers"));
		
		//contains()
		System.out.println(s1.contains("op"));
		System.out.println(s1.contains("J".toLowerCase()));
		
		//replace()
		System.out.println(s1.replace(' ', '-'));
		
		//trim()
		System.out.println("  Hello Java World  ");
		System.out.println("  Hello Java World  ".trim());
		
		
		
		
		
		
		/*
		String str1 = "hello java developers";
		String str2 = "java is fun";
		String[] str3;
		
		pr("str1: " + str1);
		pr("Length of str1: " + str1.length());
		pr("The first character of str1: " + str1.charAt(0));
		pr("Is str1 empty? " + str1.isEmpty());
		pr("Substring: " + str1.substring(6));
		pr("str1 is equal to str2?" + str1.equals(str2));
		pr("str1 + str2: " + str1.concat(" "+ str2));
		pr("str1 in uppercase: " + str1.toUpperCase());
		pr("Replace l with L: " + str1.replace('l', 'L'));
		str3 = str1.split(" ");
		pr("str3: " + Arrays.toString(str3));
		*/
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
