package in.co.rays;

public class CountStrings {

	public static void main(String[] args) {

		String name = "Kapil";

		String revName = "";

		int count = 0;

		for (int i = name.length() - 1; i >= 0; i--) {

			revName = revName + name.charAt(i);
		}
		System.out.println(revName);
	}
}
