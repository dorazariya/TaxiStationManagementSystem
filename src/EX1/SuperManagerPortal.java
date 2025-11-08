package EX1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.Choice;
import java.awt.Component;

public class SuperManagerPortal extends JFrame{
	//Fields
	private static final long serialVersionUID = 1L;
	private JPanel superManagerPort; 
	private JMenuBar menuBar = new JMenuBar();
	private JMenu addMenu = new JMenu("Add");
	private JMenu removeMenu = new JMenu("Remove");
	private JMenu filesMenu = new JMenu("Files and Data");
	private JLabel lblTitle = new JLabel("Add Customer");
	private JButton btnSubmit = new JButton("Submit");
	private JButton btnCustomersTable = new JButton("Show Customer's");
	private JButton btnManagerTable = new JButton("Show Manager's");
	private JButton btnTaxisTable = new JButton("Show Taxi's");
	private JLabel lblOptions = new JLabel("Choose option:");
	private	Choice choiceManager = new Choice();
	private Choice choiceTaxi = new Choice();
	private JMenuItem addCustomer = new JMenuItem("Customer");
	private JMenuItem addManager = new JMenuItem("Manager");
	private JMenuItem addTaxi = new JMenuItem("Taxi");
	private JMenuItem addStation = new JMenuItem("Station");
	private JMenuItem addTaxiToMan = new JMenuItem("TaxiToManager");
	private JMenuItem removeCustomer = new JMenuItem("Customer");
	private JMenuItem removeManager = new JMenuItem("Manager");
	private JMenuItem removeTaxi = new JMenuItem("Taxi");
	private JMenuItem removeStation = new JMenuItem("Station");
	private JMenuItem removeOrder = new JMenuItem("Order");
	private JMenuItem updateData = new JMenuItem("UpdateData");
	private Map<String, Component> fields = new HashMap<String, Component>();
	private ArrayList<JLabel> lables = new ArrayList<JLabel>();
	private ArrayList<JButton> btns = new ArrayList<JButton>();
	private SystemDataBase system;
	private Service service;

	/**
	 * Create the frame.
	 */
	public SuperManagerPortal(SystemDataBase system, Service service) {
		super("SuperManagerPortal");
		this.system = system;
		this.service = service;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 550);
		superManagerPort = new JPanel();
		superManagerPort.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(superManagerPort);
		superManagerPort.setLayout(null);
		
		//Update the menu bar
		menuBar.setBounds(0, 0, 600, 21);
		superManagerPort.add(menuBar);
		menuBar.add(addMenu); 
		menuBar.add(removeMenu);
		menuBar.add(filesMenu);
		
		lblTitle.setBounds(263, 40, 159, 13);
		superManagerPort.add(lblTitle);
		
		//Buttons
		btnSubmit.setBounds(10, 441, 105, 21);
		superManagerPort.add(btnSubmit);
		
		btnCustomersTable.setBounds(137, 441, 142, 21);
		superManagerPort.add(btnCustomersTable);
		
		btnManagerTable.setBounds(300, 441, 142, 21);
		superManagerPort.add(btnManagerTable);
		
		btnTaxisTable.setBounds(463, 441, 113, 21);
		superManagerPort.add(btnTaxisTable);
		
		//Choice options
		lblOptions.setBounds(48, 180, 100, 13);
		superManagerPort.add(lblOptions);
		lblOptions.setVisible(false);
		
		choiceManager.setBounds(38, 200, 105, 18);
		superManagerPort.add(choiceManager);
		choiceManager.add("SuperManager");
		choiceManager.add("Manager");
		choiceManager.select(0);
		choiceManager.setVisible(false);
		
		choiceTaxi.setBounds(38, 200, 105, 18);
		superManagerPort.add(choiceTaxi);
		choiceTaxi.add("Regular");
		choiceTaxi.add("Express");
		choiceTaxi.add("InterCity");
		choiceTaxi.select(0);
		choiceTaxi.setVisible(false);
		
		labelForAdd("Customer");
		
