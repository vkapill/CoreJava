package in.co.rays.encapsulation;

public class VendingMachineModule {

	private String machineCode;

	private String machineLocation;

	private int availableProducts;

	public void setMachineCode(String machineCode) {

		this.machineCode = machineCode;

	}

	public String getMachineCode() {

		return machineCode;

	}

	public void setMachineLocation(String machineLocation) {

		this.machineLocation = machineLocation;

	}

	public String getMachineLocation() {

		return machineLocation;

	}

	public void setAvailableProducts(int availableProducts) {

		this.availableProducts = availableProducts;

	}

	public int getAvailableProducts() {

		return availableProducts;

	}

}
