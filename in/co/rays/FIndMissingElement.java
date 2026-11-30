package in.co.rays;

public class FIndMissingElement {
	
	public static void main(String[] args) {
		
		int[] a = {1,2,3,4};
		int[] b = {1,2,3};
		
		
		
		for(int i = 0; i < a.length; i++) {
			
			boolean Found = false;
			
			for (int j = i; j < b.length; j++) {	
			   
				if (a[i] == b[j])
				Found = true;
				
				}
			
			if (Found == false) {
				
				System.out.println(a[i]); 
				
				
			}
		
		
		}
	}
}
