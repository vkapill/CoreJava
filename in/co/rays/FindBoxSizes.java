package in.co.rays;

public class FindBoxSizes {

	public static void main(String[] args) {
		
		int[] boxSizes = {50,25,10,5,1};
		int items = 138;
		int[] boxCount = new int[boxSizes.length];
		
		for (int i = 0; i < boxSizes.length; i++) {
			
			boxCount[i] = items / boxSizes[i];
			items = items % boxSizes[i];
			
		}
		
		for (int i : boxCount) {
			System.out.println(i);
		}
		
	}
	
	
	
}
