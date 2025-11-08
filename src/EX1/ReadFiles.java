package EX1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JOptionPane;

public class ReadFiles {
	//Fields
	private SystemDataBase system;
	private Service service;
	//constructor
	public ReadFiles(SystemDataBase system, Service service) {
		this.system = system;
		this.service = service;
	}
	//tasks of take from the file and enter to the system for manager and customer arrays
	public void readManagerFromFile() {
		BufferedReader reader = null;
		try {
		reader = new BufferedReader(new FileReader("data/SystemManagers.txt"));
		String line;
		int lineNum = 0;
		int cnt = 0;
		int empDetLine = 0;
		ArrayList<String> validLines = new ArrayList<String>();
		ArrayList<String> errorsMessages = new ArrayList<String>();
		//check the lines and if they are valid 
		while ((line = reader.readLine()) != null) {
			lineNum++;
			line = line.trim();
			if(line.isEmpty()) {
				continue;
			}
			
			String[] parts = line.split(",",-1);
			if(parts.length != 6 && parts.length != 8) {//according to the mission, if one of the lines is not valid the file is not valid
				throw new IOException("Invalid line in " + lineNum + ". Expected 6 or 8 fields");
			}
			validLines.add(line);
		}
		//after we checked the conditions, we check the parts in the line
		for(String vLine : validLines) {
			empDetLine++;
			String[] parts = vLine.split(",",-1);
			if(parts.length == 6) {//manager line, collect the parts to parameters 
				String idM = parts[0].trim();
				String fNameM = parts[1].trim();
				String lNameM = parts[2].trim();
				String phoneM = parts[3].trim();
				String taxis = parts[4];
				String orders = parts[5];
				//make array lists and checked if the parts is not empty
				ArrayList<Taxi> manTaxis = new ArrayList<Taxi>();
				ArrayList<Order> manOrds = new ArrayList<Order>();
				
				if(!taxis.isEmpty() && service.splitTaxiForFile(taxis) != null) {
					manTaxis = service.splitTaxiForFile(taxis);
				}	
				
				if(!orders.isEmpty() && service.splitOrderForFile(orders) != null) {
					manOrds = service.splitOrderForFile(orders);
				}
				//make an instance of manager and check the parameters, if they are valid we add the manager to the system
				Manager manFile = new Manager(idM, fNameM, lNameM, phoneM, manTaxis, manOrds);
				if(service.onlyNumbers(idM) && service.onlyLetters(fNameM) && service.onlyLetters(lNameM) && service.onlyNumbers(phoneM)) {
					if(!service.managerExist(manFile)) {
						system.addManager(manFile);
						cnt++;
					}else {//add wrong message to the array of error message
						errorsMessages.add("The manager " + fNameM + " with ID: " + idM + " is already exist (by code), and not added to the array");
					}
				}else {
					errorsMessages.add("One of the details in line: " + empDetLine + " is incorrect, this manager is not add");
				}
			}else if(parts.length == 8) {//super manager line, collect the parts to parameters 
				String idSM = parts[0].trim();
				String fNameSM = parts[1].trim();
				String lNameSM = parts[2].trim();
				String phoneSM = parts[3].trim();
				String usernameSM = parts[4].trim();
				String passwordSM = parts[5].trim();
				String taxis = parts[6];
				String orders = parts[7];
				//make array lists and checked if the parts is not empty
				ArrayList<Taxi> manTaxis = new ArrayList<Taxi>();
				ArrayList<Order> manOrds = new ArrayList<Order>();
				
				if(!taxis.isEmpty() && service.splitTaxiForFile(taxis) != null) {
					manTaxis = service.splitTaxiForFile(taxis);
				}	
				
				if(!orders.isEmpty() && service.splitOrderForFile(orders) != null) {
					manOrds = service.splitOrderForFile(orders);
				}
				//make an instance of manager and check the parameters, if they are valid we add the manager to the system
				SuperManager smFile = new SuperManager(idSM, fNameSM, lNameSM, phoneSM, manTaxis, manOrds, usernameSM, passwordSM);
				if(service.onlyNumbers(idSM) && service.onlyLetters(fNameSM) && service.onlyLetters(lNameSM) && service.onlyNumbers(phoneSM)) {
					if(!service.managerExist(smFile)) {
						system.addManager(smFile);
						cnt++;
					}else {//add wrong message to the array of error message
						errorsMessages.add("The manager " + fNameSM + " with ID: " + idSM + " is already exist (by code), and not added to the array");
					}
				}else {
					errorsMessages.add("One of the details in line: " + empDetLine + " is incorrect");
				}
			}
		}
		if(!errorsMessages.isEmpty()) {//return in one message the errors in the file (if there is)
			String messages = String.join("\n", errorsMessages);
			JOptionPane.showMessageDialog(null, "Some managers were not added:\n " + messages);
		}
		
		if(cnt > 0) JOptionPane.showMessageDialog(null, cnt + " Managers were added successfully");//successful message
	//catches and finally close the file	
	}catch(FileNotFoundException ex) {
		JOptionPane.showMessageDialog(null, "File not found");
	}catch(IOException ex) {
		JOptionPane.showMessageDialog(null, "Error in reading file: " + ex.getMessage());
	}finally {
		try {
			if(reader != null) {
				reader.close();
				}
		}catch (IOException e) {}
	}
	}
	
