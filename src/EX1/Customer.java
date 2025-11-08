package EX1;

import java.util.Arrays;

public class Customer {
	//Fields
	private String code;
	private String firstName;
	private String family;
	private String[] address = new String[3];
	private String phone;
	
	//Constructor
	public Customer(String code, String firstName, String family, String[] address, String phone) {
		this.code = code;
		this.firstName = firstName;
		this.family = family;
		this.address = address;
		this.phone = phone;
	}
	//Getters
	public String getcode() {
		return code;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public String getfamily() {
		return family;
	}
	
	public String[] getAddress() {
		return address;
	}
	
	public String getPhone() {
		return phone;
	}
	//Setters
	public void setcode(String code) {
		this.code = code;
	}
	
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	public void setLastName(String family) {
		this.family = family;
	}
	
	public void setAddress(String[] address) {
		this.address = address;
	}
	
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	public String toString() {
		return "Customer [code=" + code + ", firstName=" + firstName + ", family=" + family + ", address=" 
				+ Arrays.toString(address) + ", phone=" + phone + "]";
	}
}
