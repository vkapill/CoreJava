package in.co.rays.string;

public class FindMostRepeatedCharacter {

	public static void main(String[] args) {
		
		String input = "mississippi";
		
		int[] count = new int[input.length()];
		
		int MostRepeatedCharCount = 0;
		char MostRepeatedChar = ' ';
		
		for(int i = 0; i < input.length(); i++) {
			
			for (int j = 0; j < input.length(); j++) {
				
				if(input.charAt(j) == input.charAt(i)) {
					
					count[i]++;
					
				}
			}
		}
		
		for(int i = 1; i < count.length; i++) {
			
			if(count[i] > count[i-1]) {
				
				MostRepeatedCharCount = count[i];
				MostRepeatedChar = input.charAt(i);
				
			}
		}
		
		System.out.println(MostRepeatedChar+ " " +MostRepeatedCharCount);
	}
}
