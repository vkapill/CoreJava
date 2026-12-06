package in.co.rays.date;

import java.time.LocalDate;

public class LocalDateVoterEligibility {

	public static void main(String[] args) {

		String dob = "2004-08-16";

		LocalDate birthDate = LocalDate.parse(dob);

		LocalDate currentDate = LocalDate.now();

		int age = birthDate.getYear() - currentDate.getYear();

		if (age >= 18) {

			System.out.println("Eligible to vote");
		} else {

			System.out.println("Not Eligible to vote");
		}
	}
}
