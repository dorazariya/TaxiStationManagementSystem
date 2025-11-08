package EX1;

import java.awt.Choice;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;


public class Portal extends JFrame {
	//Fields
	private static final long serialVersionUID = 1L;
	private static Portal frame = new Portal();
	private JPanel contentPane;
	private JTextField textFieldUser;
	private JPasswordField textFieldPass;
	private JLabel lblWelcome = new JLabel("Welcome");
	private JLabel lblUserN = new JLabel("User Name:");
	private JLabel lblPass = new JLabel("Password:");
	private JLabel lblChoicePort = new JLabel("Choose Portal:");
	private Choice choicePort = new Choice();
	private JButton btnLogin = new JButton("Login");
	private Image backgroundImage;
	private Service service;
	private SystemDataBase system;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Portal() {
		super("Taxi Portal");
		backgroundImage = new ImageIcon(getClass().getResource("/picture/taxi.picture.png")).getImage();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(0, 0, 5000, 5000);
		contentPane = new JPanel() {
			@Override
			public void paintComponent(Graphics gr) {
				super.paintComponent(gr);
				if(backgroundImage != null) {
					gr.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
				}
			}
		};
		
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		//data for customer array
		Customer c1 = new Customer("121","Eli","Cohen",new String[]{"Tel Aviv","Alanbi","83" },"0511111111");
		Customer c2 = new Customer("111","Diana","Geva",new String[]{"Tel Aviv","Rupin","7" },"0522222222");
		Customer c3 = new Customer("222","Gal","Bin",new String[]{"Eilat","Dror","45"},"0533333333");
		Customer c4 = new Customer("333","Omer","Algra",new String[]{"Tel Aviv","Shenkin","24" },"0544444444");
		Customer c5 = new Customer("444","Eran","Levi", new String[]{"Netanya","Geva","72"}, "0555555555");
		Customer c6 = new Customer("555","Ran","Chen",new String[]{"Hadera","Pinsker","58"},"0566666666");
		Customer c7 = new Customer("666","Yossi","Eliyahu", new String[]{"Haifa","Boaz","33"},"0577777777");
		Customer c8 = new Customer("777","Dan","Romanovich",new String[]{"Haifa","Tel Hai","14"},"0532323232");
		Customer c9 = new Customer("888","Sofi","Morozov",new String[]{"Jeursalem","Teddy","94"},"0541212121");
		Customer c10 = new Customer("999","Dana","Shua",new String[]{"Ashdod","Habanim","2"},"0501234567");
		Customer[] customer1 = {c1,c2,c3,c4,c5,c6,c7,c8,c9,c10};
				
		//data for taxi array
		Taxi t1 = new Taxi("123",true,20);
		Taxi t2 = new Taxi("234",true,20);
		ExpressTaxi t3 = new ExpressTaxi("345",true,20,10,true);
		ExpressTaxi t4 = new ExpressTaxi("456",true,20,10,true);
		ExpressTaxi t5 = new ExpressTaxi("567",true,20,10,false);
		InterCityTaxi t6 = new InterCityTaxi("678",true,20,new String[]{"Haifa","Hadera","Tel Aviv", "Netanya"}, 5 ,6);
		InterCityTaxi t7 = new InterCityTaxi("789",true,20,new String[]{"Ashdod","Eilat","Jerusalem"} , 5 ,6);
		InterCityTaxi t8 = new InterCityTaxi("246", true,20, new String[]{"Tel Aviv","Haifa","Jerusalem"} , 5 ,6);
		Taxi t9 = new Taxi("369", true, 20);
		Taxi t10 = new Taxi("258", true, 20);
		Taxi t11 = new Taxi("12316",false,20);
		Taxi t12 = new Taxi("23426",false,20);
		ExpressTaxi t13 = new ExpressTaxi("34536",false,20,10,true);
		ExpressTaxi t14 = new ExpressTaxi("45646",false,20,10,true);
		ExpressTaxi t15 = new ExpressTaxi("56756",false,20,10,false);
		InterCityTaxi t16 = new InterCityTaxi("67866",false,20,new String[]{"Hadera","Haifa","Tel Aviv","Netanya"}, 5 ,15);
		InterCityTaxi t17 = new InterCityTaxi("78976",true,20,new String[]{"Ashkelon","Eilat","Beer Sheva", "Ashdod"} , 5 ,15);
		InterCityTaxi t18 = new InterCityTaxi("24689", false,20, new String[]{"Netanya","Haifa","Hadera","Tel Aviv"} , 5 ,15);
		Taxi t19 = new Taxi("36996", false, 20);
		Taxi t20 = new Taxi("25806", false, 20);
		Taxi t21 = new Taxi("1233",true,20);
		Taxi t22 = new Taxi("23421",true,20);
		ExpressTaxi t23 = new ExpressTaxi("3453",true,20,10,true);
		ExpressTaxi t24 = new ExpressTaxi("45654",true,20,10,true);
		ExpressTaxi t25 = new ExpressTaxi("567897",true,20,10,false);
		InterCityTaxi t26 = new InterCityTaxi("678189",true,20,new String[]{"Nahariya","Hadera","Tel Aviv", "Netanya"}, 5 ,6);
		InterCityTaxi t27 = new InterCityTaxi("7894",false,20,new String[]{"Ashdod","Gedara","Acre"} , 5 ,6);
		InterCityTaxi t28 = new InterCityTaxi("2465", false,20, new String[]{"Tel Aviv","Rishon Latzion","Jerusalem"} , 5 ,6);
		ExpressTaxi t29 = new ExpressTaxi("5678",true,20,10,false);
		InterCityTaxi t30 = new InterCityTaxi("6781",true,20,new String[]{"Haifa","Hadera","Tel Aviv", "Netanya"}, 5 ,6);
		Taxi[] taxi1 = {t1,t2,t3,t4,t5,t6,t7,t8,t9,t10,t11,t12,t13,t14,t15
		,t16,t17,t18,t19,t20,t21,t22,t23,t24,t25,t26,t27,t28,t29,t30};
				
		//data for order array
		Order o1 = new Order("147852", "111", t1, "1", LocalDateTime.of(2024, 6, 2, 15, 30), 45);
		Order o2 = new Order("147853", "222", t2, "2", LocalDateTime.of(2024, 7, 30, 20, 45), 15);
		Order o3 = new Order("147855", "333", t3, "3", LocalDateTime.of(2024, 8, 16, 14, 15), 30);
		Order o4 = new Order("147856", "444", t4, "4", LocalDateTime.of(2024, 10, 8, 7, 00), 59);
		Order o5 = new Order("147857", "555", t5, "1", LocalDateTime.of(2024, 11, 25, 10, 00), 100);
		Order o6 = new Order("147858", "666", t6, "5", LocalDateTime.of(2024, 5, 23, 16, 50), 85);
		Order o7 = new Order("147859", "777", t7, "2", LocalDateTime.of(2024, 4, 11, 15, 00), 13);
		Order o8 = new Order("1478521", "111", t8, "1", LocalDateTime.of(2024, 7, 21, 15, 30), 45);
		Order o9 = new Order("1478530", "222", t9, "2", LocalDateTime.of(2024, 7, 30, 20, 45), 15);
		Order o10 = new Order("14785525", "333", t10, "3", LocalDateTime.of(2024, 2, 27, 14, 15), 30);
		Order o11 = new Order("14785654", "444", t11, "4", LocalDateTime.of(2024, 10, 18, 7, 00), 59);
		Order o12 = new Order("14785723", "555", t12, "1", LocalDateTime.of(2024, 1, 25, 10, 00), 100);
		Order o13 = new Order("14785814", "666", t13, "5", LocalDateTime.of(2024, 4, 22, 16, 50), 85);
		Order o14 = new Order("1478597", "777", t14, "2", LocalDateTime.of(2024, 4, 19, 15, 00), 13);
		Order o15 = new Order("1478528", "111", t15, "1", LocalDateTime.of(2024, 6, 22, 15, 30), 45);
		Order o16 = new Order("1478532525", "222", t16, "2", LocalDateTime.of(2024, 9, 26, 20, 45), 15);
		Order o17 = new Order("14785547", "333", t17, "3", LocalDateTime.of(2024, 9, 16, 14, 15), 30);
		Order o18 = new Order("1478568569", "444", t18, "4", LocalDateTime.of(2024, 1, 8, 7, 00), 59);
		Order o19 = new Order("14785700", "555", t19, "1", LocalDateTime.of(2024, 9, 25, 10, 00), 100);
		Order o20 = new Order("147858369", "666", t20, "5", LocalDateTime.of(2024, 3, 23, 16, 50), 85);
		Order o21 = new Order("1478594785", "777", t21, "2", LocalDateTime.of(2024, 2, 11, 15, 00), 13);
		Order o22 = new Order("147852555", "111", t22, "1", LocalDateTime.of(2024, 5, 2, 15, 30), 45);
		Order o23 = new Order("147853666", "222", t23, "2", LocalDateTime.of(2024, 8, 30, 20, 45), 15);
		Order o24 = new Order("147855777", "333", t24, "3", LocalDateTime.of(2024, 8, 16, 14, 15), 30);
		Order o25 = new Order("147856888", "444", t25, "4", LocalDateTime.of(2024, 12, 8, 7, 00), 59);
		Order o26 = new Order("147857999", "555", t26, "1", LocalDateTime.of(2024, 12, 25, 10, 00), 100);
		Order o27 = new Order("147858222", "666", t27, "5", LocalDateTime.of(2024, 6, 23, 16, 50), 85);
		Order o28 = new Order("147859141", "777", t28, "2", LocalDateTime.of(2024, 1, 11, 15, 00), 13);
		Order o29 = new Order("1478584475", "666", t29, "5", LocalDateTime.of(2024, 1, 13, 16, 50), 85);
		Order o30 = new Order("14785902356", "777", t30, "2", LocalDateTime.of(2024, 1, 12, 15, 00), 13);
						
		Order[] orders = {o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15,
		o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30};
		
		//data for manager array
		Manager m1 = new Manager("1","Dor","Azariya","0543322467",new ArrayList<Taxi>(Arrays.asList(t1,t8,t17,t19,t21,t26)),new ArrayList<Order>(Arrays.asList(o1, o7, o8, o10, o12, o29, o30)));
        Manager m2 = new Manager("2","Roni","Shahar","0522242334",new ArrayList<Taxi>(Arrays.asList(t7,t10,t16,t25,t18,t30)),new ArrayList<Order>(Arrays.asList(o2, o9, o11, o13, o15)));
        Manager m3 = new Manager("3","Shira","Ron","0501121333",new ArrayList<Taxi>(Arrays.asList(t5,t9,t13,t22,t27,t20)),new ArrayList<Order>(Arrays.asList(o3, o16, o17, o19, o21)));
	    SuperManager m4 = new SuperManager("4","David","Weismen","0579921453",new ArrayList<Taxi>(Arrays.asList(t2,t3,t12,t24,t29,t15)),new ArrayList<Order>(Arrays.asList(o4, o6, o18, o20, o22)),"system","12345");
        Manager m5 = new Manager("5","Eva","Ido","0513438847",new ArrayList<Taxi>(Arrays.asList(t6,t11,t23,t28,t14,t4)),new ArrayList<Order>(Arrays.asList(o5, o23, o24, o25, o26, o27, o28)));
		        
		Manager [] manager = {m1,m2,m3,m4,m5};
		
		//data for station array
		Station s1 = new Station("Yafo", new ArrayList<Taxi>(Arrays.asList(t1, t4, t22)));
		Station s2 = new Station("Ben Gurioun", new ArrayList<Taxi>(Arrays.asList(t2, t5, t30)));
		Station s3 = new Station("Alumim", new ArrayList<Taxi>(Arrays.asList(t3, t6, t24)));
		Station s4 = new Station("Amidar", new ArrayList<Taxi>(Arrays.asList(t7, t10, t17)));
		Station s5 = new Station("Poleg", new ArrayList<Taxi>(Arrays.asList(t8, t13, t25)));
		Station s6 = new Station("Ein Sara", new ArrayList<Taxi>(Arrays.asList(t23, t26, t27)));
		Station s7 = new Station("Ramat Aviv", new ArrayList<Taxi>(Arrays.asList(t18, t20, t29)));
		Station s8 = new Station("Kfar Shalem", new ArrayList<Taxi>(Arrays.asList(t14, t15, t16)));
		Station s9 = new Station("Glil Yam", new ArrayList<Taxi>(Arrays.asList(t12,  t19, t21)));
		Station s10 = new Station("Mamila", new ArrayList<Taxi>(Arrays.asList(t9, t11, t28)));

		Station[] stations = {s1, s2, s3, s4, s5, s6, s7, s8, s9, s10};
		
		this.system = new SystemDataBase(m4);
		service = new Service(this.system);
		
		//inserting the data of customers into the general
		for(Customer cust : customer1) {
			this.system.getCustomers().add(cust);
		}
		
		//inserting the data of taxis into the general
		for(Taxi t : taxi1) {
			this.system.getTaxis().add(t);
		}
		
		//inserting the data of orders into the general
		for(Order ord : orders) {
			this.system.getOrders().add(ord);
		}

		//inserting the data of managers into the general
		for(Manager man : manager) {
			this.system.getManagers().add(man);
		}
		
		//inserting the data of stations into the general
		for(Station s : stations) {
			this.system.getStations().add(s);
		}
		
		//update the hashtable in the systemDataBase by the data in the arrays.
		for(Order o : orders) {
			String customerCode = o.getCustomerCode();
			Taxi taxi = o.getTaxi();
			
			ArrayList<Taxi> cusTaxis = this.system.getCusCodeAndTaxi().get(customerCode);
			if(cusTaxis == null) {
				cusTaxis = new ArrayList<>();
				this.system.getCusCodeAndTaxi().put(customerCode, cusTaxis);
			}
			
			boolean flag = false;
			for(Taxi t : cusTaxis) {
				if(t.getCode().equals(taxi.getCode())) {
					flag = true;
					break;
				}
			}
			
			if(!flag) {
				cusTaxis.add(taxi);
			}
		}
		//update the hashmap in the systemDataBase by the data in the arrays.
		for(Order o : orders) {
			String cusCode = o.getCustomerCode();
			
			ArrayList<Order> cusOrders = this.system.getCusCodeAndOrder().get(cusCode);
			
			if(cusOrders == null) {
				cusOrders = new ArrayList<>();
				this.system.getCusCodeAndOrder().put(cusCode, cusOrders);
			}
			
			cusOrders.add(o);
		}
		//Components
		lblWelcome.setFont(new Font("Tahoma", Font.PLAIN, 44));
		lblWelcome.setBounds(736, 10, 370, 86);
		contentPane.add(lblWelcome);
		
		lblUserN.setFont(new Font("Tahoma", Font.PLAIN, 33));
		lblUserN.setBounds(81, 156, 391, 86);
		contentPane.add(lblUserN);
		
		lblPass.setFont(new Font("Tahoma", Font.PLAIN, 33));
		lblPass.setBounds(81, 230, 329, 68);
		contentPane.add(lblPass);
		
		textFieldUser = new JTextField();
		textFieldUser.setFont(new Font("Tahoma", Font.PLAIN, 33));
		textFieldUser.setBounds(346, 177, 214, 43);
		contentPane.add(textFieldUser);
		textFieldUser.setColumns(10);
		
		textFieldPass = new JPasswordField();
		textFieldPass.setFont(new Font("Tahoma", Font.PLAIN, 33));
		textFieldPass.setBounds(346, 252, 214, 43);
		contentPane.add(textFieldPass);
		textFieldPass.setColumns(10);
	
		lblChoicePort.setFont(new Font("Tahoma", Font.PLAIN, 33));
		
		lblChoicePort.setBounds(81, 113, 255, 43);
		contentPane.add(lblChoicePort);
		choicePort.setFont(new Font("Dialog", Font.PLAIN, 20));
		//Choice component with options
		choicePort.setBounds(346, 120, 214, 39);
		choicePort.add("SuperManager");
		choicePort.add("Manager");
		choicePort.add("Customer");
		contentPane.add(choicePort);
		choicePort.addItemListener(new ItemListener() {
			//update the components on the screen according to the choice
			@Override
			public void itemStateChanged(ItemEvent e) {
				String selected = choicePort.getSelectedItem();
				if(selected.equals("SuperManager")) {
					lblUserN.setText("UserName:");
					lblPass.setText("Password:");
					lblPass.setVisible(true);
					textFieldPass.setText("");
					textFieldUser.setText("");
					textFieldPass.setVisible(true);
					textFieldUser.setVisible(true);
				}
				if(selected.equals("Manager")) {
					lblUserN.setText("ID:");
					lblPass.setVisible(false);
					textFieldUser.setText("");
					textFieldUser.setVisible(true);
					textFieldPass.setVisible(false);
				}
				if(selected.equals("Customer")) {
					lblUserN.setText("Code:");
					lblPass.setVisible(false);
					textFieldUser.setText("");
					textFieldUser.setVisible(true);
					textFieldPass.setVisible(false);
				}
			}
		});
		
		btnLogin.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnLogin.setBounds(175, 322, 235, 55);
		contentPane.add(btnLogin);
		
		btnLogin.addActionListener(new ActionListener() {
			//check which user want to login
			@Override
			public void actionPerformed(ActionEvent e) {
				String selected = choicePort.getSelectedItem();
				String password = new String(textFieldPass.getPassword()).trim();
				String username = textFieldUser.getText().trim();
				//super manager option
				if(selected.equals("SuperManager")) {
					boolean flag = false;
					for(Manager manager : system.getManagers()) {//iterate on the array of manager and check who can login with user name and password
						if(manager instanceof SuperManager) {
							String userNManager = ((SuperManager) manager).getUsername();
							String passManager = ((SuperManager) manager).getPassword();
							if(userNManager.equals(username) && passManager.equals(password)) {
								flag = true;
								SuperManagerPortal supManPor = new SuperManagerPortal(system, service);
								supManPor.setVisible(true);
								frame.setVisible(false);
								break;
							}
						}
					}
					//according to the mission, if there is not manager that make login, we check at the file
					if(!flag) {
						boolean match = false;
					try (BufferedReader bfr = new BufferedReader(new FileReader("data/SuperManagers.txt"))){
					String line;
					//use with buffer reader to iterate the lines	
					while((line = bfr.readLine()) != null) {
						String[] parts = line.split(",");
						if(parts.length == 6) {
							//take the user name and password and make a match
							String fileUserName = parts[4].trim(); 
							String filePass = parts[5].trim();
							if(fileUserName.equals(username) && filePass.equals(password)) {
							SuperManagerPortal superManPor = new SuperManagerPortal(system, service);
							superManPor.setVisible(true);
							frame.setVisible(false);
							match = true;
							flag = true;
							break;
							}
						}
					}
					}catch(Exception ex) {
						JOptionPane.showMessageDialog(contentPane, ex.getMessage());
					}
					if(!match) {
						JOptionPane.showMessageDialog(contentPane, "UserName or Password incorrect, try again");
						}
					}
				}else if(selected.equals("Manager")) { //check if the id of manager is exist and make a login
					Manager m = service.findManager(username);
					if(m != null) {
						ManagerPortal manPor = new ManagerPortal(system, m, service);
						manPor.setVisible(true);
						frame.setVisible(false);
					}else {
						JOptionPane.showMessageDialog(contentPane, "This manager isn't exist");
					}
				}else if(selected.equals("Customer")) {//check if the code of customer is exist and make a login
					Customer c = service.findCustomer(username);
					if(c != null) {
						CustomerPortal cusPor = new CustomerPortal(system, c, service);
						cusPor.setVisible(true);
						frame.setVisible(false);
					}else {
						JOptionPane.showMessageDialog(contentPane, "This customer isn't exist");
					}
				}
			}
		});
	}
}