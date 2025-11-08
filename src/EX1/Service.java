package EX1;

import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.JOptionPane;


public class Service {
	/*service class that help with non repeatable code in the other classes
	and the functions help to make shortest codes*/
	private SystemDataBase system;
	
	public Service(SystemDataBase system) {
		this.system = system;
	}
	
	/*functions that search the parameter that you need in the different arrays,
	and returning the parameter to the functions in the other classes*/
	public Manager findManager(String manCode) {
		for(Manager m : system.getManagers()) {
			if(m.getId().equals(manCode)){
				return m;
				}
			}
		return null;
	}
	
	public Taxi findTaxi(String tCode) {
		for(Taxi t : system.getTaxis()) {
			if(t.getCode().equals(tCode)) {
				return t;
				}
			}
		return null;	
	}
	
	public Customer findCustomer(String cCode) {
		for(Customer c : system.getCustomers()) {
			if(c.getcode().equals(cCode)){
				return c;
				}
			}
		return null;
	}
	
	public Order findOrder(String orCode) {
		for(Order o : system.getOrders()) {
			if(o.getCode().equals(orCode)){
				return o;
			}
		}
		return null;
	}
	
	public Station findStation(String stName) {
		for(Station s : system.getStations()) {
			if(s.getName().equals(stName)){
				return s;
			}
		}
		return null;
	}
	//functions that checks a code of a parameter in the arrays
	public boolean managerExist(Manager manager) {
		boolean flag = false;
		for(Manager man : system.getManagers()) {
			if(man.getId().equals(manager.getId())) {
				flag = true;
				return flag;
			}
		}
		return flag;
	}
	
	public boolean taxiExist(Taxi taxi) {
		boolean flag = false;
		for(Taxi tax : system.getTaxis()) {
			if(tax.getCode().equals(taxi.getCode())) {
				flag = true;
				return flag;
			}
		}
		return flag;
	}
	
	public boolean isTaxiInArray(ArrayList<Taxi> list, Taxi taxi) {
		for(Taxi t : list) {
			if(t != null && t.getCode().equals(taxi.getCode())) 
				return true;
		}
		return false;
	}
	//search if the manager has a order, helps for other function in the mission
	public boolean isOrderInManager(Manager manager, Order order) {
		if(manager == null || order == null || manager.getOrders() == null)
			return false;
		
		for(Order ord : manager.getOrders()) {
			if(ord != null && ord.getCode().equals(order.getCode())) {
				return true;
			}
		}
		return false;
	}
	//search if the manager has a taxi, helps for other function in the mission
	public boolean isTaxiInManager(Manager manager, Taxi taxi) {
		if(manager == null || taxi == null || manager.getTaxis() == null)
			return false;

		for(Taxi t : manager.getTaxis()) {
			if(t != null && t.getCode().equals(taxi.getCode())) {
				return true;
			}
		}
		return false;
	}
	//in the task, some of the inputs need to be with numbers only. this function help with that  
	public boolean onlyNumbers(String str) {
		if(str == null || str.trim().isEmpty()) return false;
		boolean flag = true;
			for(int i = 0; i < str.length(); i++) {
				char c = str.charAt(i);
				if(c < '0' || c > '9') {
					flag = false;
					break;
				}
			}
		return flag;
	}
	//in the task, some of the inputs need to be with letters only. this function help with that
	public boolean onlyLetters(String str) {
		if(str == null || str.trim().isEmpty()) return false;
			
		boolean match = true;
			for(int i = 0; i < str.length(); i++) {
				char c = str.charAt(i);
				
				if(c == ' ') {
					continue;
				}
				if(!Character.isLetter(c)) {
					match = false;
					break;
				}
			}
		return match;
	}
	//function that help with update in the hashtable 
	public void addTaxiToCust(String customerCode, Taxi taxi) {
		ArrayList<Taxi> taxis = system.getCusCodeAndTaxi().get(customerCode);
		 if(taxis == null) {
			 taxis = new ArrayList<Taxi>();
			 system.getCusCodeAndTaxi().put(customerCode, taxis);
		 }
		 
		 for(Taxi t : taxis) {
			 if(t.getCode().equals(taxi.getCode())) {
				 System.out.println("This taxi is already assigned to the customer");
				 return;
			 }
		 }
		 taxis.add(taxi);
		 System.out.println("This taxi assign to the customer");
	}
	//function that help with the mission update taxi in order
	public void replaceTaxiInOrder(Order order, Taxi newTaxi, Double extraCharge) {
		Taxi oldTaxi = order.getTaxi();
		order.setTaxi(newTaxi);
		oldTaxi.setAvailable(true);
		newTaxi.setAvailable(false);
		//update a variable by the customer code from the order and edit in the hashtable
		String cusCode = order.getCustomerCode();
		addTaxiToCust(cusCode, newTaxi);
		//update the taxi in order
		ArrayList<Taxi> taxis = system.getCusCodeAndTaxi().get(cusCode);
		if(taxis != null) {
			for(int i = 0; i < taxis.size(); i ++) {
				Taxi t = taxis.get(i);
				if(t != null && t.getCode().equals(oldTaxi.getCode())) {
					taxis.remove(i);
					break;
				}
			}
		}
		order.setPrice(order.getPrice() + extraCharge);
		JOptionPane.showMessageDialog(null, "The taxi is update in the order");
	}
	//function that try to change string to double
	public boolean isDouble(String str) {
		try {
			Double.parseDouble(str);
			return true;
		}catch(NumberFormatException e) {
			return false;
		}
	}
	//functions that change string for double and integer
	public Double toDouble(String str) {
		return Double.parseDouble(str);
	}
	
