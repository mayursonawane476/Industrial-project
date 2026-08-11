// Program for digital products master data manipulation form

import javax.swing.*;
import java.awt.event.*;

public class Project_Menu extends JFrame implements ActionListener 
{

JMenuBar jmb;
JMenu module1,module2,module3,module4;
JMenu submodule1,submodule2,submodule4,submodule5,submodule6;
JMenuItem jmi11,jmi12,jmi13,jmi14;
JMenuItem jmi21,jmi22,jmi23,jmi24,jmi25;
JMenuItem jmi33;
JMenuItem jmi311,jmi312,jmi313,jmi314;
JMenuItem jmi321,jmi322,jmi323;
JMenuItem jmi341,jmi342,jmi343;
JMenuItem jmi351,jmi352,jmi353,jmi354,jmi355;
JMenuItem jmi361,jmi362,jmi363;
JMenuItem jmi41;
    
    Project_Menu() 
{
        setSize(1365, 685);
        setLayout(null);
        setTitle("Main menu of the project");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel lbimage=new JLabel(new ImageIcon("jio1.png"));
        add(lbimage);
        lbimage.setBounds(0,0,1365,665);
        jmb=new JMenuBar();
        module1=new JMenu("    Primary Data Manipulation module    ");
        module2=new JMenu("    Transactional Data Entry module    ");
        module3=new JMenu("    Online Reports module    ");
        module4=new JMenu("    Close The Project    ");

        jmb.add(module1);
        jmb.add(module2);
        jmb.add(module3);
        jmb.add(module4);

        jmi11=new JMenuItem("Digital Products master data manipulation form");
        jmi12=new JMenuItem("Company Outlets master data manipulation form");
        jmi13=new JMenuItem("Credit holders Retailers master data manipulation form");
        jmi14=new JMenuItem("Ordinary Clients master data manipulation form");

        module1.add(jmi11);
        module1.add(jmi12);
        module1.add(jmi13);
        module1.add(jmi14);

       jmi21=new JMenuItem("Inwarded Digital products(from company outlets) data entry");
       jmi22=new JMenuItem("Paid Payments to company outlets(data entry)");
       jmi23=new JMenuItem("Digital products Credit sales(retailer) data entry");
       jmi24=new JMenuItem("Recieved Payments(from retailers) data entry");
       jmi25=new JMenuItem("Digital products cash sales(to clients) data entry ");

       module2.add(jmi21);
       module2.add(jmi22);
       module2.add(jmi23);
       module2.add(jmi24);
       module2.add(jmi25);
    
       submodule1=new JMenu("Primary information reports");
       submodule2=new JMenu("Inwarded Digital products reports");

       jmi33=new JMenuItem("Digital products current stock report");

       submodule4=new JMenu("Paid payment Summary reports ");
       submodule5=new JMenu("Sold Digital products reports");
       submodule6=new JMenu("Recieved payment Summary reports");
       
       module3.add(submodule1);
       module3.add(submodule2);
       module3.add(jmi33);
       module3.add(submodule4);
       module3.add(submodule5);
       module3.add(submodule6);

       jmi311=new JMenuItem("Digital Products primary information report");
        jmi312=new JMenuItem("Company Outlets primary information report");
        jmi313=new JMenuItem("Credit holder Retailers primary information report");
        jmi314=new JMenuItem("Ordinary Clients primary informartion report");

       submodule1.add(jmi311);
       submodule1.add(jmi312);
       submodule1.add(jmi313);
       submodule1.add(jmi314);

     jmi321=new JMenuItem("Inwarded digital products periodical report");
     jmi322=new JMenuItem("Company Outletwise products inward report");
     jmi323=new JMenuItem("Digital productwise inward report");

    submodule2.add(jmi321);
    submodule2.add(jmi322);
    submodule2.add(jmi323);


     jmi341=new JMenuItem("Paid Payments(to company outlets) periodical report");
     jmi342=new JMenuItem("Company Outletwise paid payment summary report");
     jmi343=new JMenuItem(" Company Outlets outstanding payment(yet to pay) report");
    
    submodule4.add(jmi341);
    submodule4.add(jmi342);
    submodule4.add(jmi343);


     jmi351=new JMenuItem("Credit sales(to retailers) periodical report");
     jmi352=new JMenuItem("Cash sales(to clients) periodical report");
     jmi353=new JMenuItem("Retailerswise credit sales summary report");
     jmi354=new JMenuItem("Digital productwise credit sales summary report");
     jmi355=new JMenuItem("Digital productwise cash sales summary report");
     
    submodule5.add(jmi351);
    submodule5.add(jmi352);
    submodule5.add(jmi353);
    submodule5.add(jmi354);
    submodule5.add(jmi355);


     jmi361=new JMenuItem("Recieved Payments(from retailers) periodical report");
     jmi362=new JMenuItem("Retailerswise Recived payment summary report");
     jmi363=new JMenuItem("Retailers Outstanding payment(yet to recieved) summary report");

    submodule6.add(jmi361);
    submodule6.add(jmi362);
    submodule6.add(jmi363);


   jmi41=new JMenuItem("Exit from the project");
   module4.add(jmi41);
   


   
    jmi11.addActionListener(this);
    jmi12.addActionListener(this);
    jmi13.addActionListener(this);
    jmi14.addActionListener(this);

    jmi21.addActionListener(this);
    jmi22.addActionListener(this);
    jmi23.addActionListener(this);
    jmi24 .addActionListener(this);
    jmi25.addActionListener(this);

    jmi33.addActionListener(this);

    jmi311.addActionListener(this);
    jmi312.addActionListener(this);
    jmi313.addActionListener(this);
    jmi314.addActionListener(this);

    jmi321.addActionListener(this);
    jmi322 .addActionListener(this);
    jmi323.addActionListener(this);

    jmi341.addActionListener(this);
    jmi342.addActionListener(this);
    jmi343.addActionListener(this);

    jmi351.addActionListener(this);
    jmi352.addActionListener(this);
    jmi353.addActionListener(this);
    jmi354.addActionListener(this);
    jmi355.addActionListener(this);

    jmi361.addActionListener(this);
    jmi362.addActionListener(this);
    jmi363.addActionListener(this);

    jmi41.addActionListener(this);


      

        setJMenuBar(jmb);
        
        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae) 
    {
     if(ae.getSource()==jmi11)
      new Digital_Products_MasterForm();

    else if(ae.getSource()==jmi12)
      new Company_Outlets_MasterForm();

    else if(ae.getSource()==jmi13)
      new Retailers_MasterForm();

    else if(ae.getSource()==jmi14)
      new Clients_MasterForm();

    else if(ae.getSource()==jmi21)
      new Inwarded_Products_DEF();

    else if(ae.getSource()==jmi22)
      new Paid_Payments_DEF();

    else if(ae.getSource()==jmi23);
      // new Credit_Sales_DEF();


    else if(ae.getSource()==jmi24)
      new Received_Payments_DEF();

    else if(ae.getSource()==jmi25);
      // new Cash_Sales_DEF();

    else if(ae.getSource()==jmi33)
      new Products_Stock_Report();

    else if(ae.getSource()==jmi311)
      new Digital_Products_InfoReport();

    else if(ae.getSource()==jmi312)
      new Company_Outlets_InfoReport();

    else if(ae.getSource()==jmi313)
      new Retailers_InfoReport();

    else if(ae.getSource()==jmi314)
      new Clients_InfoReport();

    else if(ae.getSource()==jmi321)
      new Accept_Period(1);

    else if(ae.getSource()==jmi322)
      new Accept_Outlet(1);

    else if(ae.getSource()==jmi323)
      new Accept_Product(1);

    else if(ae.getSource()==jmi341)
      new Accept_Period(4);

    else if(ae.getSource()==jmi342)
      new Accept_Outlet(2);

    else if(ae.getSource()==jmi343)
      new Outlets_Outstanding_Report();

    else if(ae.getSource()==jmi351)
      new Accept_Period(2);

    else if(ae.getSource()==jmi352)
      new Accept_Period(3);

    else if(ae.getSource()==jmi353)
      new Accept_Retailer(1);

    else if(ae.getSource()==jmi354)
      new Accept_Product(2);

    else if(ae.getSource()==jmi355)
      new Accept_Product(3);

    else if(ae.getSource()==jmi361)
      new Accept_Period(5);

    else if(ae.getSource()==jmi362)
      new Accept_Retailer(2);

    else if(ae.getSource()==jmi363)
      new Retailers_Outstanding_Report();

    else if(ae.getSource()==jmi41)
      dispose();

 
     } 
     public static void main(String[] args) 
    {
        Project_Menu obj = new Project_Menu();
      }
}