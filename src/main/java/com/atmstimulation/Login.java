package com.atmstimulation;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

import javax.swing.*;
import javax.swing.border.Border;

public class Login {
	
    private JFrame frame;
    private JPanel panel;
    private int accno,pin;
    ConnectDB connection=new ConnectDB();
    Connection conn=connection.connect();
    
    
    public void createLoginPage() {
    	frame=new JFrame();
    	this.frame.setTitle("Login Page");
    	this.frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    	this.frame.setSize(540,400);
    	this.frame.setLocationRelativeTo(null);
    	this.frame.setResizable(false);
    	this.frame.setLayout(new BorderLayout());
    	
    	JPanel welcomepanel=new JPanel(new BorderLayout());
    	welcomepanel.setBackground(Color.LIGHT_GRAY);
    	welcomepanel.setPreferredSize(new Dimension(0,80));
    	JLabel welcomeLabel=new JLabel("Welcome to ABC Bank ATM !",JLabel.CENTER);
    	welcomeLabel.setForeground(Color.BLUE);
    	welcomeLabel.setFont(new Font("SansSerif",Font.ITALIC,22));
    	welcomepanel.add(welcomeLabel,BorderLayout.CENTER);
    	frame.add(welcomepanel,BorderLayout.NORTH);
    	
    	JPanel imgpanel=new JPanel(new BorderLayout());
    	JLabel imgLabel=new JLabel();
    	ImageIcon atmimage=new ImageIcon(getClass().getResource("/atmlogin.png"));
    	imgLabel.setIcon(atmimage);
    	imgLabel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
    	imgpanel.add(imgLabel,BorderLayout.CENTER);
    	imgpanel.setBackground(Color.LIGHT_GRAY);
    	frame.add(imgpanel,BorderLayout.WEST);
 
    	panel=new JPanel();
    	panel.setLayout(null);
    	panel.setBackground(Color.LIGHT_GRAY);
    	frame.add(panel,BorderLayout.CENTER);
    	
    	
    	JLabel accnolabel=new JLabel("Account No. : ");
    	JTextField accnofield=new JTextField(15);
    	
    	accnolabel.setBounds(10,80, 140, 20);
    	accnolabel.setFont(new Font("Arial",Font.PLAIN,14));
    	accnofield.setBounds(100,80, 140, 20);
    	accnofield.setBorder(BorderFactory.createLineBorder(Color.BLUE));
    	panel.add(accnolabel);
    	panel.add(accnofield);
    	
    	JLabel pinlabel=new JLabel("ATM Pin       :");
    	JPasswordField pinfield=new JPasswordField(10);
    	
    	pinlabel.setBounds(10,130, 140, 20);
    	pinlabel.setFont(new Font("Arial",Font.PLAIN,14));
    	pinfield.setBounds(100,130, 140, 20);
    	pinfield.setBorder(BorderFactory.createLineBorder(Color.BLUE));
    	
    	panel.add(pinlabel);
    	panel.add(pinfield);
    	
    	
    	JButton loginbutton=new JButton("Login");
    	loginbutton.setBounds(20, 170, 100, 30);
    	panel.add(loginbutton);
    	
    	
    	loginbutton.addActionListener(new ActionListener (){

			@Override
			public void actionPerformed(ActionEvent e) {
				boolean res=loginfun(accnofield.getText(),pinfield.getPassword());
				if(res) {
					
					Dashboard dashboard=new Dashboard(accnofield.getText());
					accnofield.setText("");
					pinfield.setText("");
					frame.setVisible(false);
				}else {
					JOptionPane.showMessageDialog(frame,"Invalid credentials");
				}
			}
    		
    	});
    	
    	JButton register=new JButton("Register");
    	register.setBounds(140, 170, 100, 30);
    	panel.add(register);
    	
    	register.addActionListener(new ActionListener (){

			@Override
			public void actionPerformed(ActionEvent e) {
				Register register=new Register();
				accnofield.setText("");
				pinfield.setText("");
				frame.setVisible(false);
			}
    		
    	});
    	
    	JButton forgotPass=new JButton("Forgot Pin");
    	forgotPass.setBounds(130, 210, 140, 20);
    	forgotPass.setOpaque(false);
    	forgotPass.setContentAreaFilled(false);
    	forgotPass.setBorderPainted(false);
    	forgotPass.setForeground(new Color(220,0,0));
    	forgotPass.setFocusable(false);
    	forgotPass.setFont(new Font("Arial",Font.HANGING_BASELINE,12));
    	panel.add(forgotPass);
    	
    	forgotPass.addActionListener(new ActionListener (){

			@Override
			public void actionPerformed(ActionEvent e) {
			  if(accnofield.getText()=="" || accnofield.getText().isEmpty()) 
				  JOptionPane.showMessageDialog(frame,"Please enter account no."); 
			  else
			      forgetPass(accnofield.getText());
			}
    		
    	});
    	
    	
    	
    	openLogin();
    	   	
    }
    
        private boolean loginfun(String accno,char pin[]) {
        	
        	String intpin=String.valueOf(pin);
        	//String url="jdbc:mysql://localhost:3306/atmproject";
        	String sql="Select * from users where account_no=? AND pin=?";
            try(PreparedStatement stmt=conn.prepareStatement(sql))
            		{
            	     stmt.setString(1,accno);
            	     stmt.setString(2,intpin);
            	     
            	    ResultSet rs=stmt.executeQuery();
            	    return rs.next();
            }catch(Exception e) {
            	e.printStackTrace();
            	return false;
            }
        	
        	
        }
        
        private void forgetPass(String accNo) {
        	 Popup formail=new Popup();
        	 int pin = 1000 + new java.util.Random().nextInt(9000);
        	 
             String sql="Update users  set pin=? where account_no=?";
             try (PreparedStatement stmt=conn.prepareStatement(sql)	){
            	 stmt.setInt(1,pin);
            	 stmt.setString(2,accNo);
            	 stmt.executeUpdate();
            	 
            	 String email=formail.getEmailFromDB(accNo);
            	 String body="Your temporary pin is "+pin+"\n \\n Suggested : Please login and change your pin.";
                 MailService.sendMail(email,"Temporary Pin",body);
                 JOptionPane.showMessageDialog(frame,"Temporary Pin has been sent to your registered email id.");
            	 
            	 
             }catch(Exception t) {
   	          JOptionPane.showMessageDialog(frame,"Something went wrong!");
             }
        }
        
        public void openLogin() {
        	this.frame.setVisible(true); 
        }
    
      
}
