package in.co.rays.date;

import java.time.LocalDate;
import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Year:");

		int year = sc.nextInt();

		LocalDate year1 = LocalDate.of(year, 1, 1);

		if (year1.isLeapYear()) {

			System.out.println(year + " is leap year");

		} else {

			System.out.println(year + " is not leap year");
		}
	}
}
