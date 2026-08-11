// Accept period program

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.sql.*;

public class Accept_Retailer extends JFrame implements ActionListener,ItemListener  
{
    JLabel lbtitle1, lbtitle2, lbretaileridno, lbfirmname, lbcity, lbstartdate, lbenddate;
    JTextField tfretaileridno, tffirmname, tfcity, tfstartdate, tfenddate;
    JButton butreport, butcancel, butvalidate;
    JComboBox jcbretailer;
    Connection con=null;
    Statement st2=null;
    ResultSet rs2=null;


    int report_type=0; 

    Accept_Retailer(int rt) 
 {
  

        report_type=rt;
        
        setSize(1100,660);
        setLayout(null);
        setTitle("Accepting the company outlet for producing a report");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.PINK);
        Font f1 = new Font("Arial Black", Font.PLAIN, 30);
        Font f2 = new Font("Arial", Font.BOLD, 22);
        Font f3 = new Font("Times new Roman", Font.BOLD, 18);

        // Label

        lbtitle1 = new JLabel("Enter Retailer & the period to produce:");

      
       if(report_type==1)
          lbtitle2 = new JLabel("Retailer wise products credit sales summary report");
        else if(report_type==2)
          lbtitle2 = new JLabel("Retailer wise received payments summary report");
       


        lbretaileridno = new JLabel("Retailer ID no.");
        lbfirmname = new JLabel("Retailer firm name");
        lbcity = new JLabel("Retailer city");
        lbstartdate = new JLabel("Starting date");
        lbenddate = new JLabel("Ending date");
        

        // textfield
        tfretaileridno = new JTextField("1");
        tffirmname = new JTextField();
        tfcity = new JTextField();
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
        lbretaileridno.setFont(f2);
        lbfirmname.setFont(f2);
        lbcity.setFont(f2);
        lbstartdate.setFont(f2);
        lbenddate.setFont(f2);

        tfretaileridno.setFont(f3);
        tffirmname.setFont(f3);
        tfcity.setFont(f3);
        tfstartdate.setFont(f3);
        tfenddate.setFont(f3);

        butreport.setFont(f2);
        butcancel.setFont(f2);
        butvalidate.setFont(f2);
        

        add(lbtitle1);
        add(lbtitle2);
        add(lbretaileridno);
        add(tfretaileridno);
        add(butvalidate);
        add(lbfirmname);
        add(tffirmname);
        add(lbcity);
        add(tfcity);
        add(lbstartdate);
        add(lbenddate);
        add(tfstartdate);
        add(tfenddate);
        add(butreport);
        add(butcancel);
        
        lbtitle1.setBounds(200, 50, 700, 35);


        if(report_type==1)
          lbtitle2.setBounds(100, 100, 900, 35);

        else if(report_type==2)
           lbtitle2.setBounds(130, 100,840, 35);

       
        lbretaileridno.setBounds(200, 250, 200, 25);
        tfretaileridno.setBounds(550, 250,100, 25);
        
        butvalidate.setBounds(670,250,120,25);
        

        lbfirmname.setBounds(200, 285,200, 25);
        tffirmname.setBounds(550, 285, 500, 25);

        lbcity.setBounds(200, 320, 200, 25);
        tfcity.setBounds(550, 320, 250, 25);


        lbstartdate.setBounds(200,375 , 200, 25);
        tfstartdate.setBounds(550, 375, 200, 25);

        lbenddate.setBounds(200, 415, 200, 25);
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
            ResultSet rs1 = st1.executeQuery("select count(*) from credit_holder_retailers_master");
            rs1.next();
            int count1 = rs1.getInt(1);
            rs1.close();
            rs1 = null;
            st1.close();
            st1 = null;
            if(count1 > 0)
         {
                        
            st2 = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs2 = st2.executeQuery("select retailer_idno, retailer_firmname, city from credit_holder_retailers_master order by retailer_idno");
            int retid;
            String retname,retcity;
            String retitem;
            String retailerdata[]=new String[count1];
            int i=0;
            while(rs2.next())
            { 
              retid=rs2.getInt(1);
              retname=rs2.getString(2);
              retcity=rs2.getString(3);
              retitem=String.valueOf(retid)+"$"+retname+"$"+retcity;
              retailerdata[i]=retitem;
              i++;

            }
             
             jcbretailer=new JComboBox<String>(retailerdata);
             jcbretailer.addItemListener(this);
           }
           else
          {
            String retailerdata[]={""};
            jcbretailer=new JComboBox<String>(retailerdata);  
            jcbretailer.addItemListener(this);
         
          }

          jcbretailer.setFont(f3);
          add(jcbretailer);
          jcbretailer.setBounds(810,250,250,25);
            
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
        

         if(tfretaileridno.getText().length()==0)
          {
           tfretaileridno.requestFocus();
           JOptionPane.showMessageDialog(this,"Retailer's ID number is empty, please enter Retailer ID number ");
          }
          else if(tffirmname.getText().length()==0 || tfcity.getText().length()==0)
          {
           tfretaileridno.requestFocus();
           JOptionPane.showMessageDialog(this,"Retailer ID number is not validate, please validate the Retailer ID number");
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
          int idno=Integer.parseInt(tfretaileridno.getText());

          String sd=tfstartdate.getText();
          String ed=tfenddate.getText();
          dispose();

            if(report_type==1)
               new Retailerwise_CreditSales_Report(idno,sd,ed);
            else if(report_type==2)
               new Retailerwise_Payments_Report(idno,sd,ed);

         }

        } else if (ae.getSource() == butvalidate)
        {
            if(tfretaileridno.getText().length()==0)
         {
            tfretaileridno.requestFocus();
            JOptionPane.showMessageDialog(this, "Retailer idno is blank so cannot validate it");

         }
         else
         {
          
           try {
             int chk=0;
             int retid=0;
             String retname="",retcity="";
             
             rs2.beforeFirst();
             while(rs2.next())
             {
              retid=rs2.getInt(1);
              retname=rs2.getString(2);
              retcity=rs2.getString(3);
             
              if(Integer.parseInt(tfretaileridno.getText())==retid)
              {
                
               chk=1;
               break;

              }

              }
           if(chk==1)
           {
              tffirmname.setText(retname);
              tfcity.setText(retcity);
            
             
            }
          else
          {
          tfretaileridno.requestFocus();
          JOptionPane.showMessageDialog(this, "Entered retailer ID no is invalid, please enter correct ID number of the retailer");

          }
          

            } catch (SQLException e4) {
                JOptionPane.showMessageDialog(this, "Problems occured while validating the retailer");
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
        if(ie.getSource()==jcbretailer)
        {
            String retaileritem = (String)jcbretailer.getSelectedItem();
            String ritem[] = retaileritem.split("\\$");
            tfretaileridno.setText(ritem[0]);
            tffirmname.setText(ritem[1]);
            tfcity.setText(ritem[2]);
            tfstartdate.requestFocus();

        }
             
    }

    public static void main(String[] args) 
    {
        new Accept_Retailer(1);
    }
}