// program for constructing the login form using swing
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class LoginForm3 extends JFrame implements ActionListener
{
JLabel lb1,lb2,lb3,lb5,lb6,lb7,lb8,lb4,lbimage;
JTextField tfusername;
JPasswordField tfpassword;
JButton butlogin,butcancel;
LoginForm3()
{
setSize(1365,725);
setLayout(null);
setTitle("Simple login form");
getContentPane().setBackground(Color.pink);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

Font f1=new Font("arial black",Font.PLAIN,32);
Font f2=new Font("arial",Font.BOLD,24);
Font f3=new Font("arial",Font.BOLD,18);



lb1=new JLabel("A Industrial Project");
lb2=new JLabel("Digital Products Invoicing And Outsourcing");
lb3=new JLabel("Developed For The Company");
lb4=new JLabel("Reliance Digital Services (Mall), Suvidha Complex, Nashik-Road, Nashik, 422101");
lb5=new JLabel("Login Form");
lb6=new JLabel("Enter your user-id/name and password");
lb7=new JLabel("User-name");
lb8=new JLabel("Password");

tfusername=new JTextField();
tfpassword=new JPasswordField();

butlogin=new JButton("LOGIN");
butcancel=new JButton("CANCEL");
butlogin.addActionListener(this);
butcancel.addActionListener(this);


lb1.setFont(f2);
lb2.setFont(f1);
lb3.setFont(f2);
lb4.setFont(f3);
lb5.setFont(f1);
lb6.setFont(f2);
lb7.setFont(f3);
lb8.setFont(f3);
tfusername.setFont(f3);
tfpassword.setFont(f3);
butlogin.setFont(f3);
butcancel.setFont(f3);

add(lb1);
add(lb2);
add(lb3);
add(lb4);
add(lb5);
add(lb6);
add(lb7);
add(tfusername);
add(lb8);
add(tfpassword);
add(butlogin);
add(butcancel);

lb1.setBounds(550,70,265,30);
lb2.setBounds(265,90,865,50); 
lb3.setBounds(500,130,365,40);
lb4.setBounds(375,170,765,30);
lb5.setBounds(550,250,300,40);
// lb1.setHorizontalAlignment(SwingConstants.CENTER);
// lb2.setHorizontalAlignment(SwingConstants.CENTER);
// lb3.setHorizontalAlignment(SwingConstants.CENTER);
// lb4.setHorizontalAlignment(SwingConstants.CENTER);
// lb5.setHorizontalAlignment(SwingConstants.CENTER);

lb6.setBounds(800,340,700,30);
lb7.setBounds(810,410,150,25);
tfusername.setBounds(1000,410,250,30);
lb8.setBounds(810,450,150,25);
tfpassword.setBounds(1000,450,250,30);
butlogin.setBounds(300,600,200,30);
butcancel.setBounds(550,600,200,30);

lbimage=new JLabel(new ImageIcon("indus_login.jpeg"));
add(lbimage);
lbimage.setBounds(250,180,600,500);




setVisible(true);

}
public void actionPerformed(ActionEvent ae)
{
if(ae.getSource()==butlogin)
{
    
if(tfusername.getText().length()==0)
{
tfusername.requestFocus();
JOptionPane.showMessageDialog(this,"User-name is empty ...! ,Please enter it..");
}

else if(tfpassword.getText().length()==0)
{
tfpassword.requestFocus();
JOptionPane.showMessageDialog(this,"Password is empty ...! ,Please enter it..");
}
else
{
    
int c=0;
    try
{
    Class.forName("oracle.jdbc.OracleDriver");
    Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","siddharth31");
   // JOptionPane.showMessageDialog(this,"Java oracle connection eshtablished successfully");
   Statement st=con.createStatement();
   ResultSet rs=st.executeQuery("select count(*) from authorized_users where user_name="+"'"+tfusername.getText()+"'"+" and password="+"'"+tfpassword.getText()+"'");
   rs.next();
   c=rs.getInt(1);
}
catch(ClassNotFoundException e1)
{
    
JOptionPane.showMessageDialog(this,"problem occured while register the driver");

}
catch(SQLException e2)
{
e2.printStackTrace(); // This prints the SPECIFIC error code to your console
    JOptionPane.showMessageDialog(this, "SQL Error: " + e2.getMessage());
    //JOptionPane.showMessageDialog(this,"problem while java-oracle connection");

}

if(c>0) 
    {
    dispose();
    new Project_Menu();
    }
else

JOptionPane.showMessageDialog(this,"You are NOT authorized user");
}
}
else if(ae.getSource()==butcancel)
{

dispose();

}


}
public static void main(String args[])
{
LoginForm3 obj=new LoginForm3();

}
}