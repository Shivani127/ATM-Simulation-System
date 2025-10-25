package com.atmstimulation;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;

import javax.swing.*;

public class ATMapp{
	static Login login;
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable (){
			public void run() {
			login=new Login();
			login.createLoginPage();
			}
		});

	}


}
