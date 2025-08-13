package lambdaexpression;

public class MainTest {

	public static void main(String[] args) {
/*
		//Anonymous Class
		Animals animal = new Animals() {

			@Override
			public void show(String animal, int speed) {
				
				System.out.println("A "+ animal+ " can reach speeds of "+ speed + " kilometers per hour.");
				
			}
			
		};
		animal.show("Cheetah", 90);
*/		
		//Lambda Expression
		Animals animal = (an, sp) -> {
			
			System.out.println("A "+ an+ " can reach speeds of "+ sp + " kilometers per hour.");

			
		};
		
		animal.show("Cheetah", 90);

		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
