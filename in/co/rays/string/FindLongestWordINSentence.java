package in.co.rays.string;

public class FindLongestWordINSentence {

	public static void main(String[] args) {
		
		String str = "java is a programming language";
		
		String str1 = "";
		
		int start = 0;
		
		for(int i = 0; i <= str.length(); i++) {
			
			if (i == str.length() || str.charAt(i) == ' ') {
				
				String word = str.substring(start, i);
				StringBuilder sb = new StringBuilder(word);
				start = i + 1;
				
				if (sb.length() > str1.length()) {
					
					str1 = sb.toString();
					
				}
            }
		}
		System.out.println(str1);
	}
}
