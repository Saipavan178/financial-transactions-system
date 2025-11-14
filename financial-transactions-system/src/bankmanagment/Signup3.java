package bankmanagment;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;

public class Signup3 extends JFrame implements ActionListener{
	  
	JRadioButton r1,r2,r3,r4;
	JCheckBox c1,c2,c3,c4,c5,c6;
	JButton s,c;
	String formno;
	
	
	
	Signup3( String formno){
	this.formno=formno;	
		setTitle("APPLCATION FORM");	
		
		setName("icon2/peo.png");
		ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource(getName()));
		Image i2=i1.getImage().getScaledInstance(180, 80,Image.SCALE_DEFAULT);
		ImageIcon i3= new ImageIcon(i2);
		JLabel image=new JLabel(i3);
		image.setBounds(80,23,180,80);
		add(image);
		
		setName("Page 3:");
		JLabel l1=new JLabel(getName());
		l1.setFont(new Font("", Font.BOLD,22));
		l1.setBounds(280, 40, 400, 40);
		add(l1);
		
		setName("Addtional Details");
		JLabel l2=new JLabel(getName());
		l2.setFont(new Font("", Font.BOLD,22));
		l2.setBounds(280,70,400,40);
		add(l2);
	
		
		
		setName("Addtional Type");
		JLabel l3=new JLabel(getName());
		l3.setFont(new Font("", Font.BOLD,18));
		l3.setBounds(100,140,200,30);
		add(l3);
	
		setName("Saving Account");
		r1=new JRadioButton(getName());
		r1.setFont(new Font("", Font.BOLD,16));
		r1.setBackground(new Color(255,153 ,204));
		r1.setBounds(100,180,150,30);
		add(r1);

		
		setName("Fixed Saving Account");
		r2=new JRadioButton(getName());
		r2.setFont(new Font("", Font.BOLD,16));
		r2.setBackground(new Color(255,153 ,204));
		r2.setBounds(100,220,220,30);
		add(r2);

		setName("Current Account");
		r3=new JRadioButton(getName());
		r3.setFont(new Font("", Font.BOLD,16));
		r3.setBackground(new Color(255,153 ,204));
		r3.setBounds(350,180,220,30);
		add(r3);
		
		
		
		setName("Recurring Deposit Account");
		r4=new JRadioButton(getName());
		r4.setFont(new Font("", Font.BOLD,16));
		r4.setBackground(new Color(255,153 ,204));
		r4.setBounds(350,220,260,30);
		add(r4);
		
		ButtonGroup buttonGroup=new ButtonGroup();
		buttonGroup.add(r1);
		buttonGroup.add(r2);
		buttonGroup.add(r3);
		buttonGroup.add(r4);
		  
		
		
		
		setName("Card Number:");
		JLabel l4=new JLabel(getName());
		l4.setFont(new Font("", Font.BOLD,22));
		l4.setBounds(100,300,200,30);
		add(l4);
		
		
		
		setName("(Your 16-digit Card Number)");
		JLabel l5=new JLabel(getName());
		l5.setFont(new Font("", Font.BOLD,12));
		l5.setBounds(100,330,200,30);
		add(l5);
		
		
		
		
		
		setName("XXXX-XXXX-XXXX-4841");
		JLabel l6=new JLabel(getName());
		l6.setFont(new Font("", Font.BOLD,22));
		l6.setBounds(330,300,280,30);
		add(l6);
		
		
		
		
		
		
		setName("(It would apper on atm card/cheque Book and Statements)");
		JLabel l7=new JLabel(getName());
		l7.setFont(new Font("", Font.BOLD,12));
		l7.setBounds(330,330,500,30);
		add(l7);
		
		
		setName("PIN:");
		JLabel l8=new JLabel(getName());
		l8.setFont(new Font("", Font.BOLD,22));
		l8.setBounds(100,365,200,30);
		add(l8);
		
		
		
		setName("XXXX");
		JLabel l9=new JLabel(getName());
		l9.setFont(new Font("", Font.BOLD,22));
		l9.setBounds(330,365,280,30);
		add(l9);
		
		
		setName("(4-digit password)");
		JLabel l10=new JLabel(getName());
		l10.setFont(new Font("", Font.BOLD,12));
		l10.setBounds(100,390,200,30);
		add(l10);
		
	
		
		setName("Service Required");
		JLabel l11=new JLabel(getName());
		l11.setFont(new Font("", Font.BOLD,22));
		l11.setBounds(100,420,200,30);
		add(l11);
	
		
		
		setName("ATM CARD");
		c1=new JCheckBox(getName());
		c1.setBackground(new Color(255,153 ,204));
		c1.setFont(new Font("", Font.BOLD,16));
		c1.setBounds(100,470,200,30);
		add(c1);
		
		
		
		
		
