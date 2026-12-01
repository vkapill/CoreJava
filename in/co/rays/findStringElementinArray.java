package in.co.rays;
import java.util.Scanner;

public class findStringElementinArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String[] arr = { "kapil", "naman", "aman", "nihal", "vinam" };

		System.out.println("Enter a element to find: ");
		
		
		
		String element = sc.next();

		for (int i = 0; i < arr.length; i++) {

		String arrElements = arr[i];
			
			if (arrElements == element) {

				System.out.println(i);

			}
		}
	}
}
