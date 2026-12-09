package in.co.rays.encapsulation;

import java.util.Date;

public class PlantCareModule {

	private String plantName;
	private String plantType;
	private Date purchaseDate;

	public void setPlantName(String plantName) {

		this.plantName = plantName;

	}

	public String getPlantName() {

		return plantName;

	}

	public void setPlantType(String plantType) {

		this.plantType = plantType;

	}

	public String getPlantType() {

		return plantType;

	}

	public void setPurchaseDate(Date purchaseDate) {

		this.purchaseDate = purchaseDate;

	}

	public Date getPurchaseDate() {

		return purchaseDate;

	}

}
