package in.co.rays.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestDate {

	public static void main(String[] args) throws ParseException {

		Date d = new Date();

		System.out.println(d);
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");

		System.out.println(format.format(d));

		String str = "22/03/2009";
		Date d1 = format.parse(str);

		System.out.println(d1);

	}
}
