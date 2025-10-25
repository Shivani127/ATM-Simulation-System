package com.atmstimulation;

import java.awt.*;
import jakarta.mail.internet.*;
import jakarta.mail.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Dashboard extends ATMapp{
	 private JFrame dframe;
	 ConnectDB connection=new ConnectDB();
	 Connection conn=connection.connect();
	 String acc;
	
	 
	 Dashboard(){
		
	 }
	 
	 public Dashboard(String accno) {
		 acc=accno;
		 createDashboard();
	}

	 public void createDashboard(){
		    dframe=new JFrame();
	    	this.dframe.setTitle("Dashboard");
	    	this.dframe.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	    	this.dframe.setSize(540,400);
	    	this.dframe.setLocationRelativeTo(null);
	    	this.dframe.setResizable(false);
	    	this.dframe.setLayout(new BorderLayout());
	    	
	    	this.dframe.setVisible(true);
	    	
	    	JPanel panel = new JPanel();
	    	panel.setLayout(null);
	    	panel.setBackground(new Color(200,170,217));
	    	dframe.add(panel,BorderLayout.CENTER);
	    	
	    	Font f=new Font("Arial", Font.PLAIN,16);
	    	Button deposit=new Button("Deposit");
	    	Button withdrawal=new Button("Withdraw");
	    	Button bcheck=new Button("Balance Enquiry");
	    	Button cpin=new Button("Change Pin");
	    	Button statement=new Button("Mini Statement");
	    	Button exit=new Button("Exit");
	    	Button n=new Button("");
	    	
	    	deposit.setFont(f);
	    	withdrawal.setFont(f);
	    	cpin.setFont(f);
	    	statement.setFont(f);
	    	exit.setFont(f);
	    	bcheck.setFont(f);
	    	
	    	   deposit.setBounds(100, 50, 140, 40);
	    	withdrawal.setBounds(300, 50, 140, 40);
	    	    bcheck.setBounds(100, 150, 140, 40);
	    	      cpin.setBounds(300, 150, 140, 40);
	    	 statement.setBounds(100, 250, 140, 40);
	    	      exit.setBounds(300, 250, 140, 40);
	    	
	    	panel.add(deposit);
	    	panel.add(withdrawal);
	    	panel.add(bcheck);
	    	panel.add(cpin);
	    	panel.add(statement);
	    	panel.add(exit);
	    	panel.add(n);
	    	
	    	deposit.addActionListener(new ActionListener() {

				@Override
				public void actionPerformed(ActionEvent e) {
			   
			      Popup deposit=new Popup();
			      deposit.createPopup("Deposit Amount :","Deposit",acc);
					
				}
	    		
	    	});
	    	
	    	withdrawal.addActionListener(new ActionListener() {

				@Override
				public void actionPerformed(ActionEvent e) {
			   
			      Popup withdraw=new Popup();
			      withdraw.createPopup("Withdraw Amount :","Withdraw",acc);
					
				}
	    		
	    	});
	    	
	    	bcheck.addActionListener(new ActionListener() {

				@Override
				public void actionPerformed(ActionEvent e) {
					Popup check=new Popup();
					check.balanceCheck(dframe, acc);
				}
	    		
	    	});
	    	
	    	cpin.addActionListener(new ActionListener() {

				@Override
				public void actionPerformed(ActionEvent e) {
			   
			      Popup chpin=new Popup();
			      chpin.createPopup("New Pin :","Change Pin",acc);
	
				}
	    		
	    	});
	    	
	    	statement.addActionListener(new ActionListener() {

				@Override
				public void actionPerformed(ActionEvent e) {
			   
					String[] columns = {"Txn ID", "Type", "Amount", "Date"};
			        DefaultTableModel model = new DefaultTableModel(columns, 0);
			        String sql="SELECT txn_id, txn_type, amount, txn_time FROM transactions WHERE account_no = ? ORDER BY txn_time DESC";

			        try (PreparedStatement ps = conn.prepareStatement(sql)) {

			            ps.setString(1, acc);
			            ResultSet rs = ps.executeQuery();

			            while (rs.next()) {
			                model.addRow(new Object[]{
			                        rs.getInt("txn_id"),
			                        rs.getString("txn_type"),
			                        rs.getDouble("amount"),
			                        rs.getTimestamp("txn_time")
			                });
			            }

			        } catch (Exception r) {
			            r.printStackTrace();
			            JOptionPane.showMessageDialog(null, "Error fetching history!");
			        }

			        JTable table = new JTable(model);
			        JScrollPane scrollPane = new JScrollPane(table);
			        scrollPane.setPreferredSize(new java.awt.Dimension(500, 300));

			        JOptionPane.showMessageDialog(null, scrollPane, "Transaction History", JOptionPane.INFORMATION_MESSAGE);
	
				}
	    		
	    	});
	    	
	    	
	    	exit.addActionListener(new ActionListener() {

				@Override
				public void actionPerformed(ActionEvent e) {
			   
			    login.openLogin();
			    
			    dframe.dispose();
					
				}
	    		
	    	});
	    	
	    	this.dframe.setVisible(true);
	 }
	 
	 
}

