// Accept period program

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.sql.*;

public class Accept_Product extends JFrame implements ActionListener,ItemListener  
{
    JLabel lbtitle1, lbtitle2, lbproductidno, lbproductname, lbbrandname, lbstartdate, lbenddate;
    JTextField tfproductidno, tfproductname, tfbrandname, tfstartdate, tfenddate;
    JButton butreport, butcancel, butvalidate;
    JComboBox jcbproduct;
    Connection con=null;
    Statement st2=null;
    ResultSet rs2=null;


    int report_type=3; 

    Accept_Product(int rt)
 {
  

        report_type=rt;
        
        setSize(1100,660);
        setLayout(null);
        setTitle("Accepting the digital product for producing a report");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.PINK);
        Font f1 = new Font("Arial Black", Font.PLAIN, 30);
        Font f2 = new Font("Arial", Font.BOLD, 22);
        Font f3 = new Font("Times new Roman", Font.BOLD, 18);

        // Label

        lbtitle1 = new JLabel("Enter Digital Product & the period to produce:");

      
       if(report_type==1)
          lbtitle2 = new JLabel("Digital Product wise inward report");
        else if(report_type==2)
          lbtitle2 = new JLabel("Digital Product wise credit sales report");
        else if(report_type==3)
          lbtitle2 = new JLabel("Digital Product wise cash sales report");
       


        lbproductidno = new JLabel("Digital Product ID no.");
        lbproductname = new JLabel("Digital Product name");
        lbbrandname = new JLabel("Brand name");
        lbstartdate = new JLabel("Starting date");
        lbenddate = new JLabel("Ending date");
        

        // textfield
        tfproductidno = new JTextField("1");
        tfproductname = new JTextField();
        tfbrandname = new JTextField();
        tfstartdate = new JTextField("01/04/2026");
        tfenddate = new JTextField("15/04/2026");
       
        // button
        butreport = new JButton("Produce the Report");
        butcancel = new JButton("Cancel the Form");
        butvalidate = new JButton("Validate");
        butreport.addActionListener(this);
        butcancel.addActionListener(this);
        butvalidate.addActionListener(this);
        

        lbtitle1.setFont(f1);
        lbtitle2.setFont(f1);
        lbproductidno.setFont(f2);
        lbproductname.setFont(f2);
        lbbrandname.setFont(f2);
        lbstartdate.setFont(f2);
        lbenddate.setFont(f2);

        tfproductidno.setFont(f3);
        tfproductname.setFont(f3);
        tfbrandname.setFont(f3);
        tfstartdate.setFont(f3);
        tfenddate.setFont(f3);

        butreport.setFont(f2);
        butcancel.setFont(f2);
        butvalidate.setFont(f2);
        

        add(lbtitle1);
        add(lbtitle2);
        add(lbproductidno);
        add(tfproductidno);
        add(butvalidate);
        add(lbproductname);
        add(tfproductname);
        add(lbbrandname);
        add(tfbrandname);
        add(lbstartdate);
        add(lbenddate);
        add(tfstartdate);
        add(tfenddate);
        add(butreport);
        add(butcancel);
        
        lbtitle1.setBounds(150, 50, 800, 35);


        if(report_type==1)
          lbtitle2.setBounds(250, 100, 600, 35);

        else if(report_type==2)
           lbtitle2.setBounds(220, 100,660, 35);
    
        else if(report_type==3)
           lbtitle2.setBounds(220, 100,660, 35);


       
        lbproductidno.setBounds(150, 250, 250, 25);
        tfproductidno.setBounds(550, 250,100, 25);
        
        butvalidate.setBounds(670,250,120,25);
        //jcbproduct.setBounds(840,250,300,25);

        lbproductname.setBounds(150, 285,250, 25);
        tfproductname.setBounds(550, 285, 500, 25);

        lbbrandname.setBounds(150, 320, 250, 25);
        tfbrandname.setBounds(550, 320, 250, 25);


        lbstartdate.setBounds(150,375 , 250, 25);
        tfstartdate.setBounds(550, 375, 200, 25);

        lbenddate.setBounds(150, 415, 250, 25);
        tfenddate.setBounds(550, 415, 200, 25);

        butreport.setBounds(200, 545, 300, 30);
        butcancel.setBounds(570, 545, 300, 30);


