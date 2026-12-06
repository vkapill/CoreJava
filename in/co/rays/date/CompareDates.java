package in.co.rays.date;

import java.time.LocalDate;

public class CompareDates {

	public static void main(String[] args) {

		String date1 = "2022-06-02";
		String date2 = "2024-04-26";

		LocalDate date1Parse = LocalDate.parse(date1);
		LocalDate date2Parse = LocalDate.parse(date2);

		if (date1Parse.isEqual(date2Parse)) {

			System.out.println("both dates are equal");

		} else if (date1Parse.isBefore(date2Parse)) {

			System.out.println("date 1 is before date 2");

		} else {

			System.out.println("date 2 is before date 1");
		}
    }
}
