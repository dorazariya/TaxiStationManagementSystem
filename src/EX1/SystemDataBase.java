package EX1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;

public class SystemDataBase {
	//Fields
	private SuperManager administrator;
	private ArrayList<Manager> managers;
	private ArrayList<Taxi> taxis;
	private Hashtable<String, ArrayList<Taxi>> cusCodeAndTaxi;
	private ArrayList<Station> stations;
	private ArrayList<Order> orders;
	private ArrayList<Customer> customers;
	private HashMap<String ,ArrayList<Order>> cusCodeAndOrder;
	
	//Constructor
	public SystemDataBase(SuperManager administrator) {
		this.administrator = administrator;
		this.managers = new ArrayList<>();
		this.taxis = new ArrayList<>();
		this.cusCodeAndTaxi = new Hashtable<>();
		this.stations = new ArrayList<>();
		this.orders = new ArrayList<>();
		this.customers = new ArrayList<>();
		this.cusCodeAndOrder = new HashMap<>(); 
	}
	
	//Getters
	public SuperManager getAdministrator() {
		return administrator;
	}

	public ArrayList<Manager> getManagers() {
		return managers;
	}

	public ArrayList<Taxi> getTaxis() {
		return taxis;
	}

	public Hashtable<String, ArrayList<Taxi>> getCusCodeAndTaxi() {
		return cusCodeAndTaxi;
	}

	public ArrayList<Station> getStations() {
		return stations;
	}

	public ArrayList<Order> getOrders() {
		return orders;
	}

	public ArrayList<Customer> getCustomers() {
		return customers;
	}

	public HashMap<String, ArrayList<Order>> getCusCodeAndOrder() {
		return cusCodeAndOrder;
	}

	//Setters
	public void setAdministrator(SuperManager administrator) {
		this.administrator = administrator;
	}

	public void setManagers(ArrayList<Manager> managers) {
		this.managers = managers;
	}

	public void setTaxis(ArrayList<Taxi> taxis) {
		this.taxis = taxis;
	}

	public void setCusCodeAndTaxi(Hashtable<String, ArrayList<Taxi>> cusCodeAndTaxi) {
		this.cusCodeAndTaxi = cusCodeAndTaxi;
	}

	public void setStations(ArrayList<Station> stations) {
		this.stations = stations;
	}

	public void setOrders(ArrayList<Order> orders) {
		this.orders = orders;
	}

	public void setCustomers(ArrayList<Customer> customers) {
		this.customers = customers;
	}

	public void setCusCodeAndOrder(HashMap<String, ArrayList<Order>> cusCodeAndOrder) {
		this.cusCodeAndOrder = cusCodeAndOrder;
	}
	//functions of the mission
	public void addOrderToCust(String customerCode, Order ord) {
		if(customerCode == null || ord == null) {//base case that someone is null
			System.out.println("Invalid parameter");
			return;
		}
		//update an array to the customer orders array
		ArrayList<Order> customerOrders = cusCodeAndOrder.get(customerCode);
		
		if(customerOrders == null) {//if this customer doesn't array of orders
			customerOrders = new ArrayList<Order>();
			customerOrders.add(ord);
			cusCodeAndOrder.put(customerCode, customerOrders);
			System.out.println("The customer and his order is update");
		}else {
			boolean flag = false;
			for(Order o : customerOrders) {//check if the order is exist
				if(o.getCode().equals(ord.getCode())) {
					flag = true;
					break;
				}
			}
			
		if(flag) {
			System.out.println("This order is already exist"); 
			}else {
				customerOrders.add(ord);//add to his array
				System.out.println("The order is added to the customer's list"); 
			}
		}
	}
	
	public ArrayList<String> availableTaxiList(Station station){
		if(station == null) {//base case that is null
			System.out.println("Invalid parameter");
			return new ArrayList<>();
		}
		
		ArrayList<String> availTaxi = new ArrayList<String>();
		//check which taxi in the station is available and add to the array we make before
		for(Taxi taxi : station.getTaxis()) {
			if(taxi.isAvailable()) {
				availTaxi.add(taxi.getCode());
			}
		}
		return availTaxi;
	}
	
	public ArrayList<Taxi> expressTaxiList(Customer cust){
		if(cust == null) {//base case that is null
			System.out.println("Invalid parameter");
			return new ArrayList<>();
		}
		//update arrays
		ArrayList<Taxi> custTaxi = cusCodeAndTaxi.get(cust.getcode());
		ArrayList<Taxi> expressTaxi = new ArrayList<Taxi>();
		//make a check and if the taxi is express
		if(custTaxi != null) {
			for(Taxi t : custTaxi) {
				if(t instanceof ExpressTaxi) {
					expressTaxi.add(t);//add to the array we will return
				}
			}
		}
		
		return expressTaxi;
	}
	//functions that add to the arrays
	public boolean addCustomer(Customer customer) {
		return customers.add(customer);
	}
	
	public boolean addManager(Manager manager) {
		return managers.add(manager);
	}
	
	public boolean addTaxi(Taxi taxi) {
		return taxis.add(taxi);
	}
	
	public boolean addOrder(Order order) {
		return orders.add(order);
	}
	
	public boolean addStation(Station station) {
		return stations.add(station);
	}
	//functions that remove to the arrays
	public boolean removeCustomer(Customer customer) {
		return customers.remove(customer);
	}
	
	public boolean removeManager(Manager manager) {
		return managers.remove(manager);
	}
	
	public boolean removeTaxi(Taxi taxi) {
		return taxis.remove(taxi);
	}
	
	public boolean removeOrder(Order order) {
		return orders.remove(order);
	}
	
	public boolean removeStation(Station station) {
		return stations.remove(station);
	}

	@Override
	public String toString() {
		return "SystemDataBase [administrator=" + administrator + ", managers=" + managers + ", taxis=" + taxis
				+ ", cusCodeAndTaxi=" + cusCodeAndTaxi + ", stations=" + stations + ", orders=" + orders
				+ ", customers=" + customers + ", cusCodeAndOrder=" + cusCodeAndOrder + "]";
	}
}