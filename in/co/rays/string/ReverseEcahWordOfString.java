package in.co.rays.string;
import java.util.Scanner;

public class ReverseEcahWordOfString {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Sentence:");
		String input = "java is awesome";

		String result = "";

		int start = 0;

		for (int i = 0; i <= input.length(); i++) {

			if (i == input.length() || input.charAt(i) == ' ') {

				String word = input.substring(start, i);
				StringBuilder sb = new StringBuilder(word).reverse();

				result = result + sb.toString() + ' ';
				start = i + 1;

			}
		}
		System.out.println(input);
		System.out.println(result);
	}
}
