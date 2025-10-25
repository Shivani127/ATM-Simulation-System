package com.atmstimulation;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.text.SimpleDateFormat;

import javax.swing.*;
import java.util.Date;
import java.util.Enumeration;

import com.toedter.calendar.JDateChooser;

public class Register extends ATMapp{
  
     private JFrame Rframe;
     ConnectDB connection=new ConnectDB();
	 Connection conn=connection.connect();
	 
	 Register(){
		 createform();
	 }
	 
	 public void save(String name, String type,String gender, String dob,String city, String state,String pincode, String phone, String email) {
		 
		 //System.out.println(name+","+type+","+gender+","+dob+","+state+","+city+","+pincode+","+phone+","+email);
		 int account_no=0;
		 String sql="Select account_no from user_details order by account_no DESC limit 1";
		 try(Statement stmt=conn.createStatement()){
			 ResultSet rs=stmt.executeQuery(sql);
			 if(rs.next())
				 account_no=rs.getInt("account_no")+1;
			 else 
				 account_no=1001;
         }catch(Exception e){JOptionPane.showMessageDialog(Rframe,"Something went wrong"); }
		//System.out.println(account_no);
		 int pin = 1000 + new java.util.Random().nextInt(9000);
		 String userinsert="insert into users(account_no, pin) values(?,?)";
		 String detailinsert="insert into user_details(account_no,username,account_type,gender,city,state,pin_code,phone,email,dob) values(?,?,?,?,?,?,?,?,?,?)";
		 try(PreparedStatement ptmt=conn.prepareStatement(userinsert);
		     PreparedStatement ctmt=conn.prepareStatement(detailinsert)) {
			    ptmt.setInt(1, account_no);
			    ptmt.setInt(2, pin);
			    ctmt.setInt(1, account_no);
			    ctmt.setString(2, name);
			    ctmt.setString(3, type);
			    ctmt.setString(4, gender);
			    ctmt.setString(5, city);
			    ctmt.setString(6, state);
			    ctmt.setString(7, pincode);
			    ctmt.setString(8, phone);
			    ctmt.setString(9, email);
			    ctmt.setString(10, dob);
			    ptmt.executeUpdate();
			    ctmt.executeUpdate();
			    String body="Dear Customer,Successfully Registered on ATM. \n Your account no is : "+account_no+" and temporaray pin is : "+pin+"\nSuggested : Please login and change your pin.";
                MailService.sendMail(email,"Withdrawal Alert",body);
                JOptionPane.showMessageDialog(Rframe,"Successfully Registerd!");
			   
		 }catch(Exception t) {JOptionPane.showMessageDialog(Rframe,"Something went wrong"); }
		 
	 }
	 
