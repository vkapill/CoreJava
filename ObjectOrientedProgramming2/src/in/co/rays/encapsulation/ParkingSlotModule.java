package in.co.rays.encapsulation;

public class ParkingSlotModule {

	private String vehicleType;
	private int parkingFloor;
	private double hourlyRate;

	public void setVehicleType(String vehicleType) {

		this.vehicleType = vehicleType;

	}

	public String getVehicleType() {

		return vehicleType;

	}

	public void setParkingFloor(int parkingFloor) {

		this.parkingFloor = parkingFloor;

	}

	public int getParkingFloor() {

		return parkingFloor;

	}

	public void setHourlyRate(double hourlyRate) {

		this.hourlyRate = hourlyRate;

	}

	public double getHourlyRate() {

		return hourlyRate;

	}

}
