package bankmanagment;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

import javax.print.DocFlavor.STRING;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class Fast_Cash extends JFrame implements ActionListener {


	JButton b1,b2,b3,b4,b5,b6,b7;
	
	String pin;

	
	
	Fast_Cash(String pin){
		
		this.pin=pin;
		
		setName("icon/img.png");
		ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource(getName()));
		Image i2=i1.getImage().getScaledInstance(1500, 850,Image.SCALE_DEFAULT);
		ImageIcon i3= new ImageIcon(i2);
		JLabel image=new JLabel(i3);
		image.setBounds(0,0,1500,850);
		add(image);
		
		
		JLabel label=new JLabel("SELECT WITHDRAWL AMOUNT");
		
		label.setBounds(420, 395, 400, 35);
		label.setForeground(Color.BLACK);
		label.setFont(new Font("", Font.BOLD, 22));
		image.add(label);
		
		b1=new JButton("100");
		b1.setBounds(430, 462, 150, 20);
		b1.setBackground(new Color(65, 125, 128));
		b1.setForeground(Color.WHITE);
		b1.addActionListener(this);
		image.add(b1);
	
		
		b2=new JButton("500");
		b2.setBounds(725, 462, 150, 20);
		b2.setBackground(new Color(65, 125, 128));
		b2.setForeground(Color.WHITE);
		b2.addActionListener(this);
		image.add(b2);
		
		
		
		b3=new JButton("1000");
		b3.setBounds(430, 485, 150, 20);
		b3.setBackground(new Color(65, 125, 128));
		b3.setForeground(Color.WHITE);
		b3.addActionListener(this);
		image.add(b3);


		
		
		
		b4=new JButton("2000");
		b4.setBounds(725, 485, 150, 20);
		b4.setBackground(new Color(65, 125, 128));
		b4.setForeground(Color.WHITE);
		b4.addActionListener(this);
		image.add(b4);
		
		
		
		
		
		b5=new JButton("5000");
		b5.setBounds(430, 508, 150, 20);
		b5.setBackground(new Color(65, 125, 128));
		b5.setForeground(Color.WHITE);
		b5.addActionListener(this);
		image.add(b5);
		
		
		b6=new JButton("10000");
		b6.setBounds(725, 508, 150, 20);
		b6.setBackground(new Color(65, 125, 128));
		b6.setForeground(Color.WHITE);
		b6.addActionListener(this);
		image.add(b6);
		
		
		
		b7=new JButton("BACK");
		b7.setBounds(725, 532, 150, 15);
		b7.setBackground(new Color(65, 125, 128));
		b7.setForeground(Color.WHITE);
		b7.addActionListener(this);
		image.add(b7);
		
		
		
		
		
		
		
		
		
		

		setLayout(null);
        setSize(1500,1150);
        setLocation(0, 0);
        setVisible(true);
	
		
		
		
		

	}
	
	
	
	
	
	
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource()==b7) {
			setVisible(false);
			new Main_Class(pin);
		}else {
		String amount=((JButton)e.getSource()).getText();
		Conn conn=new Conn();
		Date date=new Date();
		try {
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
		String q1="insert into banksystem.bank values('" + pin+ "','" + date + "','withdrawl','" + amount + "')";
		conn.st.executeUpdate(q1);
		JOptionPane.showMessageDialog(null, "Rs."+amount+"Debited Successfully");
		setVisible(false);
			new Main_Class(pin);
		}
			
		 catch (Exception e2) {
				
			e2.printStackTrace();
		}
	}
	}
	
	public static void main(String[] args) {
		new Fast_Cash(" ");
	}
}
