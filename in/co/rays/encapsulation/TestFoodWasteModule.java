package in.co.rays.encapsulation;

public class TestFoodWasteModule {

	public static void main(String[] args) {
		
		FoodWasteModule fw = new FoodWasteModule();
		
		fw.setFoodName("Sweets");
		fw.setQuantityKg(1);
		fw.setPickupLocation("indore");
		
		System.out.println(fw.getFoodName());
		System.out.println(fw.getQuantityKg());
		System.out.println(fw.getPickupLocatin());
		
	}
	
}
