package in.co.rays.string;

public class CheckOccurenceOfAllChar {

	public static void main(String[] args) {

		String str = "kapil";

		int[] charCount = new int[str.length()];
		
		boolean[] printed = new boolean[str.length()];

		for (int i = 0; i < str.length(); i++) {

			for (int j = 0; j < str.length(); j++) {

				if (str.charAt(j) == str.charAt(i)) {

					charCount[i] = charCount[i] + 1;
				}
            }
		}
		
		for (int i = 0; i < str.length(); i++) {
			
			if ()
			System.out.println(str.charAt(i) + " = " + charCount[i]);
		}
	}
}
