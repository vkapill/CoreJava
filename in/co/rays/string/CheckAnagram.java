package in.co.rays.string;

public class CheckAnagram {

	public static void main(String[] args) {

		String str = "earth";
		String str1 = "heart";
		int count = 0;

		for (int i = 0; i < str.length(); i++) {

			for (int j = 0; j < str1.length(); j++) {

				if (str.charAt(j) == str1.charAt(i)) {

					count++;
				}
			}
		}

		if (count == str.length()) {

			System.out.println("Anagram");

		} else {

			System.out.println("Not Anagram");
		}
	}
}