		ActionListener addMenuChoices = new ActionListener() {
			//update components in the screen by the menu who choice, use with helper function
			@Override
			public void actionPerformed(ActionEvent e) {
				String str = e.getActionCommand();
				if(str.equals("Customer")){
					labelForAdd("Customer");
					lblTitle.setText("Add Customer");
					lblOptions.setVisible(false);
					choiceTaxi.setVisible(false);
					choiceManager.setVisible(false);
				}
				if(str.equals("Manager")) {
					String choice = choiceManager.getSelectedItem();
					labelForAdd(choice);
					lblTitle.setText("Add Manager");
					lblOptions.setVisible(true);
					choiceTaxi.setVisible(false);
					choiceManager.setVisible(true);
					choiceManager.addItemListener(new ItemListener() {
						
						@Override
						public void itemStateChanged(ItemEvent e) {
							String str = choiceManager.getSelectedItem();
							labelForAdd(str);
						}
					});
				}
				if(str.equals("Taxi")) {
					String choice = choiceTaxi.getSelectedItem();
					labelForAdd(choice);
					lblTitle.setText("Add Taxi");
					lblOptions.setVisible(true);
					choiceTaxi.setVisible(true);
					choiceManager.setVisible(false);
					
					choiceTaxi.addItemListener(new ItemListener() {
						
						@Override
						public void itemStateChanged(ItemEvent e) {
							String str = choiceTaxi.getSelectedItem();
							labelForAdd(str);
							if(str.equals("InterCity")) {
								JOptionPane.showMessageDialog(null, "In Cities textfield use with / between them.\n Example:Haifa/Hadera");
							}
						}
					});
				}
				if(str.equals("Station")){
					labelForAdd("Station");
					lblTitle.setText("Add Station");
					lblOptions.setVisible(false);
					choiceTaxi.setVisible(false);
					choiceManager.setVisible(false);
					JOptionPane.showMessageDialog(null, "In Taxis textfield, write codes of taxis. \n use with / between them. Example:123/456");
				}
				if(str.equals("TaxiToManager")){
					labelForAdd("TaxiToManager");
					lblTitle.setText("Add Taxi To Manager");
					lblOptions.setVisible(false);
					choiceTaxi.setVisible(false);
					choiceManager.setVisible(false);
				}
				
			}
		};
			
		ActionListener removeMenuChoices = new ActionListener() {
			//update components in the screen by the menu who choice, use with helper function
			@Override
			public void actionPerformed(ActionEvent e) {
				String str = e.getActionCommand();
				labelForRemove(str);
				lblTitle.setText("Remove " + str);
				lblOptions.setVisible(false);
				choiceTaxi.setVisible(false);
				choiceManager.setVisible(false);
			}
		};
		
