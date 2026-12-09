package in.co.rays.encapsulation;

public class TestParkingSlotModule {

	public static void main(String[] args) {
		
	
	ParkingSlotModule ps = new ParkingSlotModule();

	ps.setVehicleType("two wheeler");
	ps.setParkingFloor(1);
	ps.setHourlyRate(100.00);
	
	System.out.println(ps.getVehicleType());
	System.out.println(ps.getParkingFloor());
	System.out.println(ps.getHourlyRate());
	
	}
}
