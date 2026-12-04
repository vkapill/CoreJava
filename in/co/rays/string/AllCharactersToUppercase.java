package in.co.rays.string;

public class AllCharactersToUppercase {

	public static void main(String[] args) {
		
		String str = "kapil";
				str = str.substring(1);
		
		String str1 = "java is a programming language";
		
		String element = "";
		
		for (int i = 0; i < str.length(); i++) {
			
			
			
			if (str.charAt(i) == ' ') {
				
				element = str.substring(i+1, i+2).toUpperCase();
				str = str.replace(str.charAt(i+1), element.charAt(0));
			} 
			
		}
		System.out.println(str);
	}
	
}
