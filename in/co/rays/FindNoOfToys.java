package in.co.rays;

public class FindNoOfToys {

	public static void main(String[] args) {
		
		int budget = 50;
		int[] prices = {12,5,111,200,1000,10,8};
		
		int totalPrice = 0;
		
		int noofToys = 0;
		int[] pricesCount = new int[prices.length];
		
		for (int i = 0; i < prices.length; i++) {
			
			
				
				if (prices[i] <= budget) {
					
					totalPrice = totalPrice + prices[i];
					noofToys++;
					
				}
				
			
			
		}
		System.out.println(noofToys);
		System.out.println(totalPrice);
	}
	
}
