package in.co.rays.date;

import java.time.LocalDate;

public class TestLocalDateQue {

	public static void main(String[] args) {

		LocalDate currentDate = LocalDate.now();
		
		String dd = "2024-04-06";
		
		LocalDate ddd = LocalDate.parse(dd);

		LocalDate firstDate = ddd.withDayOfMonth(1);
		
		LocalDate lastDate = ddd.withDayOfMonth(0);
		int year = currentDate.getYear();
		int month = currentDate.getMonthValue();
		int day = currentDate.getDayOfMonth();
		
        System.out.println(firstDate+" "+lastDate);
		System.out.println("year: " + year + ", month: " + month + ", day: " + day);

	}
}
