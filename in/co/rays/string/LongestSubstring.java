package in.co.rays.string;

public class LongestSubstring {

     public static void main(String[] args) {
    	 
    	 String str = "java is a programming language";
    	 
    	 String result = "";
    	 
    	 int start = 0;
    	 
    	 for (int i = 0; i <= str.length(); i++) {
    		 
    		 if(i == str.length() || str.charAt(i) == ' ') {
    			 
    			 String word = str.substring(start, i);
    			 
    			 StringBuilder sb = new StringBuilder(word);
    			 
    			 result = result + sb.reverse().toString() + ' ';
    			 
    			 start = i+1;
    			 
    		 }
    		 
    	 }
    	 
    	 System.out.println(result);
    	 
     }

}