		updateData.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				labelForAdd("UpdateData");
			}
		});
		
		//Make the action the clicked 
		addCustomer.setActionCommand("Customer");
		addCustomer.addActionListener(addMenuChoices);
		addMenu.add(addCustomer);
		
		addManager.setActionCommand("Manager");
		addManager.addActionListener(addMenuChoices);
		addMenu.add(addManager);
		
		addTaxi.setActionCommand("Taxi");
		addTaxi.addActionListener(addMenuChoices);
		addMenu.add(addTaxi);
		
		addStation.setActionCommand("Station");
		addStation.addActionListener(addMenuChoices);
		addMenu.add(addStation);
		
		addTaxiToMan.setActionCommand("TaxiToManager");
		addTaxiToMan.addActionListener(addMenuChoices);
		addMenu.add(addTaxiToMan);
		
		removeCustomer.setActionCommand("Customer");
		removeCustomer.addActionListener(removeMenuChoices);
		removeMenu.add(removeCustomer);
		
		removeManager.setActionCommand("Manager");
		removeManager.addActionListener(removeMenuChoices);
		removeMenu.add(removeManager);
		
		removeTaxi.setActionCommand("Taxi");
		removeTaxi.addActionListener(removeMenuChoices);
		removeMenu.add(removeTaxi);
		
		removeStation.setActionCommand("Station");
		removeStation.addActionListener(removeMenuChoices);
		removeMenu.add(removeStation);
		
		removeOrder.setActionCommand("Order");
		removeOrder.addActionListener(removeMenuChoices);
		removeMenu.add(removeOrder);
		
		updateData.setActionCommand("UpdateData");
		updateData.addActionListener(addMenuChoices);
		filesMenu.add(updateData);
		
		btnSubmit.addActionListener(new ActionListener() {
			//check
			@Override
			public void actionPerformed(ActionEvent e) {
				String tlt = lblTitle.getText();
				if(tlt.contains("Add")) {
				addDetails(tlt);
				}else if(tlt.contains("Remove")) {
					removeDet(tlt);
				}
			}
		});
		//buttons of the tables that we need in the task, create the relevant parameters in the table according to option the choose
		btnCustomersTable.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Comparator<Customer> compFamily = Comparator.comparing(Customer::getfamily);
				
				ArrayList<Customer> customers = new ArrayList<Customer>(system.getCustomers());
				customers.sort(compFamily);
				
				String headers[] = new String[5];
				headers[0] = "Code";
				headers[1] = "First Name";
				headers[2] = "Family";
				headers[3] = "Address";
				headers[4] = "Phone";
				
				String data[][] = new String[customers.size()][5];
				for(int k = 0; k < customers.size(); k++) {
					Customer cus = customers.get(k);
					String[] adr = cus.getAddress();
					data[k][0] = cus.getcode();
					data[k][1] = cus.getFirstName();
					data[k][2] = cus.getfamily();
					data[k][3] = adr[0] + ", " + adr[1] + ", " + adr[2];
					data[k][4] = cus.getPhone();
				}
				showTable(data, headers, "Customer's Table");
			}
		});
		
		btnManagerTable.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Comparator<Manager> compFamily = Comparator.comparing(Manager::getName);
				
				ArrayList<Manager> managers = new ArrayList<Manager>(system.getManagers());
				managers.sort(compFamily);
				
				String headers[] = new String[8];
				headers[0] = "ID";
				headers[1] = "Name";
				headers[2] = "Family";
				headers[3] = "Phone";
				headers[4] = "Taxis";
				headers[5] = "Orders";
				headers[6] = "UserName";
				headers[7] = "Password";
				
				String data[][] = new String[managers.size()][8];
				for(int k = 0; k < managers.size(); k++) {
					Manager man = managers.get(k);
					String taxiDet = man.getTaxis().stream().map(t -> t.getClass().getSimpleName() + ":" + t.getCode()).collect(Collectors.joining("/"));
					String orderDet = man.getOrders().stream().map(o -> o.getCode()).collect(Collectors.joining("/"));
					data[k][0] = man.getId();
					data[k][1] = man.getName();
					data[k][2] = man.getFamily();
					data[k][3] = man.getPhone();
					data[k][4] = taxiDet;
					data[k][5] = orderDet;
					data[k][6] = "";
					data[k][7] = "";
					
					if(man instanceof SuperManager) {
					data[k][6] = ((SuperManager) man).getUsername();
					data[k][7] = ((SuperManager) man).getPassword();
					}
				}
				showTable(data, headers, "Manager's Table");
			}
		});
		
		btnTaxisTable.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Comparator<Taxi> compFamily = Comparator.comparing(Taxi::getCode);
				
				ArrayList<Taxi> taxis = new ArrayList<Taxi>(system.getTaxis());
				taxis.sort(compFamily);
				
				String headers[] = new String[8];
				headers[0] = "Type";
				headers[1] = "Code";
				headers[2] = "Available";
				headers[3] = "Base Price";
				headers[4] = "Extra Charge";
				headers[5] = "Is Urban";
				headers[6] = "Cities";
				headers[7] = "Max Hours";
				
				
				String data[][] = new String[taxis.size()][8];
				for(int k = 0; k < taxis.size(); k++) {
					Taxi taxi = taxis.get(k);
					data[k][0] = taxi.getClass().getSimpleName();
					data[k][1] = taxi.getCode();
					data[k][2] = String.valueOf(taxi.isAvailable());
					data[k][3] = String.valueOf(taxi.getBasePrice());
					data[k][4] = "";
					data[k][5] = "";
					data[k][6] = "";
					data[k][7] = "";
					
					if(taxi instanceof ExpressTaxi) {
						data[k][4] = String.valueOf(((ExpressTaxi) taxi).getExtraCharge());
						data[k][5] = String.valueOf(((ExpressTaxi) taxi).isUrban());
					}else if (taxi instanceof InterCityTaxi) {
						data[k][4] = String.valueOf(((InterCityTaxi) taxi).getExtraCharge());
						data[k][6] = String.join("/", ((InterCityTaxi) taxi).getCities());
						data[k][7] = String.valueOf(((InterCityTaxi) taxi).getMaxHours());
					}
					
				}
				showTable(data, headers, "Taxi's Table");
			}
		});
	}
	//help with show the tables of the mission in the screen
	public void showTable(String[][] data, String[] headers, String tlt) {
		JFrame tabFrame = new JFrame("SuperManager Portal");
		tabFrame.setVisible(true);
		tabFrame.setBounds(100, 100, 600, 350);
		JPanel tabPanel = new JPanel();
		tabPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		tabFrame.setContentPane(tabPanel);
		tabPanel.setLayout(null);
		
		JLabel tltTab = new JLabel(tlt);
		tltTab.setBounds(200, 10, 150, 15);
		tabPanel.add(tltTab);
		
		JTable table = new JTable(data, headers);
		JScrollPane scrollp = new JScrollPane(table);
		scrollp.setBounds(10, 50, 500, 270);
		tabPanel.add(scrollp);
	}
	//helper function that change the components in the screen according to the choice
	public void labelForAdd(String str) {
		for(Component com : fields.values()) {
			superManagerPort.remove(com);
		}
		for(JLabel l : lables) {
			superManagerPort.remove(l);
		}
		for(JButton b : btns) {
			superManagerPort.remove(b);
		}
		fields.clear();
		lables.clear();
		btns.clear();
		
		String[] labelFields = switch (str) {
		case "Customer" -> new String[] {"First name:", "Last Name:", "Code:", "City:", "Street:", "Apartment number:", "Phone number:"};
		case "SuperManager" -> new String[] {"First name:", "Last Name:", "ID:", "UserName:", "Password:", "Phone number:"};
		case "Manager" -> new String[] {"First name:", "Last Name:", "ID:", "Phone number:"};
		case "Regular" -> new String[] {"Code:", "Base Price:"};
		case "Express" -> new String[] {"Code:", "Base Price:", "Is Urban:", "Extra Charge:"};
		case "InterCity" -> new String[] {"Code:", "Base Price:", "Cities:", "Extra Charge:", "Max Hours (1-24):"};
		case "Station" -> new String[] {"Name:", "Taxis:"};
		case "TaxiToManager" -> new String[] {"Manager ID:", "Taxi Code:"};
		case "UpdateData"-> new String[] {"Btn"};
		default -> new String[] {};
			};
			
		int y = 80;
		for(String s : labelFields) {
			if(s.equals("Btn")) {//buttons to the to make connect with read file class
				choiceManager.setVisible(false);
				choiceTaxi.setVisible(false);
				lblOptions.setVisible(false);
				
				ReadFiles rf = new ReadFiles(system, service);
				lblTitle.setText("Update Data");
				
				JButton btnAddManager = new JButton("Add Managers");
				btnAddManager.setBounds(150, 150, 142, 21);
				superManagerPort.add(btnAddManager);
				btns.add(btnAddManager);
				btnAddManager.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						rf.readManagerFromFile();
					}
				});
				
				JButton btnAddCustomer = new JButton("Add Customers");
				btnAddCustomer.setBounds(150, 180, 142, 21);
				superManagerPort.add(btnAddCustomer);
				btns.add(btnAddCustomer);
				btnAddCustomer.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						rf.readCustomerFromFile();
					}
				});
				
				JButton btnManagerToFile = new JButton("Managers To File");
				btnManagerToFile.setBounds(150, 210, 142, 21);
				superManagerPort.add(btnManagerToFile);
				btns.add(btnManagerToFile);
				btnManagerToFile.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						rf.managersToFile();
					}
				});
				
				JButton btnCustomerToFile = new JButton("Customers To File");
				btnCustomerToFile.setBounds(330, 150, 150, 21);
				superManagerPort.add(btnCustomerToFile);
				btns.add(btnCustomerToFile);
				btnCustomerToFile.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						rf.customersToFile();
					}
				});
				
				JButton btnOrderToFile = new JButton("Orders To File");
				btnOrderToFile.setBounds(330, 180, 150, 21);
				superManagerPort.add(btnOrderToFile);
				btns.add(btnOrderToFile);
				btnOrderToFile.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						rf.ordersToFile();
					}
				});
				
				JButton btnTaxiToFile = new JButton("Taxis To File");
				btnTaxiToFile.setBounds(330, 210, 150, 21);
				superManagerPort.add(btnTaxiToFile);
				btns.add(btnTaxiToFile);
				btnTaxiToFile.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						rf.taxisToFile();
					}
				});
				
				superManagerPort.revalidate();
				superManagerPort.repaint();
				return;
			}
			
			JLabel lbl = new JLabel(s);
			lbl.setBounds(208, y, 110, 13);
			superManagerPort.add(lbl);
			lables.add(lbl);
			
			if(s.equals("Is Urban:")) {
				Choice choiceBool = new Choice();
				choiceBool.setBounds(334, y, 96, 19);
				choiceBool.add("true");
				choiceBool.add("false");
				superManagerPort.add(choiceBool);
				fields.put(s, choiceBool);
			}else {
			JTextField textF = new JTextField();
			textF.setBounds(334, y, 96, 19);
			superManagerPort.add(textF);
			fields.put(s, textF);
			}
			y += 50;
		}
		
		superManagerPort.revalidate();
		superManagerPort.repaint();
		}
	//helper function that change the components in the screen according to the choice
	public void labelForRemove(String str) {
		for(Component c : fields.values()) {
			superManagerPort.remove(c);
		}
		for(JLabel l : lables) {
			superManagerPort.remove(l);
		}
		for(JButton b : btns) {
			superManagerPort.remove(b);
		}
		fields.clear();
		lables.clear();
		btns.clear();
		
		String label = switch (str) {
		case "Customer","Taxi","Order" -> "Code:";
		case "Manager" -> "ID:";
		case "Station" -> "Name:";
		default -> "";
			};
			
		JLabel lbl = new JLabel(label);
		lbl.setBounds(208, 100, 110, 13);
		superManagerPort.add(lbl);
		lables.add(lbl);
			
		JTextField textF = new JTextField();
		textF.setBounds(334, 100, 96, 19);
		superManagerPort.add(textF);
		fields.put(label, textF);
		
		superManagerPort.revalidate();
		superManagerPort.repaint();
		}
	
	public void addDetails(String tlt) {
		try {
		switch (tlt) {
		case "Add Customer"://check the texts and check them if they valid
			String fNameC = getText("First name:");
			String lNameC = getText("Last Name:");
			String codeC = getText("Code:");
			String city = getText("City:");
			String street = getText("Street:");
			String apt = getText("Apartment number:");
			String phoneC = getText("Phone number:");
			
			if(service.onlyLetters(fNameC) && service.onlyLetters(lNameC) && service.onlyNumbers(codeC) &&
				service.onlyLetters(city) && service.onlyLetters(street) && service.onlyNumbers(apt) && service.onlyNumbers(phoneC)) {
				if(service.findCustomer(codeC) == null) {
					String[] address = new String[3];
					address[0] = city;
					address[1] = street;		
					address[2] = apt; 
					
					Customer newCustomer = new Customer(codeC, fNameC, lNameC, address, phoneC); //create a new customer
					
					system.addCustomer(newCustomer);//add the customer for the arrays
					system.getCusCodeAndTaxi().put(codeC, new ArrayList<Taxi>());
					
					JOptionPane.showMessageDialog(this, "Your customer add successfully!");
					clearFields();
				}else {
					JOptionPane.showMessageDialog(this, "This Customer is already exist (by code)");
				}
			}else {
				JOptionPane.showMessageDialog(this, "One of the details is incorrect");
			}
		break;	
		
		case "Add Manager":
			String option = choiceManager.getSelectedItem();
			if(option.equals("Manager")) {//check the texts and check them if they valid
				String fNameM = getText("First name:");
				String lNameM = getText("Last Name:");
				String codeM = getText("ID:");
				String phoneM = getText("Phone number:");
				if(service.onlyLetters(fNameM) && service.onlyLetters(lNameM) && service.onlyNumbers(codeM) && service.onlyNumbers(phoneM)) {
					if(service.findManager(codeM) == null) { 
						Manager newManager = new Manager(codeM, fNameM, lNameM, phoneM, new ArrayList<Taxi>(), new ArrayList<Order>());//create a new manager
						system.addManager(newManager);//add the manager to the array
						
						JOptionPane.showMessageDialog(this, "Your manager add successfully!");
						clearFields();
					}else {
						JOptionPane.showMessageDialog(this, "This manager is already exist (by code)");
					}
				}else {
					JOptionPane.showMessageDialog(this, "One of the details is incorrect");
				}
			}
			if(option.equals("SuperManager")) {//check the texts and check them if they valid
					String fNameSM = getText("First name:");
					String lNameSM = getText("Last Name:");
					String codeSM = getText("ID:");
					String user = getText("UserName:");
					String pass = getText("Password:");
					String phoneSM = getText("Phone number:");
					if(service.onlyLetters(fNameSM) && service.onlyLetters(lNameSM) && service.onlyNumbers(codeSM) && service.onlyNumbers(phoneSM)) {
						if(service.findManager(codeSM) == null) { 
							SuperManager newSuperManager = new SuperManager(codeSM, fNameSM, lNameSM, phoneSM, new ArrayList<Taxi>(), new ArrayList<Order>(), user, pass);//create a new super manager
							system.addManager(newSuperManager);//add the manager to the array
							
							JOptionPane.showMessageDialog(this, "Your manager add successfully!");
							clearFields();
						}else {
							JOptionPane.showMessageDialog(this, "This manager is already exist (by code)");
						}
					}else {
						JOptionPane.showMessageDialog(this, "One of the details is incorrect");
					}	
			}
		break;
		
		case "Add Taxi":
			String choice = choiceTaxi.getSelectedItem();
			if(choice.equals("Regular")) {//check the texts and check them if they valid
					String codeT = getText("Code:");
					String basePrcT = getText("Base Price:");
					if(service.isDouble(basePrcT) && service.onlyNumbers(codeT)) {
						double basePriceT = service.toDouble(basePrcT);
						if(service.findTaxi(codeT) == null) { 
							Taxi newTaxi = new Taxi(codeT, true, basePriceT);//create a new taxi
							system.addTaxi(newTaxi);//add the taxi to array
							
							JOptionPane.showMessageDialog(this, "Your taxi add successfully!");
							clearFields();
						}else {
							JOptionPane.showMessageDialog(this, "This taxi is already exist (by code)");
						}
					}else {
						JOptionPane.showMessageDialog(this, "One of the details incorrect");
					}
			}
			if(choice.equals("Express")) {//check the texts and check them if they valid
					String codeET = getText("Code:");
					String basePrcET = getText("Base Price:");
					String isUrbET = getText("Is Urban:");
					Boolean isUrbanET = Boolean.parseBoolean(isUrbET);
					String exPayET = getText("Extra Charge:");
					if(service.isDouble(basePrcET) && service.isDouble(exPayET) && service.onlyNumbers(codeET)) {
						double basePriceET = service.toDouble(basePrcET);
						double extraPayET = service.toDouble(exPayET);
						if(service.findTaxi(codeET) == null) { 
							ExpressTaxi newExpressTaxi = new ExpressTaxi(codeET, true, basePriceET, extraPayET, isUrbanET);//create a new express taxi
							system.addTaxi(newExpressTaxi);//add the taxi to array
							
							JOptionPane.showMessageDialog(this, "Your taxi add successfully!");
							clearFields();
						}else {
							JOptionPane.showMessageDialog(this, "This taxi is already exist (by code)");
						}
					}else {
						JOptionPane.showMessageDialog(this, "One of the details is incorrect");
					}
			}
			if(choice.equals("InterCity")) {//check the texts and check them if they valid
					String codeICT = getText("Code:");
					String basePrcICT = getText("Base Price:");
					String cities = getText("Cities:");
					String exPayICT = getText("Extra Charge:");
					String maxH = getText("Max Hours (1-24):");
					if(service.isDouble(basePrcICT) && service.isDouble(exPayICT) && service.isDouble(maxH) && service.onlyNumbers(codeICT)) {
						double basePriceICT = service.toDouble(basePrcICT);
						double extraPayICT = service.toDouble(exPayICT);
						double maxHour = service.toDouble(maxH);
					if(maxHour >= 1 && maxHour <= 24) {
						if(service.findTaxi(codeICT) == null) { 
							String[] cityList = service.checkBySplit(cities);
							if(cityList == null) return;
							
							InterCityTaxi newInterCityTaxi = new InterCityTaxi(codeICT, true, basePriceICT, cityList, extraPayICT, maxHour);//create a new inter city taxi
							
							system.addTaxi(newInterCityTaxi);//add the taxi to array
							JOptionPane.showMessageDialog(this, "Your taxi add successfully!");
							clearFields();
						}else {
							JOptionPane.showMessageDialog(this, "This taxi is already exist (by code)");
						}
					}else {
						JOptionPane.showMessageDialog(this, "Max Hours is incorrect");
					}
				}else {
					JOptionPane.showMessageDialog(this, "One of the details is incorrect");
				}
			}
		break;
		
		case "Add Station":
				String name = getText("Name:");
				ArrayList<Taxi> taxis = service.splitTaxiCode(getText("Taxis:"));
				if(service.onlyLetters(name) && service.findStation(name) == null && taxis != null) {//checks parameters
					Station newStation = new Station(name, taxis);
					system.addStation(newStation);//add to the array
					JOptionPane.showMessageDialog(this, "Your station add successfully!");
					clearFields();
				}else {
					JOptionPane.showMessageDialog(this, "One of the details is incorrect/station name is already exist");
				}
		break;
		
		case "Add Taxi To Manager":
				Taxi searchTaxi = service.findTaxi(getText("Taxi Code:"));
				Manager searchManager = service.findManager(getText("Manager ID:"));
				//if they are in lists, we add the taxi to the array of the manager
				if(searchTaxi != null && searchManager != null) {
					Boolean flag = service.isTaxiInManager(searchManager, searchTaxi);
					if(flag) {
						JOptionPane.showMessageDialog(this, "This taxi is already assigned to this manager");
					}else {
						searchManager.getTaxis().add(searchTaxi);
						JOptionPane.showMessageDialog(this, "The taxi " + searchTaxi.getCode() + " is assign to the manager " + searchManager.getId());
						clearFields();
					}
				}else {
					JOptionPane.showMessageDialog(this, "The taxi or manager is not found");//we bring a message if at least one of the parameters is incorrect
				}
		break;	
			}
		}catch(IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}
	
	public void removeDet(String tlt) {
		try {
		switch(tlt) {
		case "Remove Customer":
			//ask for a customer code and make a check that this customer is exist
			Customer remCust = service.findCustomer(getText("Code:"));
			
			if(remCust != null) {//if the customer exist, we remove him from the relevant arrays
				system.removeCustomer(remCust);
				system.getCusCodeAndOrder().remove(remCust.getcode());
				system.getCusCodeAndTaxi().remove(remCust.getcode());
				JOptionPane.showMessageDialog(this, "Your customer remove successfully!");
				clearFields();
			}else {
				JOptionPane.showMessageDialog(this, "This customer was not found, remove failed");
			}
		break;
		
		case "Remove Manager":
			//ask for a manager code and make a check that this manager is exist
			Manager remMan = service.findManager(getText("ID:"));
			
			if(remMan != null) {//if the manager exist, we remove him from the relevant array
				system.removeManager(remMan);
				JOptionPane.showMessageDialog(this, "Your manager remove successfully!");
				clearFields();
			}else {
				JOptionPane.showMessageDialog(this, "This manager was not found, remove failed");
			}
		break;
		
		case "Remove Taxi":
			//ask for a taxi code and make a check that this taxi is exist
			Taxi remTaxi = service.findTaxi(getText("Code:"));
			
			if(remTaxi != null) {
				system.removeTaxi(remTaxi);//remove from the array of taxis
			
			//search which manager has the taxi and remove it from him
			for(Manager m : system.getManagers()) {
				ArrayList<Taxi> manTaxis = m.getTaxis();
				for(int i = 0; i < manTaxis.size(); i++) {
					if(manTaxis.get(i).getCode().equals(remTaxi.getCode())) {
						manTaxis.remove(i);
						break;
					}
				}
			}
			
			//search which station has the taxi and remove it from her
			for(Station s : system.getStations()) {
				ArrayList<Taxi> stTaxis = s.getTaxis();
				for(int i = 0; i < stTaxis.size(); i++) {
					if(stTaxis.get(i).getCode().equals(remTaxi.getCode())) {
						stTaxis.remove(i);
						break;
					}
				}
			}
			//search which order has the taxi and remove it from her
			for(Order order : system.getOrders()) {
				if(order.getTaxi() != null && order.getTaxi().getCode().equals(remTaxi.getCode())) {
					String ordNum = order.getCode();
					order.setTaxi(null);//update the status of the taxi in order to null
					JOptionPane.showMessageDialog(this, "Note: The taxi " + remTaxi.getCode() + "\n is removed from the order " 
					+ ordNum + ".\n This order has not taxi");//we bring a massage that may be a problem with the order
				}
			}
			
			//remove from the hashtable 
			for(String code : system.getCusCodeAndTaxi().keySet()) {
				ArrayList<Taxi> cusTaxis = system.getCusCodeAndTaxi().get(code);
				for(int i = 0; i < cusTaxis.size(); i++) {
					if(cusTaxis.get(i).getCode().equals(remTaxi.getCode())) {
						cusTaxis.remove(i);
						break;
					}
				}
			}
			JOptionPane.showMessageDialog(this, "Your taxi remove successfully!");
			clearFields();
			}else {
				JOptionPane.showMessageDialog(this, "This taxi was not found, remove failed");
			}
		break;
		
		case "Remove Station":
			//ask for a station name and make a check that this station is exist
			Station remSta = service.findStation(getText("Name:"));
			
			if(remSta != null) {
				system.removeStation(remSta);//remove from the relevant array
				JOptionPane.showMessageDialog(this, "Your station remove successfully!");
				clearFields();
			}else {
				JOptionPane.showMessageDialog(this, "This station was not found, remove failed");
			}
		break;
		
		case "Remove Order":
			//ask for a order code and make a check that this order is exist
			Order remOrd = service.findOrder(getText("Code:"));
			
			if(remOrd != null) {
				system.removeOrder(remOrd);
				
			//search which manager has the order and remove it from him
			for(Manager m : system.getManagers()) {
				ArrayList<Order> ordMan = m.getOrders();
				for(int i = 0; i < ordMan.size(); i++) {
					Order o = ordMan.get(i);
					if(o != null && o.getCode().equals(remOrd.getCode())) {
						ordMan.remove(i);
						break;
					}
				}
			}
			//search in the hashmap and remove from the customer array
			String cusCode = remOrd.getCustomerCode();
			ArrayList<Order> cusOrd = system.getCusCodeAndOrder().get(cusCode);
			if(cusOrd != null) {
				for(int i = 0; i < cusOrd.size(); i++) {
					Order o = cusOrd.get(i);
					if(o != null && o.getCode().equals(remOrd.getCode())) {
						cusOrd.remove(i);
						break;
					}
				}
			}
			
			if(remOrd.getTaxi() != null) {
				remOrd.getTaxi().setAvailable(true);//update the taxi in order to available
			}
			JOptionPane.showMessageDialog(this, "Your order remove successfully!");
			clearFields();
			}else {
				JOptionPane.showMessageDialog(this, "This order was not found, remove failed");
			}
		break;
		}
	}catch(IllegalArgumentException ex) {
		JOptionPane.showMessageDialog(this, ex.getMessage());
	}
}
	//get the text from the text fields and checked it
	public String getText(String label) {
		Component comp = fields.get(label);
		if(comp instanceof JTextField tf) {
			String value = tf.getText().trim();
			if(value.isEmpty()) {
				throw new IllegalArgumentException("One of the details is empty");
			}
			return value;
			}else if(comp instanceof Choice choice) {
				return choice.getSelectedItem();
		}
		return "";
	}
	//helper function that clear fields
	public void clearFields() {
		for(Component comp : fields.values()) {
			if(comp instanceof JTextField tf) {
				tf.setText("");
			}else if(comp instanceof Choice choice) {
				choice.select(0);
			}
		}
	}
}