	public void readCustomerFromFile() {
		BufferedReader reader = null;
		try {
		reader = new BufferedReader(new FileReader("data/members.txt"));
		String line;
		int lineNum = 0;
		int cnt = 0;
		int empDetLine = 0;
		ArrayList<String> validLines = new ArrayList<String>();
		ArrayList<String> errorsMessages = new ArrayList<String>();
		//check the lines and if they are valid 
		while ((line = reader.readLine()) != null) {
			lineNum++;
			line = line.trim();
			if(line.isEmpty()) {
				continue;
			}
			
			String[] parts = line.split(",");
			if(parts.length != 5) {//according to the mission, if one of the lines is not valid the file is not valid
				throw new IOException("Invalid line in " + lineNum + ". Expected 5 fields");
			}
			validLines.add(line);
		}
		//after we checked the conditions, we check the parts in the line
		for(String vLine : validLines) {
			empDetLine++;
			String[] parts = vLine.split(",");
			String codeC = parts[0].trim();
			String fNameC = parts[1].trim();
			String lNameC = parts[2].trim();
			String adr = parts[3].trim();
			String[] address = adr.split("/");
			if(address.length != 3) {
				errorsMessages.add("One of the details in line: " + empDetLine + " is incorrect");
				continue;
			}
			String city = address[0].trim();
			String street = address[1].trim(); 
			String apartNum = address[2].trim(); 
			String phoneC = parts[4].trim();
			//make an instance of customer and check the parameters, if they are valid we add the customer to the system	
			Customer custFile= new Customer(codeC, fNameC, lNameC, address, phoneC);
			if(service.onlyNumbers(codeC) && service.onlyLetters(fNameC) && service.onlyLetters(lNameC) && service.onlyNumbers(phoneC)
				&& service.onlyLetters(city) && service.onlyLetters(street) && service.onlyNumbers(apartNum)) {
				if(service.findCustomer(custFile.getcode()) == null) {
					system.addCustomer(custFile);//add the customer for the arrays
					system.getCusCodeAndTaxi().put(codeC, new ArrayList<Taxi>());
					cnt++;
				}else {//add wrong message to the array of error message
					errorsMessages.add("The customer " + fNameC + " with ID: " + codeC + " is already exist (by code), and not added to the array");
				}
			}else {
				errorsMessages.add("One of the details in line: " + empDetLine + " is incorrect, this customer is not add");
			}
		}
		if(!errorsMessages.isEmpty()) {//return in one message the errors in the file (if there is)
			String messages = String.join("\n", errorsMessages);
			JOptionPane.showMessageDialog(null, "Some customers were not added:\n " + messages);
		}
		
		if(cnt > 0) JOptionPane.showMessageDialog(null, cnt + " Customers were added successfully");//successful message
	//catches and finally that closed the file	
	}catch(FileNotFoundException ex) {
		JOptionPane.showMessageDialog(null, "File not found");
	}catch(IOException ex) {
		JOptionPane.showMessageDialog(null, "Error in reading file: " + ex.getMessage());
	}finally {
		try {
			if(reader != null) {
				reader.close();
				}
		}catch (IOException e) {}
		}
	}
	//functions that download the arrays to the files
	public void managersToFile() {
		BufferedWriter writer = null;
		try {
			writer = new BufferedWriter(new FileWriter("data/SystemManagers.txt"));//writer to the manager file
			//sorted by ID
			List<Manager> managers = system.getManagers().stream()
			.sorted((m1,m2) -> m1.getId().compareTo(m2.getId()))
			.collect(Collectors.toList());
			//take the parameters of the managers
			for(Manager man : managers) {
				if(man instanceof SuperManager) {//parameters if the manager is Super
				ArrayList<String> taxCode = new ArrayList<String>();
				ArrayList<String> ordCode = new ArrayList<String>();
				for(Taxi t : man.getTaxis()) {
					taxCode.add(t.getCode());
				}
				for(Order o : man.getOrders()) {
					ordCode.add(o.getCode());
				}
				//update in the file
				writer.write(man.getId() + ", " + man.getName() + ", " + man.getFamily() + ", " + 
				man.getPhone() + ", " + ((SuperManager)man).getUsername() + ", " + ((SuperManager)man).getPassword() + ", " 
				+ String.join("/", taxCode) + ", " + String.join("/", ordCode) + "\r\n");
				}else {//parameters if the manager is regular
					ArrayList<String> taxCode = new ArrayList<String>();
					ArrayList<String> ordCode = new ArrayList<String>();
					for(Taxi t : man.getTaxis()) {
						taxCode.add(t.getCode());
					}
					for(Order o : man.getOrders()) {
						ordCode.add(o.getCode());
					}
					//update in the file
					writer.write(man.getId() + ", " + man.getName() + ", " + man.getFamily() + ", " + 
					man.getPhone() + ", " + String.join("/", taxCode) + ", " + String.join("/", ordCode) + "\r\n");
				}
			}
			JOptionPane.showMessageDialog(null, "Managers were added successfully to the file");
		//catches and finally that closed the file		
		}catch(IOException ex) {
			JOptionPane.showMessageDialog(null, "Error writing in file: " + ex.getMessage());
		}finally {
		try {
			if(writer != null) writer.close();
		}catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Error writing in file: " + e.getMessage());
		}
		}
	}
	
	public void customersToFile() {
		BufferedWriter writer = null;
		try {
			writer = new BufferedWriter(new FileWriter("data/members.txt"));//writer to the customer file
			//sorted by family name
			List<Customer> customers = system.getCustomers().stream()
			.sorted((c1,c2) -> c1.getfamily().compareTo(c2.getfamily()))
			.collect(Collectors.toList());
			for(Customer cust : customers) {//update in the file
				writer.write(cust.getcode() + ", " + cust.getFirstName() + ", " + cust.getfamily() + ", " + 
				String.join("/", cust.getAddress()) + ", " + cust.getPhone() + "\r\n");
			}
			
			JOptionPane.showMessageDialog(null, "Customers were added successfully to the file");
		//catches and finally that closed the file		
		}catch(IOException ex) {
			JOptionPane.showMessageDialog(null, "Error writing in file: " + ex.getMessage());
		}finally {
		try {
			if(writer != null) writer.close();
		}catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Error writing in file: " + e.getMessage());
		}
		}
	}
	
	public void ordersToFile() {
		BufferedWriter writer = null;
		try {
			writer = new BufferedWriter(new FileWriter("data/orders.txt"));//writer to the order file
			//sorted by code
			List<Order> orders = system.getOrders().stream()
			.sorted((o1,o2) -> o1.getCode().compareTo(o2.getCode()))
			.collect(Collectors.toList());
			
			for(Order ord : orders) {//update in the file
				writer.write(ord.getCode() + ", Customer code: " + ord.getCustomerCode() + ", Taxi (by code): " + ord.getTaxi().getCode() + ", " + ord.getManagerId()
				+ ", " + ord.getDateTime() + ", " + ord.getPrice() + "\r\n");
			}
			
			JOptionPane.showMessageDialog(null, "Orders were added successfully to the file");
		//catches and finally that closed the file		
		}catch(IOException ex) {
			JOptionPane.showMessageDialog(null, "Error writing in file: " + ex.getMessage());
		}finally {
		try {
			if(writer != null) writer.close();
		}catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Error writing in file: " + e.getMessage());
		}
		}
	}
	
	public void taxisToFile() {
		BufferedWriter writer = null;
		try {
			writer = new BufferedWriter(new FileWriter("data/taxis.txt"));//writer to the taxi file
			//sorted by code
			List<Taxi> taxis = system.getTaxis().stream()
			.sorted((t1,t2) -> t1.getCode().compareTo(t2.getCode()))
			.collect(Collectors.toList());
			for(Taxi taxi : taxis) {//update in the file, according to the instance
				if(taxi instanceof ExpressTaxi) {
					ExpressTaxi exTax = (ExpressTaxi)taxi;
					writer.write(exTax.getCode() + ", " + exTax.isAvailable() + ", " + exTax.getBasePrice() + ", " +
					exTax.getExtraCharge() + ", " + exTax.isUrban() + "\r\n");
				}else if(taxi instanceof InterCityTaxi) {
					InterCityTaxi interTax = (InterCityTaxi)taxi;
					writer.write(interTax.getCode() + ", " + interTax.isAvailable() + ", " + interTax.getBasePrice() + ", " +
						String.join("/", interTax.getCities()) + ", " + interTax.getExtraCharge() + ", " + interTax.getMaxHours() + "\r\n");
				}else {
					writer.write(taxi.getCode() + ", " + taxi.isAvailable() + ", " + taxi.getBasePrice() + "\r\n");
				}
				//make check with helper function in the service class
				List<String> managerList = service.codeNameManager(taxi.getCode());
				if(!managerList.isEmpty()) {
					String codeAndName = String.join(", ", managerList);
					writer.write(codeAndName + "\r\n");
				}else {
					writer.write("\r\n");
				}
			}
			
			JOptionPane.showMessageDialog(null, "Taxis were added successfully to the file");
		//catches and finally that closed the file		
		}catch(IOException ex) {
			JOptionPane.showMessageDialog(null, "Error writing in file: " + ex.getMessage());
		}finally {
		try {
			if(writer != null) writer.close();
		}catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Error writing in file: " + e.getMessage());
		}
		}
	}
}