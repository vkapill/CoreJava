package in.co.rays.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class AddCheckDate2 {

	public static void main(String[] args) throws ParseException {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Dob: (dd-MM-yyyy)");

		String dob = sc.next();

		Date d = new Date();

		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		Date dob1 = sdf.parse(dob);

		int age = d.getYear() - dob1.getYear();

		if (age >= 18) {

			System.out.println(age + " Eligible to Vote");

		} else {

			System.out.println(age + " not eligible to vote");
		}
	}
}
