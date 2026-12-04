package in.co.rays.string;

public class RemoveDuplicateCharacters {

	public static void main(String[] args) {
		
		String name = "Programming";
		String name1 = "";

		int[] countArr = new int[name.length()];

		for (int i = 0; i < name.length(); i++) {

			for (int j = 0; j < name.length(); j++) {

				if (name.charAt(j) == name.charAt(i)) {

					countArr[i]++;

				}
			}
		}

		for (int i = 0; i < name.length(); i++) {

			if (countArr[i] > 1) {

				name = name.replace(name.charAt(i),' ');
				

			}
		}
		System.out.println(name);
	}
	
}
