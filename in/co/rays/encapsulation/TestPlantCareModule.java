package in.co.rays.encapsulation;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPlantCareModule {

	
	public static void main(String[] args) throws ParseException {
		
		
		PlantCareModule pc = new PlantCareModule();
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		
		pc.setPlantName("neem");
	    pc.setPlantType("small");
	    pc.setPurchaseDate(sdf.parse("04-08-2026"));
	    
	    System.out.println(pc.getPlantName());
	    System.out.println(pc.getPlantType());
	    System.out.println(sdf.format(pc.getPurchaseDate()));
	}
	
}
