import java.util.function.Predicate;

public class Test {

	public static void main(String[] args) {

		Predicate<Integer> p1 = i -> i>5;
		Predicate<Integer> p2 = i -> i<15;
		boolean test = p2.or(p1).test(20);
		String message = test ? "Good" : "Bad";
		System.out.println(message);
		
		
		
		
	}

}
