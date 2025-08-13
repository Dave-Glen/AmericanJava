package datetimeexamples;

import java.time.LocalTime;

public class LocalTimeExamples {

	public static void main(String[] args) {
		
		LocalTime time = LocalTime.now();
		System.out.println("current time: " + time);
		int hour = time.getHour();
		int minute = time.getMinute();
		int second = time.getSecond();
		int nanosecond = time.getNano();
		System.out.println("Current hour: "+ hour);
		System.out.println("Current minute: "+ minute);
		System.out.println("Current second: "+ second);
		System.out.println("Current nanosecond: "+ nanosecond);
		

		LocalTime twoHoursAgo = time.minusHours(2);
		System.out.println("2hours ago: " + twoHoursAgo);
		
		LocalTime thirtyMinLater = time.plusMinutes(30);
				System.out.println("Thirty min.: " + thirtyMinLater);
		
		
		time = time.plusHours(4);
		System.out.println(time);
		
		LocalTime appointment = LocalTime.of(15, 30, 0);
		System.out.println(appointment);
		
		
		System.out.println("Is appointment time after current time? " + appointment.isAfter(time));
		System.out.println("Is appointYYYment time after current time? " + appointment.isBefore(time));
		
		

	}

}



























