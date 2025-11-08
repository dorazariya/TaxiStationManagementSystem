package EX1;

public class Taxi {
	//Fields
	protected String code;          
	protected boolean available; 
	protected double basePrice;
	
	//Constructor
	public Taxi(String code, boolean available, double basePrice) {
		this.code = code;
		this.available = available;
		this.basePrice = basePrice;
	}
	//Getters
	public String getCode() {
		return code;
	}
	public boolean isAvailable() {
		return available;
	}
	public double getBasePrice() {
		return basePrice;
	}
	//Setters
	public void setCode(String code) {
		this.code = code;
	}
	public void setAvailable(boolean available) {
		this.available = available;
	}
	public void setBasePrice(double basePrice) {
		this.basePrice = basePrice;
	}
	
	public String toString() {
		return "Taxi [code=" + code + ", available=" + available + ", basePrice=" + basePrice + "]";
	}  
}