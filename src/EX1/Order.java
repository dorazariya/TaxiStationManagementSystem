package EX1;

import java.time.LocalDateTime;

public class Order {
	//Fields
	 private String code;
	 private String customerCode;
	 private Taxi taxi;
	 private String managerId;
	 private LocalDateTime dateTime;
	 private double price;
	
	 //Constructor
	 public Order(String code, String customerCode, Taxi taxi, String managerId, LocalDateTime dateTime, double price) {
		this.code = code;
		this.customerCode = customerCode;
		this.taxi = taxi;
		this.managerId = managerId;
		this.dateTime = dateTime;
		this.price = price;
	}
	
	public Order(String code) {
		this.code = code;
	}
	//Getters
	public String getCode() {
		return code;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public Taxi getTaxi() {
		return taxi;
	}

	public String getManagerId() {
		return managerId;
	}

	public LocalDateTime getDateTime() {
		return dateTime;
	}
	
	public double getPrice() {
		return price;
	}
	//Setters
	public void setCode(String code) {
		this.code = code;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public void setTaxi(Taxi taxi) {
		this.taxi = taxi;
	}

	public void setManagerId(String managerId) {
		this.managerId = managerId;
	}

	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	//toString for a function in customer menu
	public String printDetailToCust() {
		return "Order code" + code + ",Customer code" + customerCode + " ,Taxi details " + taxi.toString()
		+ ",Date and Time " + dateTime + ",Price" + price;
	}
	
	public String toString() {
		return "Order [code=" + code + ", customerCode=" + customerCode + ", taxi=" + taxi + ", managerId=" + managerId
				+ ",Date and Time " + dateTime + ", price=" + price + "]";
	}
}