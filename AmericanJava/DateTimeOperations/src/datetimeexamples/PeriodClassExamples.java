package datetimeexamples;

import java.time.LocalDate;
import java.time.Period;

public class PeriodClassExamples {

	public static void main(String[] args) {
		
		Period period = Period.of(2025, 6, 30);
		System.out.println("period: "+ period);
		
		LocalDate date = LocalDate.now();
		System.out.println("Current date: "+ date);

	}

}
