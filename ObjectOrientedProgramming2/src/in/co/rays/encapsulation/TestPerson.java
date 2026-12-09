package in.co.rays.encapsulation;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {

	public static void main(String[] args) throws ParseException {
		
		Person ps = new Person();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		
		ps.setName("Kapil");
		ps.setAddress("Indore");
		ps.setDob(sdf.parse("06-04-2007"));
		
		System.out.println(ps.getName());
		System.out.println(ps.getAddress());
		System.out.println(sdf.format(ps.getDob()));
		
		
	}
	
}
