package datetimeexamples;


import java.text.SimpleDateFormat;
//import java.time.Month;
//import java.time.Year;
import java.util.Calendar;
import java.util.Date;

public class CalendarClassExample {

	//private static final String YEAR = null;

	public static void main(String[] args) {
		
		Calendar calendar = Calendar.getInstance();
		
//		calendar.get(Calendar.YEAR);
		
//		int year = Year.now().getValue();
	
		int year = calendar.get(Calendar.YEAR);
		int month = calendar.get(Calendar.MONTH) +1;
		int weekOfYear = calendar.get(Calendar.WEEK_OF_YEAR);
		int weekOfMonth = calendar.get(Calendar.WEEK_OF_MONTH);
		int dayOfYear = calendar.get(Calendar.DAY_OF_YEAR);
		int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
		int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
		int hour = calendar.get(Calendar.HOUR);
		int hourOfDay = calendar.get(Calendar.HOUR_OF_DAY);
		int minute = calendar.get(Calendar.MINUTE);
		int second = calendar.get(Calendar.SECOND);
		int millisecond = calendar.get(Calendar.MILLISECOND);
		Date date = calendar.getTime();
		
		
		//System.out.println("********************* ");
		
		System.out.println("Current year: " + year);
		System.out.println("Current month: " + month);
		System.out.println("Week of year: " + weekOfYear);
		System.out.println("Week Of Month: " + weekOfMonth);
		System.out.println("Day Of Year: " + dayOfYear);
		System.out.println("Day Of Month: " + dayOfMonth);
		System.out.println("Day Of Week: " + dayOfWeek);
		
		System.out.println();
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMMM hh:mm:ss");
		String formattedDateTime = simpleDateFormat.format(date);
		
		
		SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd-MM-yy hh:mm");
		String formattedDateTime2 = simpleDateFormat2.format(date);
		
		
		System.out.println("Hour: " + hour);
		System.out.println("Hour of day : " + hourOfDay);
		System.out.println("Minute: " + minute);
		System.out.println("Second: " + second);
		System.out.println("Millisecond: " + millisecond);
		
		System.out.println();
		
		System.out.println("Current Date and Time: " + date);
		System.out.println("Formatted Date Time: " + formattedDateTime);
		System.out.println("Formatted Date Time 2: " + formattedDateTime2);
		
		
		Calendar birthday = Calendar.getInstance();
		birthday.set(1974, Calendar.MARCH, 4);
		System.out.println("My birthday: " + birthday.getTime());
		
		birthday.add(Calendar.YEAR, 10);
		System.out.println("10 years earlier...knowing what I know now, I´de be: " + birthday.getTime());
		
//		System.out.println("Stopped @ 11:57");
		
		

	}

}



