		setName("Mobile Banking ");
		c2=new JCheckBox(getName());
		c2.setBackground(new Color(255,153 ,204));
		c2.setFont(new Font("", Font.BOLD,16));
		c2.setBounds(100,510,200,30);
		add(c2);
		
		
		
		setName("Cheque Book");
		c3=new JCheckBox(getName());
		c3.setBackground(new Color(255,153 ,204));
		c3.setFont(new Font("", Font.BOLD,16));
		c3.setBounds(100,550,200,30);
		add(c3);
		
		
		
		setName("Internet Banking");
		c4=new JCheckBox(getName());
		c4.setBackground(new Color(255,153 ,204));
		c4.setFont(new Font("", Font.BOLD,16));
		c4.setBounds(360,470,200,30);
		add(c4);
		
		setName("EMAIL Alerts");
		c5=new JCheckBox(getName());
		c5.setBackground(new Color(255,153 ,204));
		c5.setFont(new Font("", Font.BOLD,16));
		c5.setBounds(360,510,200,30);
		add(c5);
		
		setName("E-Statment");
		c6=new JCheckBox(getName());
		c6.setBackground(new Color(255,153 ,204));
		c6.setFont(new Font("", Font.BOLD,16));
		c6.setBounds(360,550,200,30);
		add(c6);
		
		JCheckBox c7=new JCheckBox("I here by decleares that the  above entered details correct to  the best of my knowledge.");
		c7.setBackground(new Color(255,153 ,204));
		c7.setFont(new Font("", Font.BOLD,12));
		c7.setBounds(100,680,600,20);
		add(c7);
		
		
			setName("Form no:");
			JLabel l12=new JLabel(getName());
			l12.setFont(new Font("", Font.BOLD,14));
			l12.setBounds(650,10,100,30);
			add(l12);
			
			
			
			JLabel l13=new JLabel(formno);
			l13.setFont(new Font("", Font.BOLD,14));
			l13.setBounds(730,10,60,30);
			add(l13);
			
			
			s=new JButton("Submit");
			s.setFont(new Font("", Font.BOLD, 14));
			s.setBackground(Color.BLACK);
			s.setForeground(Color.WHITE);
			s.setBounds(250,720,100, 30);
			s.addActionListener(this);
			add(s);
       		
			
			
			c=new JButton("Cancel");
			c.setFont(new Font("", Font.BOLD, 14));
			c.setBackground(Color.BLACK);
			c.setForeground(Color.WHITE);
			c.setBounds(420,720,100, 30);
			c.addActionListener(this);
			add(c);
		
        setLayout(null);
        setSize(850,800);
        setLocation(400, 20);
        setForeground(new Color(250,208 ,76));
        getContentPane().setBackground(new Color(255,153 ,204));
        setVisible(true);
		
		
		
		
	}
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
	
		String atype=null;
		if (r1.isSelected()){
			atype="Saving Account";
		}else if(r2.isSelected()){
			atype="Fixed Saving Account";
		}else if(r3.isSelected()){
			atype="Current Account";
		}else if(r4.isSelected()){
			atype="Recurring Deposit Account";
		}
		
		
		Random ran=new Random();
		long first7=(ran.nextLong()% 90000000L)+ 1409963000000000L;
		String cardno=""+Math.abs(first7);
		
		
		long first3=(ran.nextLong()% 900L)+ 1000L;
		
		String pin=""+Math.abs(first3);
		
		
		
		
		String fac="";
		
		if(c1.isSelected()) {
			fac=fac+"ATM CARD";
			
		}else if(c2.isSelected()) {
			fac=fac+"Mobile Banking ";
			
		}else if(c3.isSelected()) {
			fac=fac+"Cheque Book";
		}else if(c4.isSelected()) {
			fac=fac+"Internet Banking";
		}else if(c5.isSelected()) {
			fac=fac+"EMAIL Alerts";
			
		}else if(c6.isSelected()) {
			fac=fac+"E-Statment";
		}
		
		try {
			if (e.getSource()==s) {
				if (atype.equals("")) {
					JOptionPane.showMessageDialog(null,"Fill all the fields");
				}else {
					Conn c1=new Conn();
					String q1="insert into banksystem.signupthree values('" + formno + "','" + atype + "','" + cardno + "','" + pin + "','" + fac+ "')";
					String q2="insert into banksystem.login values('" + formno + "','" + cardno + "','" + pin + "')";		
	
				c1.st.executeUpdate(q1);
				c1.st.executeUpdate(q2);
	
				new Deposit(pin);
				setVisible(false);
				
				
				}
				
				
				
			}else if(e.getSource()==c) {
				System.exit(0);
			}
			
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		
		
		
		
	}
	
	public static void main(String[] args) {
		
		
		
		
		new Signup3(" ");
	} 

}
