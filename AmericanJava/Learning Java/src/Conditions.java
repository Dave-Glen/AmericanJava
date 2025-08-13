
public class Conditions {

	public static void main(String[] args) {

		int score = 0;

		if (score > 50) {
			System.out.println("Well done -  you passed");
		}

		else if (score == 100) {
			System.out.println("I´m not sure you passed");
		}

		else {
			System.out.println("Sorry - you failed");
		}


		switch (score) {
		case 0:
			System.out.println("Did you take the test?");
			break;
		case 100:
			System.out.println("You got top marks!!!");
			break;
		default:
			System.out.println("Nothing special.");
			break;
		}


		score = 10;

		// if score > 50 and score is divisible by 10 
		if (score > 50 && score % 10 == 0) {
			System.out.println("You passed with a score ending in a zero!");

		}
		else {
			System.out.println("You failed!!!!");
		}


	}

}
