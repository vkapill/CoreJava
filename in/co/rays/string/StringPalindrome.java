package in.co.rays.string;

public class StringPalindrome {

	public static void main(String[] args) {

		String str = "kapil";

		String strRev = "";

		for (int i = str.length() - 1; i >= 0; i--) {

			strRev = strRev + str.charAt(i);

		}

		if (str.equals(strRev)) {

			System.out.println("it is palindrome");

		} else {

			System.out.println("it is not palindrome");

		}
	}
}
