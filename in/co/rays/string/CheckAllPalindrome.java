package in.co.rays.string;

public class CheckAllPalindrome {

	public static void main(String[] args) {

		String str = "madam is driving  racecar";

		

		int start = 0;

		String temp = "";

		String word = "";

		for (int i = 0; i <= str.length(); i++) {

			if (i == str.length() || str.charAt(i) == ' ') {

				word = str.substring(start, i);

				StringBuilder sb = new StringBuilder(word).reverse();

				temp = sb.toString();
				
				start = i + 1;
				
				if (word.equals(temp)) {

					System.out.println("its a palindrome = " + temp);

				}
			}
        }
	}
}
