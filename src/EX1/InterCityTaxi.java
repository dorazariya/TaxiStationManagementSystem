package EX1;

import java.util.Arrays;

public class InterCityTaxi extends Taxi {
	//Fields
	private String[] cities;
	private double extraCharge;
	private double maxHours;
	
	//Constructor
	public InterCityTaxi(String code, boolean available, double basePrice, String[] cities, double extraCharge,
			double maxHours) {
		super(code, available, basePrice);
		this.cities = cities;
		this.extraCharge = extraCharge;
		this.maxHours = maxHours;
	}
	//Getters
	public String[] getCities() {
		return cities;
	}

	public double getExtraCharge() {
		return extraCharge;
	}

	public double getMaxHours() {
		return maxHours;
	}
	//Setters
	public void setCities(String[] cities) {
		this.cities = cities;
	}

	public void setExtraCharge(double extraCharge) {
		this.extraCharge = extraCharge;
	}

	public void setMaxHours(double maxHours) {
		this.maxHours = maxHours;
	}
	@Override
	public String toString() {
		return "InterCityTaxi [cities=" + Arrays.toString(cities) + ", extraCharge=" + extraCharge + ", maxHours="
				+ maxHours + ", code=" + code + ", available=" + available + ", basePrice=" + basePrice + "]";
	}
}