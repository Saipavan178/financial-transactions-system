package bankmanagment;
import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;



public class Signup extends JFrame implements ActionListener{
	
	JRadioButton r1,r2,m1,m2,m3;
	
	JButton next;
	
	
	JTextField textname1, textFname1,textEmail1,textAdress1,textCity1,textPin1,textSt1;
	
	JDateChooser dateChooser;
	
	Random ran=new Random();
	 long first4=(ran.nextLong()% 9000L)+1000L;
	 
	 String first=" "+ Math.abs(first4);
	 
	Signup(){
		
		
		setTitle("APPLICATION FORM");
		
		
		setName("icon2/peo.png");
		ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource(getName()));
		Image i2=i1.getImage().getScaledInstance(180, 80,Image.SCALE_DEFAULT);
		ImageIcon i3= new ImageIcon(i2);
		JLabel image=new JLabel(i3);
		image.setBounds(25,85,180,80);
		add(image);
		
		  setName("APPLCATION NO:");
		  JLabel label1=new JLabel(getName()+first);
		  label1.setBounds(160, 20, 600,40);
		  label1.setFont(new Font("", Font.BOLD, 38));
		  add(label1);
		 
		setName("Page 1");
		JLabel label2=new JLabel(getName());
		label2.setBounds(330, 70, 600, 40);
		 label2.setFont(new Font("", Font.BOLD, 30));
		add(label2);
		
		
		setName("Personal Details");
		JLabel label3=new JLabel(getName());
		label3.setBounds(290, 100, 600, 40);
		 label3.setFont(new Font("", Font.BOLD, 22));
		add(label3);
		
		setName("Name");
		JLabel labelname=new JLabel(getName());
		labelname.setFont(new Font("", Font.BOLD, 20));
		labelname.setBounds(100, 190, 100, 30);
		add(labelname);
		
		textname1=new JTextField();
		textname1.setFont(new Font("", Font.BOLD, 14));
		textname1.setBounds(250, 190, 400, 30);
		add(textname1);
		
		
			
		setName("Father Name");
		JLabel labelname1=new JLabel(getName());
		labelname1.setFont(new Font("", Font.BOLD, 20));
		labelname1.setBounds(100, 240, 150, 50);
		add(labelname1);
		
		textFname1=new JTextField();
		textFname1.setFont(new Font("", Font.BOLD, 14));
		textFname1.setBounds(250, 250, 400, 30);
		add(textFname1);
		
		setName("DOB");
		JLabel dob=new JLabel(getName());
		dob.setFont(new Font("", Font.BOLD, 20));
		dob.setBounds(100, 290, 150, 50);
		add(dob);
		
		dateChooser=new JDateChooser();
		dateChooser.setForeground(new Color(153, 255, 153));
		dateChooser.setBounds(250, 300, 400, 30);
		add(dateChooser);
		
		
		
		
		setName("Gender");
		JLabel labelG=new JLabel(getName());
		labelG.setFont(new Font("", Font.BOLD, 20));
		labelG.setBounds(100, 335, 150, 50);
		add(labelG);
		
		setName("Male");
		r1 =new JRadioButton(getName());
		r1.setFont(new Font("", Font.BOLD, 14));
		r1.setBounds(300, 350, 60, 30);
		r1.setBackground(new Color(153, 255, 153));
		add(r1);
		
		
		setName("Female");
		r2 =new JRadioButton(getName());
		r2.setFont(new Font("", Font.BOLD, 14));
		r2.setBounds(450, 350, 90, 30);
		r2.setBackground(new Color(153, 255, 153));
		add(r2);
		
		
			ButtonGroup buttonGroup=new ButtonGroup();
			buttonGroup.add(r1);
			buttonGroup.add(r2);

		 	setName("Email");
			JLabel labelname5=new JLabel(getName());
			labelname5.setFont(new Font("", Font.BOLD, 20));
			labelname5.setBounds(100, 390, 150, 50);
			add(labelname5);
			
