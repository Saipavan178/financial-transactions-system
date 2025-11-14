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
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Pin extends JFrame implements ActionListener {
	
	JButton b1,b2;
	JPasswordField p1,p2;

	String pin;
	
	
		Pin(String pin){
		
				this.pin=pin;		
			setName("icon/img.png");
			ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource(getName()));
			Image i2=i1.getImage().getScaledInstance(1500, 850,Image.SCALE_DEFAULT);
			ImageIcon i3= new ImageIcon(i2);
			JLabel image=new JLabel(i3);
			image.setBounds(0,0,1500,850);
			add(image);
		
		

			setName("CHANGE YOUR PIN");
			JLabel l1=new JLabel(getName());
			l1.setFont(new Font("", Font.BOLD,20));
			l1.setBounds(420, 390, 500, 30);
			l1.setForeground(Color.BLACK);
			image.add(l1);
	
		
		
		
		
		
			setName("NEW PIN");
			JLabel l2=new JLabel(getName());
			l2.setFont(new Font("", Font.BOLD,19));
			l2.setBounds(420, 430,300, 30);
			l2.setForeground(Color.BLACK);
			image.add(l2);
	
			p1=new  JPasswordField();
			p1.setFont(new Font("", Font.BOLD, 22));
			p1.setBackground(new Color(65, 125,128));
			p1.setForeground(Color.WHITE);
			p1.setBounds(540, 433, 150, 25);
			image.add(p1);
		
		
		
	
		 
		 
		 
		    setName("Re-NEW PIN");
			JLabel l3=new JLabel(getName());
			l3.setFont(new Font("", Font.BOLD,19));
			l3.setBounds(420, 330, 400, 300);
			l3.setForeground(Color.BLACK);
			image.add(l3);
		
			 p2=new  JPasswordField();
			 p2.setFont(new Font("", Font.BOLD, 22));
			 p2.setBackground(new Color(65, 125,128));
			 p2.setForeground(Color.WHITE);
			 p2.setBounds(540, 470, 150, 25);
			 image.add(p2);
			
		
		
		
		
		
		 b1=new  JButton("CHANGE");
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
	
	 
	public void actionPerformed(ActionEvent e) {
		
		
		
			
	try {
		String pin1=p1.getText();
		String pin2=p2.getText();
		if (!pin1.equals(pin2)) {
			
			JOptionPane.showMessageDialog(null, "Entered PIN does not match");
			return;
		}
		
		if (e.getSource()==b1) {
			
			if (p1.getText().equals("")) {
				JOptionPane.showMessageDialog(null,"Enter  New Pin");
				return;
			
			}
			
			if (p2.getText().equals("")) {
				JOptionPane.showMessageDialog(null,"Re-Enter  New Pin");
			
			return;
			
			
			 
			
		}
		
	
			Conn conn=new Conn();
			String q1="update  banksystem.bank set pin='"+pin1+"' where pin='"+pin+"'";
			String q2="update  banksystem.login set pin='"+pin1+"' where pin='"+pin+"'";
			String q3="update  banksystem.signupthree set pin='"+pin1+"' where pin='"+pin+"'";
			
			conn.st.executeUpdate(q1);
			conn.st.executeUpdate(q2);
			conn.st.executeUpdate(q3);
			
			
			JOptionPane.showMessageDialog(null, "PIN changed successfully");
			setVisible(false);
			new Main_Class(pin);
			
			
			
		}else if(e.getSource()==b2) {
			new Main_Class(pin);
			setVisible(false);
		}
		
		
		
		
	}
		
	 catch (Exception e2) {
		// TODO: handle exception
		e2.printStackTrace();
	
	}
		 
		 
		 
		 
		 
		 
	}
	
	
	public static void main(String[] args) {
		new Pin(" ");
	}
}
