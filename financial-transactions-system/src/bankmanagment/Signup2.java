package bankmanagment;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class Signup2 extends JFrame implements ActionListener{

	
	JComboBox<?> comboBox, comboBox2,comboBox3,comboBox4,comboBox5;
	JTextField jpan,aad;
	JRadioButton r1,r2,e1,e2;
	JButton next;
	
	
	String formno;
	
	
	
	Signup2(String formno){
		
	    setTitle("APPLCATION FORM");	
		
		setName("icon2/peo.png");
		ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource(getName()));
		Image i2=i1.getImage().getScaledInstance(180, 80,Image.SCALE_DEFAULT);
		ImageIcon i3= new ImageIcon(i2);
		JLabel image=new JLabel(i3);
		image.setBounds(20,5,180,80);
		add(image);
		
		this.formno=formno;
		
		
		setName("Page 2:");
		JLabel l1=new JLabel(getName());
		l1.setFont(new Font("", Font.BOLD,22));
		l1.setBounds(300, 30, 600, 40);
		add(l1);
		
		
		
		
		setName("Addtional Details");
		JLabel l2=new JLabel(getName());
		l2.setFont(new Font("", Font.BOLD,22));
		l2.setBounds(300,60,600,40);
		add(l2);
		
		setName("Religion:");
		JLabel l3=new JLabel(getName());
		l3.setFont(new Font("", Font.BOLD,18));
		l3.setBounds(100,120,100,30);
		add(l3);
		
		String religion[]= {"Hindu","Muslim","sikh","Christian","Other"};
		comboBox =new JComboBox<Object>(religion);
		comboBox.setBackground(new Color(252, 208, 76));
		comboBox.setBounds(350, 122, 320, 30);
		comboBox.setFont(new Font("", Font.BOLD, 14));
		add(comboBox);
		
		
		
		
		setName("Category:");
		JLabel l4=new JLabel(getName());
		l4.setFont(new Font("", Font.BOLD,18));
		l4.setBounds(100,160,100,30);
		add(l4);
		
		String category[]= {"Genral","OBC","ST","SC","Other"};
		comboBox2 =new JComboBox<Object>(category);
		comboBox2.setBackground(new Color(252, 208, 76));
		comboBox2.setBounds(350, 160, 320, 30);
		comboBox2.setFont(new Font("", Font.BOLD, 14));
		add(comboBox2);
		
		
		
		
		
		setName("Income:");
		JLabel l5=new JLabel(getName());
		l5.setFont(new Font("", Font.BOLD,18));
		l5.setBounds(100,200,100,30);
		add(l5);
		
		String income[]= {"null","<1,50,000","<2,50,000","5,00,000","Up to 10,00,000","Above 10,00,000"};
		comboBox3 =new JComboBox<Object>(income);
		comboBox3.setBackground(new Color(252, 208, 76));
		comboBox3.setBounds(350, 200, 320, 30);
		comboBox3.setFont(new Font("", Font.BOLD, 14));
		add(comboBox3);

		
		
		
		
		setName("Educational:");
		JLabel l6=new JLabel(getName());
		l6.setFont(new Font("", Font.BOLD,18));
		l6.setBounds(100,240,120,30);
		add(l6);
		
		String education[]= {"Non-Graduate","Graduate","Post-Graduate","Doctrate","Others"};
		comboBox4 =new JComboBox<Object>(education);
		comboBox4.setBackground(new Color(252, 208, 76));
		comboBox4.setBounds(350, 240, 320, 30);
		comboBox4.setFont(new Font("", Font.BOLD, 14));
		add(comboBox4);

		
		
		
		
		setName("Occupation:");
		JLabel l7=new JLabel(getName());
		l7.setFont(new Font("", Font.BOLD,18));
		l7.setBounds(100,280,120,30);
		add(l7);
		
		String occup[]= {"Salaried","Self-Employed","Business","Student","Retired","Others"};
		comboBox5 =new JComboBox<Object>(occup);
		comboBox5.setBackground(new Color(252, 208, 76));
		comboBox5.setBounds(350, 280, 320, 30);
		comboBox5.setFont(new Font("", Font.BOLD, 14));
		add(comboBox5);
		
		
		setName("Pan Number:");
		JLabel l8=new JLabel(getName());
		l8.setFont(new Font("", Font.BOLD,18));
		l8.setBounds(100,320,120,30);
		add(l8);
		 jpan =new  JTextField();
		 jpan.setFont(new Font("", Font.BOLD, 18));
		 jpan.setBackground(new Color(252, 209, 76));
		 jpan.setBounds(350, 320, 320, 30);
		 add(jpan);

		 setName("Aadhar Number:");
			JLabel l9=new JLabel(getName());
			l9.setFont(new Font("", Font.BOLD,18));
			l9.setBounds(100,360,160,30);
			add(l9);
			 aad =new  JTextField();
			 aad.setFont(new Font("", Font.BOLD, 18));
			 aad.setBackground(new Color(252, 209, 76));
			 aad.setBounds(350, 360, 320, 30);
			 add(aad);

			 
			 

			 	setName("Senior Citizen:");
				JLabel l10=new JLabel(getName());
				l10.setFont(new Font("", Font.BOLD,18));
				l10.setBounds(100,400,160,30);
				add(l10);
		 
		 
		 setName("NO");
		 r1=new JRadioButton(getName());
		 r1.setFont(new Font("", Font.BOLD, 18));
		 r1.setBackground(new Color(252, 209, 76));
		 r1.setBounds(450, 400, 100, 30);
		 add(r1);
		
		 
		 setName("YES");
		 r2=new JRadioButton(getName());
		 r2.setFont(new Font("", Font.BOLD, 18));
		 r2.setBackground(new Color(252, 209, 76));
		 r2.setBounds(350, 400, 100, 30);
		 add(r2);
		 
		 
		 
		 
		 
		 
		 
		 
		    setName("EXISTING ACCOUNT:");
			JLabel l11=new JLabel(getName());
			l11.setFont(new Font("", Font.BOLD,18));
			l11.setBounds(100,440,190,30);
			add(l11);
	 
	 
	         setName("NO");
	         e1=new JRadioButton(getName());
	         e1.setFont(new Font("", Font.BOLD, 18));
	         e1.setBackground(new Color(252, 209, 76));
	         e1.setBounds(450, 440, 100, 30);
	         add(e1);
	
	 
	         setName("YES");
	         e2=new JRadioButton(getName());
	         e2.setFont(new Font("", Font.BOLD, 18));
	         e2.setBackground(new Color(252, 209, 76));
	         e2.setBounds(350, 440, 100, 30);
	         add(e2);
	         
	         
	         
	         
	            setName("Form no:");
				JLabel l12=new JLabel(getName());
				l12.setFont(new Font("", Font.BOLD,18));
				l12.setBounds(650,10,100,30);
				add(l12);
				
				
				
				JLabel l13=new JLabel(formno);
				l13.setFont(new Font("", Font.BOLD,18));
				l13.setBounds(730,10,60,30);
				add(l13);
	         
				
				setName("Next");
				next=new JButton(getName());
				next.setFont(new Font("", Font.BOLD, 14));
				next.setBackground(Color.BLACK);
				next.setForeground(Color.WHITE);
				next.setBounds(580,640,100, 30);
				next.addActionListener(this);
				add(next);
	         
	         
		
	         setLayout(null);
	         setSize(850,750);
	         setLocation(450, 80);
	         setForeground(new Color(250,208 ,76));
	         getContentPane().setBackground(new Color(250,208 ,76));
	         setVisible(true);
		
		
	
	}
		@Override
		public void actionPerformed(ActionEvent e) {
			
			String rel=(String)comboBox.getSelectedItem();
			String cate=(String)comboBox2.getSelectedItem();
			String inc=(String)comboBox3.getSelectedItem();
			String edu=(String)comboBox4.getSelectedItem();
			String occ=(String)comboBox5.getSelectedItem();
				
			
			String pan= jpan.getText();
			String addhar= aad.getText();
			
			String scitizen=" ";
			
			if (r1.isSelected()){
				scitizen="Yes";
			}else if(r2.isSelected()) {
				scitizen="No";
			}
			
			String eAccount=" ";
			
			if (e1.isSelected()){
				eAccount="Yes";
			}else if(e2.isSelected()) {
				eAccount="No";
			}
			
			
			
			
			
			try {
				if (jpan.getText().equals("")|| aad.getText().equals("")){
					JOptionPane.showMessageDialog(null, "Fill the Fields");
					
					
				}else {
					Conn c1=new Conn();
					String q="insert into banksystem.signuptwo values('" + formno + "','" + rel + "','" + cate + "','" + inc + "','" + edu + "','" + occ + "','" + pan + "','" + addhar + "','" + scitizen + "','" + eAccount + "')";
					c1.st.executeUpdate(q);
					new Signup3(formno);
					setVisible(false);
				}
				
				
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			
			
		}
	
	
			public static void main(String[] args) {
				new Signup2(" ");
			}
}
