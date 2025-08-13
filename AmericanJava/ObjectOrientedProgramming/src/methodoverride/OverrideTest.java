package methodoverride;

public class OverrideTest {

	public static void main(String[] args) {
		
		

		//creating a vehicle object.
		Vehicle vehicle = new Vehicle()	;
		vehicle.start();
		vehicle.accelerate(80);
		vehicle.stop();
		
		
		//creating a car object
		Car car = new Car();
		car.start();
		car.accelerate(100);
		car.stop();
		
		
	}

}
