package EX1;

import java.awt.Choice;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class ManagerPortal extends JFrame {
	//Fields
	private static final long serialVersionUID = 1L;
	private JPanel managerPort;
	private JMenuBar menuBar = new JMenuBar();
	private JMenu addMenu = new JMenu("Add");
	private JMenu changeMenu = new JMenu("Change");
	private JButton btnSubmit = new JButton("Submit");
	private JLabel lblTitle = new JLabel("Add Order");
	private JTextField textField1 = new JTextField();
	private JTextField textField2 = new JTextField();
	private JMenuItem addOrder = new JMenuItem("Add Order");
	private JMenuItem changeTaxi = new JMenuItem("Change Taxi In Order");
	private JLabel lbl1 = new JLabel("Taxi Code:");
	private JLabel lbl2 = new JLabel("Customer Code:");
	private SystemDataBase system;
	private Manager manager;
	private Service service;

	/**
	 * Create the frame.
	 */
	public ManagerPortal(SystemDataBase system, Manager manager, Service service) {
		super("Manager Portal");
		this.system = system;
		this.manager = manager;
		this.service = service;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 300);
		managerPort = new JPanel();
		managerPort.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(managerPort);
		getContentPane().setLayout(null);
		
		//Update menu bar
		menuBar.setBounds(0, 0, 500, 21);
		managerPort.add(menuBar);
		menuBar.add(addMenu); 
		menuBar.add(changeMenu);
		//Title
		lblTitle.setBounds(191, 42, 130, 13);
		managerPort.add(lblTitle);
		//Button
		btnSubmit.setBounds(178, 196, 105, 21);
		managerPort.add(btnSubmit);
		//Labels
		lbl1.setBounds(138, 83, 74, 13);
		managerPort.add(lbl1);
		
		lbl2.setBounds(138, 133, 97, 13);
		managerPort.add(lbl2);
		//Text fields
		textField1.setBounds(264, 80, 110, 20);
		managerPort.add(textField1);
		
		textField2.setBounds(264, 130, 110, 20);
		managerPort.add(textField2);
		
		ActionListener menuChoices = new ActionListener() {
			//make the relevant parameters for the options we need in the task
			@Override
			public void actionPerformed(ActionEvent e) {
				String str = e.getActionCommand();
				if(str.equals("Add Order")) {
					lblTitle.setText("Add Order");
					lbl1.setText("Taxi Code:");
					lbl2.setText("Customer Code:");
					lbl1.setVisible(true);
					lbl2.setVisible(true);
					textField1.setVisible(true);
					textField1.setText("");
					textField2.setVisible(true);
					textField2.setText("");
				}
				if(str.equals("Change Taxi In Order")) {
					lblTitle.setText("Change Taxi In Order");
					lbl1.setText("Order Code:");
					lbl1.setVisible(true);
					lbl2.setVisible(false);
					textField1.setVisible(true);
					textField1.setText("");
					textField2.setVisible(false);
				}
			}
		};
		
		//Make the action the clicked 
		addOrder.setActionCommand("Add Order");
		addOrder.addActionListener(menuChoices);
		addMenu.add(addOrder);
		
		changeTaxi.setActionCommand("Change Taxi In Order");
		changeTaxi.addActionListener(menuChoices);
		changeMenu.add(changeTaxi);
		
		btnSubmit.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String tlt = lblTitle.getText();
				if(tlt.equals("Add Order")) {
					Taxi taxi = service.findTaxi(textField1.getText().trim());
					Customer customer = service.findCustomer(textField2.getText().trim());
					if(taxi != null && customer != null) {
						//if they are in lists, we check if the taxi is in the manager's taxi array
						boolean match = false;
						for(Taxi t : manager.getTaxis()) {
							if(taxi.getCode().equals(t.getCode())) {
								match = true;
								if(t.isAvailable()) {//check if the taxi is available
									newOrder(manager, taxi, customer);//sent to create a new order
									break;
								}else {
									JOptionPane.showMessageDialog(managerPort, "The taxi is not available");//if the taxi is not available, we send a massage
								}
							}
						}				
						if(!match) {//if the taxi is not in the manager's taxi array, we send him a massage
							JOptionPane.showMessageDialog(managerPort, "The taxi is not in your responsibility");
						}
					}else {
						JOptionPane.showMessageDialog(managerPort, "The taxi/customer not found");
					}
				}
				if(tlt.equals("Change Taxi In Order")) {
					Order order = service.findOrder(textField1.getText().trim());
					//when the order exist, we continue with the function
					if(order != null && service.isOrderInManager(manager, order)) {
						if(order.getTaxi() != null && order.getTaxi().getClass().equals(Taxi.class)) {
							//make new frame and panel for the task
							JDialog chgDialog = new JDialog(ManagerPortal.this,"Change Taxi In Order",true);
							chgDialog.setBounds(100, 100, 500, 350);
							JPanel chanPan = new JPanel();
							chanPan.setBorder(new EmptyBorder(5, 5, 5, 5));
							chgDialog.setContentPane(chanPan);
							chanPan.setLayout(null);
							
							JLabel lblChangeTitle = new JLabel("Change Taxi In Order");
							lblChangeTitle.setBounds(190, 20, 130, 21);
							chanPan.add(lblChangeTitle);
							
							JLabel lblChoose = new JLabel("Choose Option:");
							lblChoose.setBounds(138, 60, 110, 13);
							chanPan.add(lblChoose);
							
							JLabel lblTaxiCode = new JLabel("Taxi Code:");
							lblTaxiCode.setBounds(138, 100, 74, 13);
							chanPan.add(lblTaxiCode);
							
							Choice choiceTaxi = new Choice();
							choiceTaxi.add("Express");
							choiceTaxi.add("InterCity");
							choiceTaxi.select(0);
							choiceTaxi.setBounds(264, 60, 110, 20);
							chanPan.add(choiceTaxi);
							
							JTextField textTaxiCode = new JTextField();
							textTaxiCode.setBounds(264, 100, 110, 20);
							chanPan.add(textTaxiCode);
							
							JButton submitChange = new JButton("Submit");
							submitChange.setBounds(178, 260, 105, 21);
							chanPan.add(submitChange);
							
							submitChange.addActionListener(new ActionListener() {
								
								@Override
								public void actionPerformed(ActionEvent e) {
									String option = choiceTaxi.getSelectedItem();
									Taxi newTaxi = service.findTaxi(textTaxiCode.getText().trim());
									
									//checks the request of the mission, and if it's exist, we update the details
									if(newTaxi != null && service.isTaxiInManager(manager, newTaxi) && newTaxi.isAvailable()) {
										switch(option) {
										case "Express"://checks the class of the taxi, and if it's true we update
											if(newTaxi instanceof ExpressTaxi) {
												service.replaceTaxiInOrder(order, newTaxi, ((ExpressTaxi) newTaxi).getExtraCharge());
											}else {
												JOptionPane.showMessageDialog(managerPort, "Sorry, the taxi is not a Express taxi, you can't change");//there is no match between objects
											}
											break;
											
										case "InterCity"://checks the class of the taxi, and if it's true we update
											if(newTaxi instanceof InterCityTaxi) {
												service.replaceTaxiInOrder(order, newTaxi, ((InterCityTaxi) newTaxi).getExtraCharge());
											}else {
												JOptionPane.showMessageDialog(managerPort, "Sorry, the taxi is not an Inter city taxi, you can't change");//there is no match between objects
											}
											break;
										}
									}else {
										JOptionPane.showMessageDialog(managerPort, "Sorry, this taxi is not valid to the manager/not available");
									}									
								}
							});
							chgDialog.setVisible(true);
						}else {
							JOptionPane.showMessageDialog(managerPort, "Sorry, the taxi is not available for change");//the taxi is not from the instance
						}
					}else {
						JOptionPane.showMessageDialog(managerPort, "The order was not found");
					}
				}
			}
		});
	}
	//function that continue the task of add order
	public void newOrder(Manager manager, Taxi taxi, Customer customer) {
		//make new components for the task
		JDialog addOrderDialog = new JDialog(this,"Add Order",true);
		addOrderDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		addOrderDialog.setBounds(100, 100, 500, 350);
		JPanel orderPan = new JPanel();
		orderPan.setBorder(new EmptyBorder(5, 5, 5, 5));
		addOrderDialog.setContentPane(orderPan);
		orderPan.setLayout(null);
		
		JLabel lblNewOrdTitle = new JLabel("Add Order");
		lblNewOrdTitle.setBounds(230, 10, 105, 21);
		orderPan.add(lblNewOrdTitle);
		
		JLabel ordNum = new JLabel("Order Number:");
		ordNum.setBounds(138, 40, 110, 13);
		orderPan.add(ordNum);
		
		JLabel month = new JLabel("Month:");
		month.setBounds(138, 80, 74, 13);
		orderPan.add(month);
		
		JLabel day = new JLabel("Day:");
		day.setBounds(138, 120, 74, 13);
		orderPan.add(day);
			
		JLabel hour = new JLabel("Hour:");
		hour.setBounds(138, 160, 74, 13);
		orderPan.add(hour);
			
		JLabel minute = new JLabel("Minute:");
		minute.setBounds(138, 200, 74, 13);
		orderPan.add(minute);
			
		JLabel price = new JLabel("Price:");
		price.setBounds(138, 240, 74, 13);
		orderPan.add(price);
			
		JTextField textOrdNum = new JTextField();	
		textOrdNum.setBounds(264, 40, 110, 20);
		orderPan.add(textOrdNum);
		
		JTextField textMonth = new JTextField();
		textMonth.setBounds(264, 80, 110, 20);
		orderPan.add(textMonth);
		
		JTextField textDay = new JTextField();
		textDay.setBounds(264, 120, 110, 20);
		orderPan.add(textDay);
		
		JTextField textHour = new JTextField();
		textHour.setBounds(264, 160, 110, 20);
		orderPan.add(textHour);
		
		JTextField textMinute = new JTextField();
		textMinute.setBounds(264, 200, 110, 20);
		orderPan.add(textMinute);
		
		JTextField textPrice = new JTextField();
		textPrice.setBounds(264, 240, 110, 20);
		orderPan.add(textPrice);
		
		JButton submitOrd = new JButton("Submit");
		submitOrd.setBounds(178, 280, 105, 21);
		orderPan.add(submitOrd);
		
		submitOrd.addActionListener(new ActionListener() {
			//check with the parameters that is entered if they are valid to make new order 
			@Override
			public void actionPerformed(ActionEvent e) {
				String orNum = textOrdNum.getText().trim();
				String mon = textMonth.getText().trim();
				String d = textDay.getText().trim();
				String hr = textHour.getText().trim();				
				String min = textMinute.getText().trim();				
				String prc = textPrice.getText().trim();
				
				if(service.onlyNumbers(orNum) && service.onlyNumbers(mon) && service.onlyNumbers(d) && service.onlyNumbers(hr)
				&& service.onlyNumbers(min) && service.isDouble(prc)) {
					int dy = service.toInt(d);
					int mont = service.toInt(mon);
					int ho = service.toInt(hr);
					int mint = service.toInt(min);
					Double price = service.toDouble(prc);
					
					if(mont >= 1 && mont <= 12 && dy >= 1 && dy <= 31 && ho >= 0 && ho <= 23 && mint >= 0 && mint <= 59) {
					try {
					LocalDate date = LocalDate.of(LocalDate.now().getYear(), mont, dy);
					LocalTime time = LocalTime.of(ho, mint);
					LocalDateTime dateTime = LocalDateTime.of(date, time);
					
					Order newOrder = new Order(orNum, customer.getcode(), taxi, manager.getId(), dateTime, price);
					if(service.findOrder(newOrder.getCode()) == null) {
						system.addOrder(newOrder);
						 taxi.setAvailable(false);
						 //update the array of orders
						 manager.getOrders().add(newOrder);
						 
						 system.addOrderToCust(customer.getcode(), newOrder);//update the orders of the customer in the hash map
						 
						 service.addTaxiToCust(customer.getcode(), taxi);
						 JOptionPane.showMessageDialog(addOrderDialog, "The order was added successfully!");//successful message and reset the text fields
						 textOrdNum.setText("");
						 textMonth.setText("");
						 textDay.setText("");
						 textHour.setText("");
						 textMinute.setText("");
						 textPrice.setText("");
					//messages if something is wrong	 
					}else {
						JOptionPane.showMessageDialog(addOrderDialog, "This order is already exist (by code)");
						}
						}catch(Exception ex){
							JOptionPane.showMessageDialog(addOrderDialog, "Invalid date values (day doesn't match month)");
						}
					}else {
						JOptionPane.showMessageDialog(addOrderDialog, "One of the details in the date is incorrect");
					}
				}else {
					JOptionPane.showMessageDialog(addOrderDialog, "One of the details is incorrect");
				}
			}	
		});
		addOrderDialog.setVisible(true);
	}
}