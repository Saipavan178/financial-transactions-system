package bankmanagment;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Balance_enquiry extends JFrame implements ActionListener{
	
	JLabel l2;
	String pin;
	JButton b1;
	
	Balance_enquiry(String pin){
		this.pin=pin;
		setName("icon/img.png");
		ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource(getName()));
		Image i2=i1.getImage().getScaledInstance(1500, 850,Image.SCALE_DEFAULT);
		ImageIcon i3= new ImageIcon(i2);
		JLabel image=new JLabel(i3);
		image.setBounds(0,0,1500,850);
		add(image);
	
		
		setName("Your Current balance Rs:");
		JLabel l1=new JLabel(getName());
		l1.setFont(new Font("", Font.BOLD,21));
		l1.setBounds(430, 400, 500, 40);
		l1.setForeground(Color.BLACK);
		image.add(l1);
		
		
		l2=new JLabel();
		l2.setFont(new Font("", Font.BOLD,18));
		l2.setBounds(430, 425, 500, 40);
		l2.setForeground(Color.BLACK);
		image.add(l2);
		
		
		
		 b1=new  JButton("BACK");
		 b1.setFont(new Font("", Font.BOLD, 22));
		 b1.setBackground(new Color(65, 125,128));
		 b1.setForeground(Color.WHITE);
		 b1.setBounds(730, 490, 150, 25);
		 b1.addActionListener(this);
		 image.add(b1);
	
		 int balance=0;
		 
		 try {
			Conn conn=new Conn();
			String q="SELECT * FROM banksystem.bank WHERE pin='" + pin + "'";
			ResultSet resultSet= conn.st.executeQuery(q);
		
			while(resultSet.next()) {
				if(resultSet.getString("type").equals("Deposit")) {
				 balance+=Integer.parseInt(resultSet.getString("amount"));	
				}else {
					balance-=Integer.parseInt(resultSet.getString("amount"));	
				}
			}
			 
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		 
	l2.setText(""+balance);	 
			setLayout(null);
	        setSize(1500,1150);
	        setLocation(0, 0);
	        setVisible(true);
	
		
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
		setVisible(false);
		new Main_Class(pin);
		
	}
	
	
	public static void main(String[] args) {
		new Balance_enquiry(" ");
	}

}
