package bankmanagment;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.util.Date;


public class Deposit extends JFrame implements ActionListener{

		String pin;
		JTextField textField;
	
		JButton b1,b2;
		Deposit(String pin){
		this.pin=pin;
		
		
		setName("icon/img.png");
		ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource(getName()));
		Image i2=i1.getImage().getScaledInstance(1500, 850,Image.SCALE_DEFAULT);
		ImageIcon i3= new ImageIcon(i2);
		JLabel image=new JLabel(i3);
		image.setBounds(0,0,1500,850);
		add(image);
		
		
		
			setName("Enter amount deposit you want to deposit");
			JLabel l1=new JLabel(getName());
			l1.setFont(new Font("", Font.BOLD,22));
			l1.setBounds(430, 400, 500, 40);
			l1.setForeground(Color.BLACK);
			image.add(l1);
		
		
		
		 textField =new  JTextField();
		 textField.setFont(new Font("", Font.BOLD, 22));
		 textField.setBackground(new Color(65, 125,128));
		 textField.setForeground(Color.WHITE);
		 textField.setBounds(430, 450, 320, 30);
		 image.add(textField);
		
		
		 b1=new  JButton("DEPOSIT");
		 b1.setFont(new Font("", Font.BOLD, 22));
		 b1.setBackground(new Color(65, 125,128));
		 b1.setForeground(Color.WHITE);
		 b1.setBounds(730, 490, 150, 25);
		 b1.addActionListener(this);
		 image.add(b1);
	
		 
		 
		 
		 b2=new  JButton("BACK");
		 b2.setFont(new Font("", Font.BOLD, 22));
		 b2.setBackground(new Color(65, 125,128));
		 b2.setForeground(Color.WHITE);
		 b2.setBounds(730, 522, 150, 25);
		 b2.addActionListener(this);
		 image.add(b2);
		 
		 
		 
		
			setLayout(null);
	        setSize(1500,1150);
	        setLocation(0, 0);
	        setVisible(true);
			
		
		
		
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		try {
			String amount=textField.getText();
			Date date=new Date();
			
			if(e.getSource()==b1) {
				
				if(textField.getText().equals("")) {
				JOptionPane.showMessageDialog(null, "Please enter the Amount you want to Deposit ");				
			}else {
				Conn conn=new Conn();
				String q="insert into banksystem.bank values('" + pin+ "','" + date + "','Deposit','" + amount + "')";
				conn.st.executeUpdate(q);
				JOptionPane.showMessageDialog(null, "Rs."+amount+"Deposited Successfully");
				
				setVisible(false);
					new Main_Class(pin);
				
			}
			
			}else if(e.getSource()==b2) {
				setVisible(false);
				new Main_Class(pin);
				
			}
			
		} catch (Exception e2) {
		
			e2.printStackTrace();
			// TODO: handle exception
		}
		
	}
	
  public static void main(String[] args) {
	
	  new Deposit(" ");
}	
	
}