                try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521/XE",
                    "system",
                    "siddharth31");
             //JOptionPane.showMessageDialog(this, "java oracle connection made sucessfully");

            Statement st1 = con.createStatement();
            ResultSet rs1 = st1.executeQuery("select count(*) from digital_products_master");
            rs1.next();
            int count1 = rs1.getInt(1);
            rs1.close();
            rs1 = null;
            st1.close();
            st1 = null;
            if(count1 > 0)
         {
                        
            st2 = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs2 = st2.executeQuery("select digital_product_idno, product_name, brand_name from digital_products_master order by digital_product_idno");
            int pid;
            String pname,bname;
            String pitem;
            String productdata[]=new String[count1];
            int i=0;
            while(rs2.next())
            { 
              pid=rs2.getInt(1);
              pname=rs2.getString(2);
              bname=rs2.getString(3);
              pitem=String.valueOf(pid)+"$"+pname+"$"+bname;
              productdata[i]=pitem;
              i++;

            }
             
             jcbproduct=new JComboBox<String>(productdata);
             jcbproduct.addItemListener(this);
           }
           else
          {
            String productdata[]={""};
            jcbproduct=new JComboBox<String>(productdata);  
            jcbproduct.addItemListener(this);
         
          }

          jcbproduct.setFont(f3);
          add(jcbproduct);
          jcbproduct.setBounds(810,250,250,25);
            
        } catch (SQLException e1) 
         {
            JOptionPane.showMessageDialog(this, "Problems occured while java oracle connection");
            
        } catch (ClassNotFoundException e2) {
            JOptionPane.showMessageDialog(this, "Problems occured while register the drivers");

        }

        

     setVisible(true);
        

    }

    public void actionPerformed(ActionEvent ae) 
    {


        if (ae.getSource() == butreport) 
        {
        

         if(tfproductidno.getText().length()==0)
          {
           tfproductidno.requestFocus();
           JOptionPane.showMessageDialog(this,"Digital prodcut ID number is empty, please enter product ID number ");
          }
          else if(tfproductname.getText().length()==0 || tfbrandname.getText().length()==0)
          {
           tfproductidno.requestFocus();
           JOptionPane.showMessageDialog(this,"Digital product ID number is not validate, please validate the product ID number");
          }
         else if(tfstartdate.getText().length()==0)
          {
           tfstartdate.requestFocus();
           JOptionPane.showMessageDialog(this,"Starting date is empty, please enter starting date");
          }
         else if(tfenddate.getText().length()==0)
          {
           tfenddate.requestFocus();
           JOptionPane.showMessageDialog(this,"Ending date is empty, please enter ending date");
          }
         else
         {
          int idno=Integer.parseInt(tfproductidno.getText());

          String sd=tfstartdate.getText();
          String ed=tfenddate.getText();
          dispose();

            if(report_type==1)
               new Productwise_Inward_Report(idno,sd,ed);
            else if(report_type==2)
               new Productwise_CreditSales_Report(idno,sd,ed);
            else if(report_type==3)
                 new Productwise_CashSales_Report(idno,sd,ed);
         }

        } else if (ae.getSource() == butvalidate)
        {
            if(tfproductidno.getText().length()==0)
         {
            tfproductidno.requestFocus();
            JOptionPane.showMessageDialog(this, "Digital product IDno is blank so cannot validate it");

         }
         else
         {
          
           try {
             int chk=0;
             int prid=0;
             String prname="",brname="";
             
             rs2.beforeFirst();
             while(rs2.next())
             {
              prid=rs2.getInt(1);
              prname=rs2.getString(2);
              brname=rs2.getString(3);
             
              if(Integer.parseInt(tfproductidno.getText())==prid)
              {
                
               chk=1;
               break;

              }

              }
           if(chk==1)
           {
              tfproductname.setText(prname);
              tfbrandname.setText(brname);
            
             
            }
          else
          {
          tfproductidno.requestFocus();
          JOptionPane.showMessageDialog(this, "Entered product's ID no is invalid, please enter correct ID number of the digital product");

          }
          

            } catch (SQLException e4) {
                JOptionPane.showMessageDialog(this, "Problems occured while validating the digital product");
            }


         }



        

        }
        else if (ae.getSource() == butcancel)
        {

        try {
                rs2.close();
                rs2 = null;
                st2.close();
                st2 = null;
                con.close();
                con = null;

            } catch (SQLException e5) {
                JOptionPane.showMessageDialog(this, "Problems occured while closing the form ");
            }
            dispose();




        }

        
    } 

    public void itemStateChanged(ItemEvent ie)
    {
        if(ie.getSource()==jcbproduct)
        {
           
            String productitem = (String)jcbproduct.getSelectedItem();
            String pitem[] = productitem.split("\\$");
            tfproductidno.setText(pitem[0]);
            tfproductname.setText(pitem[1]);
            tfbrandname.setText(pitem[2]);
            tfstartdate.requestFocus();

        }
             
    }

    public static void main(String[] args) 
    {
        new Accept_Product(3);
    }
}