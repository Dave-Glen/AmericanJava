package staticexample;

import static staticexample.Employee.*;
import static java.lang.Math.*;
import static java.lang.System.out;



/*
import static java.lang.Math.min;
import static java.lang.Math.pow;


import static staticexample.Employee.showSalary;
import static staticexample.Employee.increase;
import static staticexample.Employee.currentSalary;
 */

public class Test {

	public static void main(String[] args) {

		/*
		Car.speedUp(60);
		Car.speedUp(160);
		Car.speedDown(50);
		Car.stop();


		Car objCar = new Car();
		objCar.speedUp(40);
		 */

		//Static import
		showSalary(currentSalary);
		increase(500);


		//Math class
		out.println(	pow(3,2));
		out.println(min(20,30));



	










	}

}
