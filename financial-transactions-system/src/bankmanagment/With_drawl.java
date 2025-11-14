package bankmanagment;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class With_drawl extends JFrame implements ActionListener {
	
	
	String pin;
	JTextField textField;

	JButton b1,b2;

	With_drawl(String  pin){
		this.pin=pin;
		
		
		
		setName("icon/img.png");
		ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource(getName()));
		Image i2=i1.getImage().getScaledInstance(1500, 850,Image.SCALE_DEFAULT);
		ImageIcon i3= new ImageIcon(i2);
		JLabel image=new JLabel(i3);
		image.setBounds(0,0,1500,850);
		add(image);
		
		
		
		setName("MAXIMUM WITHDRAWAL IS RS.10,000");
		JLabel l1=new JLabel(getName());
		l1.setFont(new Font("", Font.BOLD,21));
		l1.setBounds(430, 400, 500, 40);
		l1.setForeground(Color.BLACK);
		image.add(l1);
		
		setName("PLEASE ENTER YOUR AMOUNT");
		JLabel l2=new JLabel(getName());
		l2.setFont(new Font("", Font.BOLD,18));
		l2.setBounds(430, 440, 500, 40);
		l2.setForeground(Color.BLACK);
		image.add(l2);
		
		
		
		
		textField =new  JTextField();
		 textField.setFont(new Font("", Font.BOLD, 22));
		 textField.setBackground(new Color(65, 125,128));
		 textField.setForeground(Color.WHITE);
		 textField.setBounds(430, 480, 290, 30);
		 image.add(textField);
		
		
		 b1=new  JButton("WITHDRAW");
		 b1.setFont(new Font("", Font.BOLD, 19));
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
		// TODO Auto-generated method stub
		
		
		if (e.getSource()==b1) {
			
		
		try {
			String amount=textField.getText();
			Date date=new Date();
			if (textField.getText().equals("")) {
				JOptionPane.showMessageDialog(null, "Please enter the Amount  you want  to withdraw");
			}else {
				Conn conn=new Conn();
				String q="SELECT * FROM banksystem.bank WHERE pin='" + pin + "'";
				ResultSet resultSet= conn.st.executeQuery(q);
				int balance=0;
				while(resultSet.next()) {
					if(resultSet.getString("type").equals("Deposit")) {
					 balance+=Integer.parseInt(resultSet.getString("amount"));	
					}else {
						balance-=Integer.parseInt(resultSet.getString("amount"));	
					}
				}
			if (balance<Integer.parseInt(amount)) {
				JOptionPane.showMessageDialog(null, "Insuffient Balance");
				return;
			}
			int amo = Integer.parseInt(amount);
			 if (amo > 10000) {
		            JOptionPane.showMessageDialog(null, "Maximum withdrawal limit is Rs. 10,000");
		            return;
		        }
			String q1="insert into banksystem.bank values('" + pin+ "','" + date + "','withdrawl','" + amount + "')";
			conn.st.executeUpdate(q1);
			JOptionPane.showMessageDialog(null, "Rs."+amount+"Debited Successfully");
			setVisible(false);
				new Main_Class(pin);
			}
			
		} catch (Exception e2) {
			// TODO: handle exception
		}
		
		}else if(e.getSource()==b2) {
			setVisible(false);
			new Main_Class(pin);
		}
		
	}
	
	public static void main(String[] args) {
		new With_drawl(" ");
	} 
}
