package in.co.rays.string;

public class LongestSubstring {

	public static void main(String[] args) {

		String name = "geekforgeeks";
		String name1 = "";

		for (int i = 1; i < name.length(); i++) {

			for (int j = name.length() - 1; j > i; j--) {

				if (name.charAt(i) != name.charAt(j)) {

					name1 = name.substring(i, j);


				}
				

			}
		}
		System.out.println(name1);
	}
}
