package in.co.rays;
import java.util.Scanner;

public class FoundGivenElementfromArray {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int[] arr = {5,4,3,2,1};
		
		int count = 0;
	
		System.out.println("Enter a Number to find");
		
		int element = sc.nextInt();
		
		for (int i = 0; i < arr.length; i++) {
			
			if (element == arr[i]) {
				
				System.out.println(i);
				count = count + 1;
			}
		}
		
		if (count == 0) {
			
			System.out.println("1");
			
		}
	}
}
