package EX1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.BorderLayout;
import java.awt.Choice;
import javax.swing.JTextField;

public class CustomerPortal extends JFrame {
	//Fields
	private static final long serialVersionUID = 1L;
	private JPanel customerPort;
	private JTextField textField1;
	private JTextField textField2;
	private JTextField textField3;
	private JTextField textField4;
	private JLabel lblTitle = new JLabel("Update Details");
	private JMenuBar menuBar = new JMenuBar();
	private JMenu detailsMenu = new JMenu("Details");
	private JLabel lbl1 = new JLabel("Phone:");
	private JLabel lbl2 = new JLabel("City:");
	private JLabel lbl3 = new JLabel("Street:");
	private JLabel lbl4 = new JLabel("Apartment Number:");
	private JLabel lblChoice = new JLabel("Choose Option:");
	private Choice choice = new Choice();
	private JButton btnSubmit = new JButton("Submit");
	private JButton btnOrders = new JButton("Customer Orders");
	private JMenuItem updateDet = new JMenuItem("Update Details");
	private JMenuItem texiDet = new JMenuItem("Taxi Details");
	private SystemDataBase system;
	private Customer customer;
	private Service service;
	
	/**
	 * Create the frame.
	 */
	public CustomerPortal(SystemDataBase system, Customer customer, Service service) {
		super("Customer Portal");
		this.system = system;
		this.customer = customer;
		this.service = service;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		customerPort = new JPanel();
		customerPort.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(customerPort);
		getContentPane().setLayout(null);
		
		//Title
		lblTitle.setBounds(198, 32, 85, 13);
		customerPort.add(lblTitle);
		//Update menu bar
		menuBar.setBounds(0, 0, 436, 22);
		customerPort.add(menuBar);
		menuBar.add(detailsMenu);
		//Labels
		lbl1.setBounds(165, 75, 68, 13);
		customerPort.add(lbl1);
		
		lbl2.setBounds(165, 110, 68, 13);
		customerPort.add(lbl2);
		lbl2.setVisible(false);
		
		lbl3.setBounds(165, 145, 130, 13);
		customerPort.add(lbl3);
		lbl3.setVisible(false);
		
		lbl4.setBounds(142, 180, 141, 13);
		customerPort.add(lbl4);
		lbl4.setVisible(false);
		//Text fields
		textField1 = new JTextField();
		textField1.setBounds(294, 72, 96, 19);
		customerPort.add(textField1);
		textField1.setColumns(10);
		
		textField2 = new JTextField();
		textField2.setBounds(294, 107, 96, 19);
		customerPort.add(textField2);
		textField2.setColumns(10);
		textField2.setVisible(false);
		
		textField3 = new JTextField();
		textField3.setBounds(294, 142, 96, 19);
		customerPort.add(textField3);
		textField3.setColumns(10);
		textField3.setVisible(false);
		
		textField4 = new JTextField();
		textField4.setBounds(294, 177, 96, 19);
		customerPort.add(textField4);
		textField4.setColumns(10);
		textField4.setVisible(false);
		
		//Choice option
		lblChoice.setBounds(20, 75, 96, 13);
		customerPort.add(lblChoice);
		
		choice.setBounds(20, 94, 119, 18);
		choice.add("Phone");
		choice.add("Address");
		choice.add("Address and Phone");
		choice.select(0);
		customerPort.add(choice);
		choice.setVisible(true);
		//Buttons
		btnSubmit.setBounds(110, 221, 85, 21);
		customerPort.add(btnSubmit);
		btnOrders.setBounds(239, 221, 151, 21);
		customerPort.add(btnOrders);
		
		choice.addItemListener(new ItemListener() {
			//make the relevant parameters for the options we need in the task
			@Override
			public void itemStateChanged(ItemEvent e) {
				String s = choice.getSelectedItem();
				if(s.equals("Phone")) {
					lbl1.setText("Phone:");
					lbl2.setVisible(false);
					lbl3.setVisible(false);
					lbl4.setVisible(false);
					clearTextFields();
					textField2.setVisible(false);
					textField3.setVisible(false);
					textField4.setVisible(false);
				}
				if(s.equals("Address")) {
					lbl2.setVisible(true);
					lbl3.setVisible(true);
					lbl4.setVisible(false);
					textField2.setVisible(true);
					textField3.setVisible(true);
					textField4.setVisible(false);
					lbl1.setText("City:");
					lbl2.setText("Street:");
					lbl3.setText("Apartment Number:");
					clearTextFields();
				}
				if(s.equals("Address and Phone")) {
					lbl2.setVisible(true);
					lbl3.setVisible(true);
					lbl4.setVisible(true);
					lbl1.setText("Phone:");
					lbl2.setText("City:");
					lbl3.setText("Street:");
					lbl4.setText("Apartment Number:");
					textField2.setVisible(true);
					textField3.setVisible(true);
					textField4.setVisible(true);
					clearTextFields();
				}
			}
		});
		
		ActionListener menuOptions = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String str = e.getActionCommand();
				if(str.equals("Update Details")) {
					lblTitle.setText("Update Details");
					lbl1.setText("Phone:");
					lbl2.setVisible(false);
					lbl3.setVisible(false);
					lbl4.setVisible(false);
					clearTextFields();
					textField2.setVisible(false);
					textField3.setVisible(false);
					textField4.setVisible(false);
					lblChoice.setVisible(true);
					choice.setVisible(true);
					choice.select(0);
				}
				if(str.equals("Taxi Details")) {
					lblTitle.setText("Taxi Details");
					lbl1.setText("Taxi code:");
					lbl2.setVisible(false);
					lbl3.setVisible(false);
					lbl4.setVisible(false);
					clearTextFields();
					textField2.setVisible(false);
					textField3.setVisible(false);
					textField4.setVisible(false);
					lblChoice.setVisible(false);
					choice.setVisible(false);
				}
			}
		};
		
		//Make the action the clicked 
		updateDet.setActionCommand("Update Details");
		updateDet.addActionListener(menuOptions);
		detailsMenu.add(updateDet);
		
		texiDet.setActionCommand("Taxi Details");
		texiDet.addActionListener(menuOptions);
		detailsMenu.add(texiDet);
		
		btnOrders.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				printOrdersByCustomer(customer);
			}
		});
		
		btnSubmit.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String currentMenu = lblTitle.getText();
				if(currentMenu.equals("Taxi Details")) {//print taxi details
					Taxi taxi = service.findTaxi(textField1.getText().trim());
					if(taxi != null) {
						JOptionPane.showMessageDialog(customerPort, taxi.toString());
					}else {
						JOptionPane.showMessageDialog(customerPort, "Your taxi is not found");
					}
				}
				//change the parameters the the customer want to change
				if(currentMenu.equals("Update Details")) {
					String option = choice.getSelectedItem();
					switch(option) {
					case "Phone":
						String pho = textField1.getText().trim();
						if(service.onlyNumbers(pho)) {
						customer.setPhone(pho);
						JOptionPane.showMessageDialog(customerPort, "Your phone update to " + pho);
						clearTextFields();
						}else {
							JOptionPane.showMessageDialog(customerPort, "Incorrect value, try again");
						}
					break;
					case "Address":
						String c = textField1.getText().trim();
						String strt = textField2.getText().trim();
						String ap = textField3.getText().trim();
						if(service.onlyLetters(c) && service.onlyLetters(strt) && service.onlyNumbers(ap)) {
							customer.setAddress(new String[] {c,strt,ap});
							JOptionPane.showMessageDialog(customerPort, "Your address update to " + c + "," + strt + "," + ap);
							clearTextFields();
						}else {
							JOptionPane.showMessageDialog(customerPort, "One of the details is incorrect");
						}
					break;
					
					case "Address and Phone":
						String ph = textField1.getText().trim();
						String cty = textField2.getText().trim();
						String stret = textField3.getText().trim();
						String apr = textField4.getText().trim();
						if(service.onlyNumbers(ph) && service.onlyLetters(cty) && service.onlyLetters(stret) && service.onlyNumbers(apr)) {
							customer.setAddress(new String[] {cty,stret,apr});
							customer.setPhone(ph);
							JOptionPane.showMessageDialog(customerPort, "Your address update to " + cty + "," + stret + "," + apr + 
									"\n Your phone update to " + ph);
							clearTextFields();
						}else {
							JOptionPane.showMessageDialog(customerPort, "One of the details is incorrect");
						}
					break;
					}
				}
			}
		});
	}
	//print the orders that the customer has
	public void printOrdersByCustomer(Customer customer){
		JDialog ordersCust = new JDialog(this, "Customer Portal", true);
		ordersCust.setSize(500, 500);
		ordersCust.setLayout(new BorderLayout());
		
		JTextArea area = new JTextArea();
		
		for(Order order : system.getOrders()) {
			Order ord = order;
			if(ord.getCustomerCode().equals(customer.getcode())) {
				area.append(ord.printDetailToCust() + "\n");
			}
		}
		
		JScrollPane scrollPane = new JScrollPane(area);
		ordersCust.add(scrollPane);
		
		ordersCust.setVisible(true);
	}
	//clean the fields
	public void clearTextFields() {
	textField1.setText("");
	textField2.setText("");
	textField3.setText("");
	textField4.setText("");
	}
}
