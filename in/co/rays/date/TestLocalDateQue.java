package in.co.rays.date;

import java.time.LocalDate;

public class TestLocalDateQue {

	public static void main(String[] args) {

		LocalDate currentDate = LocalDate.now();

		int year = currentDate.getYear();
		int month = currentDate.getMonthValue();
		int day = currentDate.getDayOfMonth();

		System.out.println("year: " + year + ", month: " + month + ", day: " + day);

	}
}
