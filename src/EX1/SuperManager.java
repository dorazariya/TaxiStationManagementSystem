package EX1;

import java.util.ArrayList;

public class SuperManager extends Manager {
	//Fields
	private String username;
    private String password;
	
    //Constructor
	public SuperManager(String id, String name, String family, String phone, ArrayList<Taxi> taxis, ArrayList<Order> orders,
			String username, String password) {
		super(id, name, family, phone, taxis, orders);
		this.username = username;
		this.password = password;
	}
	public SuperManager(String id, String name, String family, String phone,
			String username, String password) {
		super(id, name, family, phone);
		this.username = username;
		this.password = password;
	}
	//Getters
	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}
	//Setters
	public void setUsername(String username) {
		this.username = username;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "SuperManager [username=" + username + ", password=" + password + ", id=" + id + ", name=" + name
				+ ", family=" + family + ", phone=" + phone + ", taxis=" + taxis + ", orders=" + orders + "]";
	}
}