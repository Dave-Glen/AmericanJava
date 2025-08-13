package datetimeexamples;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.util.Calendar;

public class LocalDateExamples {

	public static void main(String[] args) {
		
		LocalDate date = LocalDate.now();
		System.out.println("Current date: " + date);
		
		int year = date.getYear();
		int monthValue = date.getMonthValue();
		Month monthName = date.getMonth();
		int dayOfYear = date.getDayOfYear();
		int dayOfMonth = date.getDayOfMonth();
		DayOfWeek dayOfWeek = date.getDayOfWeek();
		int valueOfDayOfWeek = dayOfWeek.getValue();
		
		System.out.println("Current year: " + year);
		System.out.println("Current month: " + monthValue);
		System.out.println("Current month name: " + monthName);
		System.out.println("Current year: " + dayOfYear);
		System.out.println("Current month: " + dayOfMonth);
		System.out.println("Current week: " + dayOfWeek);
		System.out.println("ValueOfDayOfWeek: " + valueOfDayOfWeek);
		
		
		Calendar calendar = Calendar.getInstance();
		System.out.println("Day of week in Calendar: " + calendar.get(Calendar.DAY_OF_WEEK));
		

		LocalDate twoWeeksAgo = date.minusWeeks(2);
		System.out.println("2 weeks ago: " + twoWeeksAgo);
		
		LocalDate fiveDaysLater = date.plusDays(5);
		System.out.println("5 days later: " + fiveDaysLater);
		
		System.out.println("Current date: " + date);
		
		date = date.plusDays(10);
		
		System.out.println("Current date: " + date);

		
		LocalDate myDate = LocalDate.of(2028, Month.DECEMBER, 25);
		System.out.println("My date: " + myDate);
		
		//System.out.println("Is My date after current date? " + myDate.isAfter(date));
		
		if (myDate.isAfter(date) == true) {
			System.out.println("Yes it is");
		}else {
			System.out.println("No it's not.");
		}
		
	}

}































