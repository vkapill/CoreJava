package in.co.rays.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AgeCheckDate {

	public static void main(String[] args) throws ParseException {

		String dob = "2009-08-02";

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		Date dd = sdf.parse(dob);

		Date d = new Date();

		int age = d.getYear() - dd.getYear();

		System.out.println(age);

		if (age >= 18) {

			System.out.println("Elegible to vote");

		} else {

			System.out.println("Not Eligible to vote");

		}
	}
}