class Popup{
	
 private JFrame depositframe;
 //protected boolean res;
  private String value=null;
  ConnectDB connection=new ConnectDB();
  Connection conn=connection.connect();
  

 public void balanceCheck (JFrame frame,String acc){
	 String check="Select balance from users where account_no=?";
	 try(PreparedStatement chstmt=conn.prepareStatement(check);){
		  chstmt.setString(1, acc);
		  ResultSet rs=chstmt.executeQuery();
		  if(rs.next()) {
		  JOptionPane.showMessageDialog(frame,"Your current balance is "+rs.getDouble("balance"));
		  }
	 }catch(Exception t) {
		  JOptionPane.showMessageDialog(frame,"Something went wrong!");
     }
	 
 }
 
 public String getEmailFromDB(String acc) {
	 String email=null;
	 String check="Select email from user_details where account_no=?";
	 try(PreparedStatement chstmt=conn.prepareStatement(check);){
		  chstmt.setString(1, acc);
		  ResultSet rs=chstmt.executeQuery();
		  if(rs.next()) {
		  email=rs.getString("email");
		  }
	 }catch(Exception t) {
		
		 t.printStackTrace();
     }
	return email;
 }
 
 public String createPopup (String text,String title,String acc){
    
	depositframe=new JFrame();
	this.depositframe.setTitle(title);
	this.depositframe.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	this.depositframe.setSize(310,180);
	this.depositframe.setLocationRelativeTo(null);
	this.depositframe.setResizable(false);
	this.depositframe.setLayout(new BorderLayout());
	
	JPanel dpanel = new JPanel();
	dpanel.setLayout(null);
	dpanel.setBackground(new Color(0,170,217));
	depositframe.add(dpanel,BorderLayout.CENTER);
	
	JLabel amountLabel=new JLabel(text);
	JTextField amountField=new JTextField(10);
	amountLabel.setBounds(30,30, 140, 40);
	amountLabel.setFont(new Font("Arial",Font.PLAIN,14));
	amountLabel.setForeground(new Color(0,80,0));
	amountField.setFont(new Font("Arial",Font.PLAIN,13));
	amountField.setBounds(160,40, 100, 20);
	amountField.setBorder(BorderFactory.createLineBorder(Color.BLUE));
	
	dpanel.add(amountLabel);
	dpanel.add(amountField);
	
	JButton ok=new JButton("OK");
	ok.setBounds(60,80, 80, 30);
	ok.setFont(new Font("Arial",Font.BOLD,12));
	dpanel.add(ok);
	
	ok.addActionListener(new ActionListener() {

		@Override
		public void actionPerformed(ActionEvent e) {
	      value=amountField.getText();
	      if (value.isEmpty()) {JOptionPane.showMessageDialog(depositframe,"Enter the value");
	      }else {
	      if (title=="Change Pin") {
	    	  String sql="Update users  set pin=? where account_no=?";
	    	  if(!value.matches("\\d+")) {
	    		  JOptionPane.showMessageDialog(depositframe,"Pin must be numeric!"); 
	    	  }
	    	  else {
			      try(PreparedStatement stmt=conn.prepareStatement(sql)){
  	                  stmt.setString(1,value);
  	                  stmt.setString(2,acc);
                      stmt.executeUpdate();
                      JOptionPane.showMessageDialog(depositframe,"Pin changed");
                      
                      String email=getEmailFromDB(acc);
                      String body="Dear Customer your ATM pin has been changed!";
                      MailService.sendMail(email,"Pin Change Alert",body);
                      depositframe.dispose();
			          }
                  catch(Exception t) {
        	          JOptionPane.showMessageDialog(depositframe,"Something went wrong!");
                  }
	    	  }
		  }else if(title=="Withdraw") {
			 String check="Select balance from users where account_no=?";
			 String sql="Update users  set balance=balance-? where account_no=?";
			 String txn="insert into transactions(account_no, txn_type, amount) values(?,?,?)";
			  try(PreparedStatement chstmt=conn.prepareStatement(check);
				  PreparedStatement sqlstmt=conn.prepareStatement(sql);
				  PreparedStatement txnstmt=conn.prepareStatement(txn); ){
				  chstmt.setString(1, acc);
				  ResultSet rs=chstmt.executeQuery();
				  if(rs.next()) {
				  double currentBalance=rs.getDouble("balance");
				    if(currentBalance>=Double.parseDouble(value)) {
 	                    sqlstmt.setString(1,value);
 	                    sqlstmt.setString(2,acc);
                        sqlstmt.executeUpdate();
                        txnstmt.setString(1, acc);
                        txnstmt.setString(2, "WITHDRAW");
                        txnstmt.setString(3, value);
                        txnstmt.executeUpdate();
                        String email=getEmailFromDB(acc);
                        String body="Dear Customer, Rs "+value+" has been withdrawn from your ATM. Your current balance is Rs "+currentBalance;
                        MailService.sendMail(email,"Withdrawal Alert",body);
                        JOptionPane.showMessageDialog(depositframe,"Done!");
                        depositframe.dispose();
                     }else {
                    	 JOptionPane.showMessageDialog(depositframe,"Insufficient Balance!");
                    	 depositframe.dispose();
                      }
                    }
               }catch(Exception t) {
     	          JOptionPane.showMessageDialog(depositframe,"Something went wrong!");
               }
		
		}else if(title=="Deposit") {
			String check="Select balance from users where account_no=?";
			String txn="insert into transactions(account_no, txn_type, amount) values(?,?,?)";
			String sql="Update users  set balance=balance+? where account_no=?";
			  try(PreparedStatement chstmt=conn.prepareStatement(check);
				  PreparedStatement sqlstmt=conn.prepareStatement(sql);
			      PreparedStatement txnstmt=conn.prepareStatement(txn);	  ){
				  chstmt.setString(1, acc);
				  ResultSet rs=chstmt.executeQuery();
				  if(rs.next()) {
				  double currentBalance=rs.getDouble("balance");
				   
	                   sqlstmt.setString(1,value);
	                   sqlstmt.setString(2,acc);
                       sqlstmt.executeUpdate();
                       txnstmt.setString(1, acc);
                       txnstmt.setString(2, "DEPOSIT");
                       txnstmt.setString(3, value);
                       txnstmt.executeUpdate();
                       String email=getEmailFromDB(acc);
                       String body="Dear Customer, Rs "+value+" has been deposited to your ATM. Your current balance is Rs "+currentBalance;
                       MailService.sendMail(email,"Deposit Alert",body);
                       JOptionPane.showMessageDialog(depositframe,"Done!");
                       depositframe.dispose();
                    
                   }
              }catch(Exception t) {
    	          JOptionPane.showMessageDialog(depositframe,"Something went wrong!");
              }
			
		}
		}
		
		}	
		
	});
	
	
	JButton cancel=new JButton("Cancel");
	cancel.setBounds(160,80, 80, 30);
	cancel.setFont(new Font("Arial",Font.BOLD,12));
	dpanel.add(cancel);
	
	cancel.addActionListener(new ActionListener() {

		@Override
		public void actionPerformed(ActionEvent e) {
			
	       //  res=false;
			depositframe.dispose();
		}
		
	});
	
	
	
	depositframe.setVisible(true);
	return value;
 }
}