	 public boolean validate(String name, String type,String gender, String dob,String city, String state,String pincode, String phone, String email) {
		 //System.out.println(name+","+type+","+gender+","+dob+","+state+","+city+","+pincode+","+phone+","+email);
		 
		 if(name==""||type=="SELECT"||gender==null||dob==null||city==""||state==""||pincode==""||phone==""||email=="") {
			 JOptionPane.showMessageDialog(Rframe,"Please fill all the fields"); 
			 return false;
		 }
		 if(!name.matches("[a-zA-Z ]+")||!city.matches("[a-zA-Z ]+")||!state.matches("[a-zA-Z ]+")) {
			 JOptionPane.showMessageDialog(Rframe,"Invalid name, city or state"); 
			 return false;
		 }
		 if(!pincode.matches("\\d+")||!phone.matches("\\d+")) {
			 JOptionPane.showMessageDialog(Rframe,"Invalid phone or pincode");  
			 return false;
		 }
		 if(!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
			 JOptionPane.showMessageDialog(Rframe,"Invalid email");  
			 return false;
		 }
		 
		 
		 return true;		 
	 }
	 public void createform() {
		    Rframe=new JFrame();
	    	this.Rframe.setTitle("Register");
	    	this.Rframe.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	    	this.Rframe.setSize(540,420);
	    	this.Rframe.setLocationRelativeTo(null);
	    	this.Rframe.setResizable(false);
	    	this.Rframe.setLayout(new BorderLayout());
	    	
	    	JPanel panel_n = new JPanel();
	    	panel_n.setLayout(new BorderLayout());
	    	panel_n.setBackground(new Color(140,240,217));
	    	Rframe.add(panel_n,BorderLayout.NORTH);
	    	
	    	JLabel heading=new JLabel("Registration Form",JLabel.CENTER);
	    	heading.setForeground(Color.BLUE);
	    	panel_n.setPreferredSize(new Dimension(0,50));
	    	heading.setFont(new Font("SansSerif",Font.ITALIC,20));
	    	panel_n.add(heading,BorderLayout.CENTER);
	    	
	    	JPanel panel = new JPanel();
	    	panel.setLayout(null);
	    	panel.setBackground(new Color(140,240,217));
	    	Rframe.add(panel,BorderLayout.CENTER);
	    	
	    	JLabel name_l=new JLabel("Name               :");
	    	name_l.setForeground(Color.BLUE);
	    	name_l.setFont(new Font("SansSerif",Font.BOLD,14));
	    	name_l.setBounds(30,0,110,20);
	    	panel.add(name_l);
	    	JTextField name_f=new JTextField(30);
	    	name_f.setForeground(Color.BLUE);
	    	name_f.setFont(new Font("SansSerif",Font.PLAIN,14));
	    	name_f.setBounds(150,0,150,20);
	    	name_f.setBorder(BorderFactory.createLineBorder(Color.BLUE));
	    	panel.add(name_f);
	    	
	    	JLabel type_l=new JLabel("Account Type :");
	    	type_l.setForeground(Color.BLUE);
	    	type_l.setFont(new Font("SansSerif",Font.BOLD,14));
	    	type_l.setBounds(30,35,110,20);
	    	panel.add(type_l);
	    	
	    	String[] accountTypes= {"SELECT","SAVING","CURRENT","SALARY","BUSINESS"};
	    	JComboBox<String> type_f=new JComboBox<>(accountTypes);
	    	type_f.setBounds(150, 35, 140, 20);
	    	panel.add(type_f);
	    	
	    	JLabel gender_l=new JLabel("Gender            :");
	    	gender_l.setForeground(Color.BLUE);
	    	gender_l.setFont(new Font("SansSerif",Font.BOLD,14));
	    	gender_l.setBounds(30,70,110,20);
	    	panel.add(gender_l);
	    	
	    	JRadioButton male=new JRadioButton("Male");
	    	JRadioButton female=new JRadioButton("Female");
	    	JRadioButton other=new JRadioButton("Other");
	    	
	    	ButtonGroup group=new ButtonGroup();
	    	group.add(male);
	    	group.add(female);
	    	group.add(other);
	    	
	    	male.setBounds(150, 70, 80, 20);
	    	male.setActionCommand("Male");
	    	female.setBounds(250, 70, 80, 20);
	    	female.setActionCommand("Female");
	    	other.setBounds(350, 70, 80, 20);
	    	other.setActionCommand("Other");
	    	
	    	panel.add(male);
	    	panel.add(female);
	    	panel.add(other);
	    	
	    	JLabel dob_l=new JLabel("DOB                :");
	    	dob_l.setForeground(Color.BLUE);
	    	dob_l.setFont(new Font("SansSerif",Font.BOLD,14));
	    	dob_l.setBounds(30,105,110,20);
	    	panel.add(dob_l);
	    	
	    	/*JTextField dob_f=new JTextField(30);
	    	dob_f.setForeground(Color.BLUE);
	    	dob_f.setFont(new Font("SansSerif",Font.PLAIN,14));
	    	dob_f.setBounds(100,130,100,20);
	    	dob_f.setBorder(BorderFactory.createLineBorder(Color.BLUE));
	    	panel.add(dob_f);*/
	    	
	    	JDateChooser datechooser=new JDateChooser();
	    	datechooser.setDateFormatString("yyyy-MM-dd");
	    	
	    	
		    
	    	
	    	datechooser.setBounds(150, 105, 150, 20);
	    	panel.add(datechooser);
	    	
	    	
	    	//Date dob=datechooser.getDate();
	    	
	    	
	    	
	    	JLabel city_l=new JLabel("City                 :");
	    	city_l.setForeground(Color.BLUE);
	    	city_l.setFont(new Font("SansSerif",Font.BOLD,14));
	    	city_l.setBounds(30,140,110,20);
	    	panel.add(city_l);
	    	
	    	JTextField city_f=new JTextField(30);
	    	city_f.setForeground(Color.BLUE);
	    	city_f.setFont(new Font("SansSerif",Font.PLAIN,14));
	    	city_f.setBounds(150,140,140,20);
	    	city_f.setBorder(BorderFactory.createLineBorder(Color.BLUE));
	    	panel.add(city_f);
	    	
	    	JLabel state_l=new JLabel("State               :");
	    	state_l.setForeground(Color.BLUE);
	    	state_l.setFont(new Font("SansSerif",Font.BOLD,14));
	    	state_l.setBounds(30,175,110,20);
	    	panel.add(state_l);
	    	JTextField state_f=new JTextField(30);
	    	state_f.setForeground(Color.BLUE);
	    	state_f.setFont(new Font("SansSerif",Font.PLAIN,14));
	    	state_f.setBounds(150,175,120,20);
	    	state_f.setBorder(BorderFactory.createLineBorder(Color.BLUE));
	    	panel.add(state_f);
	    	
	    	JLabel pincode_l=new JLabel("Pin Code :");
	    	pincode_l.setForeground(Color.BLUE);
	    	pincode_l.setFont(new Font("SansSerif",Font.BOLD,14));
	    	pincode_l.setBounds(285,175,100,20);
	    	panel.add(pincode_l);
	    	JTextField pincode_f=new JTextField(30);
	    	pincode_f.setForeground(Color.BLUE);
	    	pincode_f.setFont(new Font("SansSerif",Font.PLAIN,14));
	    	pincode_f.setBounds(370,175,80,20);
	    	pincode_f.setBorder(BorderFactory.createLineBorder(Color.BLUE));
	    	panel.add(pincode_f);
	    	
	    	JLabel phone_l=new JLabel("Phone            :");
	    	phone_l.setForeground(Color.BLUE);
	    	phone_l.setFont(new Font("SansSerif",Font.BOLD,14));
	    	phone_l.setBounds(30,210,110,20);
	    	panel.add(phone_l);
	    	JTextField phone_f=new JTextField(30);
	    	phone_f.setForeground(Color.BLUE);
	    	phone_f.setFont(new Font("SansSerif",Font.PLAIN,14));
	    	phone_f.setBounds(150,210,120,20);
	    	phone_f.setBorder(BorderFactory.createLineBorder(Color.BLUE));
	    	panel.add(phone_f);
	    	
	    	JLabel email_l=new JLabel("Email              :");
	    	email_l.setForeground(Color.BLUE);
	    	email_l.setFont(new Font("SansSerif",Font.BOLD,14));
	    	email_l.setBounds(30,245,110,20);
	    	panel.add(email_l);
	    	JTextField email_f=new JTextField(30);
	    	email_f.setForeground(Color.BLUE);
	    	email_f.setFont(new Font("SansSerif",Font.PLAIN,14));
	    	email_f.setBounds(150,245,200,20);
	    	email_f.setBorder(BorderFactory.createLineBorder(Color.BLUE));
	    	panel.add(email_f);
	    	
	    	JButton save=new JButton("Save");
	    	save.setBounds(150, 285, 80, 30);
	    	panel.add(save);
	    	
	    	JButton cancel=new JButton("Cancel");
	    	cancel.setBounds(300, 285, 80, 30);
	    	panel.add(cancel);
	    	
	    	save.addActionListener(new ActionListener() {

				@Override
				public void actionPerformed(ActionEvent e) {
									
					String dobstr=null;
					String gender=null;
					try {
					gender=group.getSelection().getActionCommand();
					Date dob=datechooser.getDate();
					if(dob!=null) {
						SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
						dobstr=sdf.format(dob);
					}
					}catch(Exception exc) {}
					int otp = 100 + new java.util.Random().nextInt(900);
					if(validate(name_f.getText(),(String)type_f.getSelectedItem(),gender,dobstr,city_f.getText(),state_f.getText(),pincode_f.getText(),phone_f.getText(),email_f.getText())) {
				        String body="Your otp for ATM registration is : "+otp;
				        MailService.sendMail(email_f.getText(),"OTP for registration",body);
		                String input=JOptionPane.showInputDialog("OTP :");
		                if(input!=null  && !input.isEmpty() && Integer.parseInt(input)==otp) {
		        	         System.out.println(input);
		        	         save(name_f.getText(),(String)type_f.getSelectedItem(),gender,dobstr,city_f.getText(),state_f.getText(),pincode_f.getText(),phone_f.getText(),email_f.getText()); 		           
		                }else {
		        	         JOptionPane.showMessageDialog(Rframe,"Incorrect OTP"); 
		                }
					}
				}

	    		
	    	});
	    	
	    	cancel.addActionListener(new ActionListener() {

				@Override
				public void actionPerformed(ActionEvent e) {
					login.openLogin();
			        Rframe.dispose();
					
				}
	    		
	    	});
	    	
	    	
	    	
	    	
	    	
	    	;
	    	
	    	
	    	
	    	this.Rframe.setVisible(true);
       }

	
}
