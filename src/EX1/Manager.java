package EX1;

import java.util.ArrayList;

public class Manager {
	//Fields
	protected String id;
	protected String name;
	protected String family;
	protected String phone;
	protected ArrayList<Taxi> taxis;
	protected ArrayList<Order> orders;
	
	//Constructor
	public Manager(String id, String name, String family, String phone,  ArrayList<Taxi> taxis, ArrayList<Order> orders) {
		this.id = id;
		this.name = name;
		this.family = family;
		this.phone = phone;
		this.taxis = taxis;
		this.orders = orders;
	}
	public Manager(String id, String name, String family, String phone) {
		this.id = id;
		this.name = name;
		this.family = family;
		this.phone = phone;
		this.taxis = new ArrayList<>();
		this.orders = new ArrayList<>();
	}
	 //Getters
	 public String getId() {
		return id;
	}

	 public String getName() {
		return name;
	}

	 public String getFamily() {
		return family;
	}

	 public String getPhone() {
		return phone;
	}

	 public ArrayList<Taxi> getTaxis() {
		return taxis;
	}

	 public ArrayList<Order> getOrders() {
		return orders;
	}
	 //Setters
	 public void setId(String id) {
		this.id = id;
	}

	 public void setName(String name) {
		this.name = name;
	}

	 public void setFamily(String family) {
		this.family = family;
	}

	 public void setPhone(String phone) {
		this.phone = phone;
	}

	 public void setTaxis(ArrayList<Taxi> taxis) {
		this.taxis = taxis;
	}

	 public void setOrders(ArrayList<Order> orders) {
		this.orders = orders;
	}
	@Override
	public String toString() {
		return "Manager [id=" + id + ", name=" + name + ", family=" + family + ", phone=" + phone + ", taxis=" + taxis
				+ ", orders=" + orders + "]";
	}
}