	public Integer toInt(String str) {
		return Integer.parseInt(str);
	}
	//function that help with split to check the cities in add Inter city taxi
	public String[] checkBySplit(String str) {
		if(str == null || str.trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "Cities are incorrect values");
        	return null;
		}
		String[] cities = new String[]{};
		String[] arr = str.split("/");  
        for (String a : arr){
            String city = a.trim();
            if(onlyLetters(city)) {
            	cities = Arrays.copyOf(cities, cities.length+1);
				cities[cities.length-1] = city;
            }else{
            	JOptionPane.showMessageDialog(null, "Cities are incorrect values");
            	return null;
            }
        }
        return cities;
	}
	//function that help with split to check the taxis code in add station
	public ArrayList<Taxi> splitTaxiCode(String str){
		if(str == null || str.trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "Taxis are incorrect values");
        	return null;
		}
		ArrayList<Taxi> stationTaxis = new ArrayList<Taxi>();
		String[] split = str.split("/");
		for(String s : split) {
			String code = s.trim();
			if(findTaxi(code) != null) {
				Taxi taxi = findTaxi(code);
				stationTaxis.add(taxi);
			}else {
				JOptionPane.showMessageDialog(null, "One of the taxis isn't exist");
            	return null;
			}
		}
		return stationTaxis;
	}
	//functions that help with taxis and orders code in file options
	public ArrayList<Taxi> splitTaxiForFile(String str){
		ArrayList<Taxi> taxis = new ArrayList<Taxi>();
		if(str == null || str.trim().isEmpty()) return null;

		String[] split = str.split("/");
		for(String s : split) {
			String code = s.trim();
			Taxi taxi = findTaxi(code);
			if(taxi != null) {
				taxis.add(taxi);
			}else {
            	return null;
			}
		}
		return taxis;
	}
	
	public ArrayList<Order> splitOrderForFile(String str){
		ArrayList<Order> orders = new ArrayList<Order>();
		if(str == null || str.trim().isEmpty()) return null;

		String[] split = str.split("/");
		for(String s : split) {
			String code = s.trim();
			Order order = findOrder(code);
			if(order != null) {
				orders.add(order);
			}else {
            	return null;
			}
		}
		return orders;
	}
	
	public ArrayList<String> codeNameManager(String taxiCode){
		ArrayList<String> codeAndName = new ArrayList<String>();
		
		for(Manager manager : system.getManagers()) {
			for(Taxi taxi : manager.getTaxis()) {
				if(taxi.getCode().equals(taxiCode)) {
					String codeMan = manager.getId();
					String nameMan = manager.getName();
					codeAndName.add(codeMan + ": " + nameMan);
				}
			}
		}
		return codeAndName;
	}
}