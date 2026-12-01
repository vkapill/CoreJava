package in.co.rays.string;

public class CheckOccurenceofaChar3 {

	public static void main(String[] args) {

		String name = "kapil";

		char A = 'k';

		int count = 0;

		for (int i = 0; i < name.length(); i++) {

			if (A == name.charAt(i)) {

				count++;
			}
		}

		if (count == 1) {

			System.out.println("Occured");

		} else {
			System.out.println("Not Occured");
		}
	}
}