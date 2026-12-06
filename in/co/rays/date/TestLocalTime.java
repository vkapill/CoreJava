package in.co.rays.date;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestLocalTime {

	public static void main(String[] args) {

		LocalDateTime now = LocalDateTime.now();

		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		DayOfWeek FormatedDate = now.getDayOfWeek();
		System.out.println(FormatedDate);

	}
}
