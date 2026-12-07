package in.co.rays.date;

import java.time.LocalDate;
import java.util.Scanner;

public class AddSubstractDays {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Date (yyyy-MM-dd)");
		
		String str = sc.nextLine();
		
		System.out.println("Enter no. of Days");
		
		int days = sc.nextInt();
		
		LocalDate date = LocalDate.parse(str);
		
		LocalDate addDays = date.plusDays(days);
		
		LocalDate subDays = date.minusDays(days);
		
		System.out.println("after adding "+days+": "+addDays);
		
		System.out.println("afterSubstracting "+days+": "+subDays);
		
	}
	
}
