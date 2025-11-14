package bankmanagment;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.*;
import javax.swing.text.AbstractDocument;

public class Login  extends JFrame implements ActionListener{
	JLabel label1, label2,label3;
	JTextField jTextField2;
	JButton button1,button2,button3;
	JPasswordField passwordField3;
	
	
	Login(){
		
		
		 setTitle("bank mangement system");
		 setName("icon2/peo.png");
		 ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource(getName()));
		 Image i2=i1.getImage().getScaledInstance(180, 80,Image.SCALE_DEFAULT);
		 ImageIcon i3= new ImageIcon(i2);
		 JLabel image=new JLabel(i3);
		 image.setBounds(310,20,180,80);
		 add(image);
		 setLayout(null);
		 setName("icon/card.png");
		 ImageIcon ii1= new ImageIcon(ClassLoader.getSystemResource(getName()));
		 Image ii2= ii1.getImage().getScaledInstance(100, 100,Image.SCALE_DEFAULT);
		 ImageIcon ii3= new ImageIcon(ii2);
		 JLabel image2= new JLabel(ii3);
		 image2.setBounds(650, 320, 100, 100);
		 add(image2);
		 setLayout(null);
		 
		 
		 
		
		setName("Welcome to ATM");
		label1 =new JLabel(getName());
		label1.setForeground(Color.white);
		label1.setFont(new Font( "AvantGarde",Font.BOLD, 38));
		label1.setBounds(250, 125,450, 40);
		add(label1);
		
		
		
		
		
		
		setName("Card No:");
		label2 =new JLabel(getName());
		label2.setForeground(Color.white);
		label2.setFont(new Font( "AvantGarde",Font.BOLD, 28));
		label2.setBounds(150, 140,200, 100);
		add(label2);
		
		
		
		
		jTextField2=new JTextField(15);
		jTextField2.setBounds(280, 177, 230,30);
		jTextField2.setFont(new Font("", Font.BOLD, 14));
		jTextField2.setDocument(new JTextFieldLimit(16));
		add(jTextField2);
		
		
		
		
		setName("PIN:");
		label3 =new JLabel(getName());
		label3.setForeground(Color.white);
		label3.setFont(new Font( "AvantGarde",Font.BOLD, 28));
		label3.setBounds(150, 190,200, 100);
		add(label3);
		
		
		
		
		
		 passwordField3=new JPasswordField(15);
		passwordField3.setBounds(280, 225,230, 30);
		passwordField3.setFont(new Font("", Font.BOLD, 15));
		passwordField3.setDocument(new JTextFieldLimit(4));
		add(passwordField3);
		
		
		
		
		
		
		
		setName("SIGN IN");
		button1=new JButton(getName());
		button1.setFont(new Font("", Font.BOLD,14));
		button1.setForeground(Color.white);
		button1.setBackground(Color.BLACK);
		button1.setBounds(280, 300, 100, 30);
		button1.addActionListener(this);
		add(button1);
		
		
		
		
		
		
		setName("CLEAR");
		button2=new JButton(getName());
		button2.setFont(new Font("", Font.BOLD,14));
		button2.setForeground(Color.white);
		button2.setBackground(Color.BLACK);
		button2.setBounds(410, 300, 100, 30);
		button2.addActionListener(this);
		add(button2);
		
		
		
		
		
		setName("SIGN UP");
		button3=new JButton(getName());
		button3.setFont(new Font("", Font.BOLD,14));
		button3.setForeground(Color.white);
		button3.setBackground(Color.BLACK);
		button3.setBounds(280, 340, 230, 30);
		button3.addActionListener(this);
		add(button3);
		
		
		 setName("icon/backbg.png");
		 ImageIcon iii1= new ImageIcon(ClassLoader.getSystemResource(getName()));
		 Image iii2= iii1.getImage().getScaledInstance(850, 480,Image.SCALE_DEFAULT);
		 ImageIcon iii3= new ImageIcon(iii2);
		 JLabel image3= new JLabel(iii3);
		 image3.setBounds(0, 0, 850, 480);
		add(image3);
		setLayout(null);
		

		
		
		setSize(850, 480);
		setLocation(450, 200);
		setVisible(true);
		
		
	}
	
	
	
	public void actionPerformed(ActionEvent e) {
	try {
		
		
		if (e.getSource()==button1) {
			Conn c=new Conn();
			String cardno=jTextField2.getText();
			String pin=passwordField3.getText();
			
			String q="SELECT * FROM banksystem.login WHERE card_no='" + cardno + "' AND pin='" + pin + "'";
			ResultSet resultSet= c.st.executeQuery(q);
			
			
			if(resultSet.next()) {
				setVisible(false);
				new Main_Class(pin);
			}else {
				JOptionPane.showMessageDialog(null, "Incorrect Card Number or PIN");
			}
			
			
		}else if(e.getSource()==button2){
			jTextField2.setText("");
			passwordField3.setText("");
			
		}else if(e.getSource()==button3) {
			new Signup();
			setVisible(false);
			
		}
		
	} catch (Exception e2) {
	e2.printStackTrace();
	}
		
	}
   public static void main(String[] args) {
	new Login();
}

}