			textEmail1=new JTextField();
			textEmail1.setFont(new Font("", Font.BOLD, 14));
			textEmail1.setBounds(250, 400, 400, 30);
			add(textEmail1);

		 
			setName("Married Status");
			JLabel labelname6=new JLabel(getName());
			labelname6.setFont(new Font("", Font.BOLD, 20));
			labelname6.setBounds(100, 440, 150, 50);
			add(labelname6);
			
			
			setName("Married");
			m1=new JRadioButton(getName());
			m1.setBounds(300, 450, 100, 30);
			m1.setFont(new Font("", Font.BOLD, 14));
			m1.setBackground(new Color(153, 255, 153));
			add(m1);
			
			
			setName("UnMarried");
			m2=new JRadioButton(getName());
			m2.setBounds(420, 450, 100, 30);
			m2.setFont(new Font("", Font.BOLD, 14));
			m2.setBackground(new Color(153, 255, 153));
			add(m2);
			
			
			setName("Other");
			m3=new JRadioButton(getName());
			m3.setBounds(550, 450, 100, 30);
			m3.setFont(new Font("", Font.BOLD, 14));
			m3.setBackground(new Color(153, 255, 153));
			add(m3);
			
			ButtonGroup buttonGroup2=new ButtonGroup();
			
			buttonGroup2.add(m1);
			buttonGroup2.add(m2);
			buttonGroup2.add(m3);
			
			
			
			
			
			
			setName("Address");
			JLabel labelname7=new JLabel(getName());
			labelname7.setFont(new Font("", Font.BOLD, 20));
			labelname7.setBounds(100, 490, 150, 50);
			add(labelname7);
			
			textAdress1=new JTextField();
			textAdress1.setFont(new Font("", Font.BOLD, 14));
			textAdress1.setBounds(250, 500, 400, 30);
			add(textAdress1);


			
			setName("City");
			JLabel labelname9=new JLabel(getName());
			labelname9.setFont(new Font("", Font.BOLD, 20));
			labelname9.setBounds(100, 535, 150, 50);
			add(labelname9);
			
			textCity1=new JTextField();
			textCity1.setFont(new Font("", Font.BOLD, 14));
			textCity1.setBounds(250, 550, 400, 30);
			add(textCity1);

			
			
			setName("Pincode");
			JLabel labelname10=new JLabel(getName());
			labelname10.setFont(new Font("", Font.BOLD, 20));
			labelname10.setBounds(100, 580, 150, 50);
			add(labelname10);
			
			textPin1=new JTextField();
			textPin1.setFont(new Font("", Font.BOLD, 14));
			textPin1.setBounds(250, 590, 400, 30);
			add(textPin1);

			
			setName("State");
			JLabel labelname11=new JLabel(getName());
			labelname11.setFont(new Font("", Font.BOLD, 20));
			labelname11.setBounds(100, 620, 150, 50);
			add(labelname11);
			
			textSt1=new JTextField();
			textSt1.setFont(new Font("", Font.BOLD, 14));
			textSt1.setBounds(250, 630, 400, 30);
			add(textSt1);
			
			setName("Next");
			next=new JButton(getName());
			next.setFont(new Font("", Font.BOLD,14 ));
			next.setBackground(Color.BLACK);
			next.setForeground(Color.WHITE);
			next.setBounds(630,710,80,30);
			next.addActionListener(this);
			add(next);
			
			
			
			
			

			
			
			
		 
		 
		 
		
		
		
		
		
		getContentPane().setBackground(new Color(153, 255, 153));
		setLayout(null);
		setSize(850, 800);
		setLocation(360, 40);
		setVisible(true);
		
		
	

	}
	
	
	public void actionPerformed(ActionEvent e) {
		
		String formno=first;
		String name=textname1.getText();
		String fname=textFname1.getText();
		String dob=((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
		String gender=null;
		if(r1.isSelected()) {
			gender="Male";
		}else if(r2.isSelected()){
			gender="Female";
		}
		String  email=textEmail1.getText();
		String marital=null;
		if(m1.isSelected()) {
			marital="Married";
		}else if(m2.isSelected()) {
			marital="UnMarried";
		}else if(m3.isSelected()) {
			marital="Other";
		}
		
		String address=textAdress1.getText();
		String cityy=textCity1.getText();
		String pincode=textPin1.getText();
		String state=textSt1.getText();
		
		try {
			
			
			if (textname1.getText().equals("")) {
				JOptionPane.showMessageDialog(null, "Fill all the fileds");
			} else {
				Conn con1=new Conn();
				String q="insert into banksystem.signup values('" + formno + "','" + name + "','" + fname + "','" + dob + "','" + gender + "','" + email + "','" + marital + "','" + address + "','" + cityy + "','" + pincode + "','" + state + "')";
				con1.st.executeUpdate(q);
				new Signup2(first);
				setVisible(false);
				
				
			}
			
		} catch (Exception e2) {
			e2.printStackTrace();
		}		
		
		
	}
	
  public static void main(String[] args) {
	new Signup();
}
}
