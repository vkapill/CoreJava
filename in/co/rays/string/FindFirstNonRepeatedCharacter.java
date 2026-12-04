package in.co.rays.string;

public class FindFirstNonRepeatedCharacter {

	public static void main(String[] args) {

		String input = "aabcde";

		int[] count = new int[input.length()];

		int isPrinted = 0;

		for (int i = 0; i < input.length(); i++) {

			for (int j = 0; j < input.length(); j++) {

				if (input.charAt(j) == input.charAt(i)) {

					count[i]++;
				}
			}
		}

		for (int i = 0; i < input.length(); i++) {

			if (count[i] == 1 && isPrinted < 1) {

				System.out.println(input.charAt(i));
				isPrinted = isPrinted + 1;
            }
		}
	}
}
