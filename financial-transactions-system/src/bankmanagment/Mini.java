package bankmanagment;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Mini  extends JFrame implements ActionListener{
	
	
	String pin;
	JButton b1;
	
	 Mini(String pin){
		 this.pin=pin;
		 
		 getContentPane().setBackground(new Color(0, 204, 204));
		 setSize(400, 600);
		 setLocation(20,20);
		 
		 setLayout(null);
		 
		 
		 
		 JLabel label1=new JLabel();
		 label1.setBounds(20, 140, 400, 200);
		 
		 add(label1);
		 

		 JLabel label2=new JLabel("TechCoder A.V");
		 label2.setBounds(150, 20, 200, 20);
		 label2.setFont(new Font("", Font.BOLD, 15));
		 add(label2);

		 
		 
		 
		 
		 JLabel label3=new JLabel();
		 label3.setBounds(20, 80, 300, 20);
		 
		 add(label3);

		 JLabel label4=new JLabel();
		 label4.setBounds(20, 400, 300, 20);
		 
		 add(label4);

		 
		 try {
			 
			 
			 Conn conn=new Conn();
			 
			 String q="select*from banksystem.login where pin='"+pin+"'";
			 ResultSet rs=conn.st.executeQuery(q);
			 
			 while (rs.next()) {
				label3.setText("Card Number:"+rs.getString("card_no").substring(0,4)+"XXXXXXXX"+rs.getString("card_no").substring(12));
	
			 
			 
			 }
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		
		}
		 
		 
		 try {
			 int balance=0;
			 Conn conn=new Conn();
			 
			 String q="select*from banksystem.bank where pin='"+pin+"'";
			 ResultSet rs=conn.st.executeQuery(q);
			 
				while(rs.next()) {
					
					label1.setText(label1.getText()+"<html>"+rs.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("amount")+"<br><br><html>");
					if(rs.getString("type").equals("Deposit")) {
					 balance+=Integer.parseInt(rs.getString("amount"));	
					}else {
						balance-=Integer.parseInt(rs.getString("amount"));	
					}
				}
				label4.setText("Your Total Balance is Rs"+balance);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		 
		 
		 b1=new JButton("EXIT");
		 b1.setBounds(20, 500, 100, 25);
			b1.setBackground(new Color(65, 125, 128));
			b1.setForeground(Color.WHITE);
			b1.addActionListener(this);
			add(b1);
			setVisible(true);

		
		
		 
		 
		 
		 
		 
		 
	 }
	
	
	
	 
	 
	 @Override
	public void actionPerformed(ActionEvent e) {
	if (e.getSource()==b1) {
		new  Main_Class(pin);
		setVisible(false);
	}
		
	}	
	public static void main(String[] args) {
		new Mini(" ");
	}

}
