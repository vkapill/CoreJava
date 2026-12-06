package in.co.rays.string;

public class CompressString {

	public static void main(String[] args) {
		
		String str = "aaabbccccd";
		
		String result = "";
		
		int[] count = new int[str.length()];
		
		boolean[] isPrinted = new boolean[str.length()];
		
		for (int i = 0; i < str.length(); i++) {
			
			if(isPrinted[i]) {
				
				continue;
				
			}
			
			for(int j = 0; j < str.length(); j++) {
				
				if(str.charAt(j) == str.charAt(i)) {
					
					count[i]++;
					isPrinted[j] = true;
					
				}
				
			}
			
		}
		
		for(int i = 0; i < str.length(); i++) {
		
		if (count[i] > 1) {
			
			int charCount = count[i];
			result = result + str.charAt(i) + charCount;
			
		}
		
	}
		System.out.println(result);
}
}
