// Accept period program

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;

public class Accept_Period extends JFrame implements ActionListener 
{
    JLabel lbtitle1, lbtitle2=null, lbstartdate, lbenddate;
    JTextField tfstartdate, tfenddate;
    JButton butreport, butcancel;

    int report_type=0; 

    Accept_Period(int rt) 
 {
  

        report_type=rt;
        
        setSize(1100,550);
        setLayout(null);
        setTitle("Accepting the period for producing a report");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.PINK);
        Font f1 = new Font("Arial Black", Font.PLAIN, 30);
        Font f2 = new Font("Arial", Font.BOLD, 22);
        Font f3 = new Font("Times new Roman", Font.BOLD, 18);

        // Label
        lbtitle1 = new JLabel("Enter the period (Strating date & Ending date) to produce:");
        if(report_type==1)
          lbtitle2 = new JLabel("Inwarded digital products periodical information report");
        else if(report_type==2)
          lbtitle2 = new JLabel("Digital products CREDIT SALES periodical information report");
        else if(report_type==3)
          lbtitle2 = new JLabel("Digital products CASH SALES periodical information report");
        else if(report_type==4) 
          lbtitle2 = new JLabel("Company outlets PAID PAYMENTS periodical information report");
        else if(report_type==5)
           lbtitle2 = new JLabel("Retailers RECEIVED PAYMENTS periodical information report");
       
        lbstartdate = new JLabel("Starting date");
        lbenddate = new JLabel("Ending date");
        

        // textfield
        tfstartdate = new JTextField("01/04/2026");
        tfenddate = new JTextField("15/04/2026");
       
        // button
        butreport = new JButton("Produce the Report");
        butcancel = new JButton("Cancel the Form");
        butreport.addActionListener(this);
        butcancel.addActionListener(this);
        

        lbtitle1.setFont(f1);
        lbtitle2.setFont(f1);

        lbstartdate.setFont(f2);
        lbenddate.setFont(f2);

        tfstartdate.setFont(f3);
        tfenddate.setFont(f3);

        butreport.setFont(f2);
        butcancel.setFont(f2);
        

        add(lbtitle1);
        add(lbtitle2);
        add(lbstartdate);
        add(lbenddate);
        add(tfstartdate);
        add(tfenddate);
        add(butreport);
        add(butcancel);
        
        lbtitle1.setBounds(70, 50, 960, 35);

        if(report_type==1)
          lbtitle2.setBounds(100, 100, 900, 35);

        else if(report_type==2)
           lbtitle2.setBounds(50, 100,1000, 35);

        else if(report_type==3)
           lbtitle2.setBounds(60, 100, 980, 35);

        else if(report_type==4)
           lbtitle2.setBounds(25, 100, 1050, 35);

        else if(report_type==5)
           lbtitle2.setBounds(35, 100, 1030, 35);


        lbstartdate.setBounds(300, 250, 200, 25);
        tfstartdate.setBounds(550, 250, 200, 25);

        lbenddate.setBounds(300, 300, 200, 25);
        tfenddate.setBounds(550, 300, 200, 25);

        butreport.setBounds(175, 450, 300, 30);
        butcancel.setBounds(525, 450, 300, 30);
        

     setVisible(true);
        

    }

    public void actionPerformed(ActionEvent ae) 
    {


        if (ae.getSource() == butreport) 
        {
         if(tfstartdate.getText().length()==0)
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
          String sd=tfstartdate.getText();
          String ed=tfenddate.getText();
          dispose();

            if(report_type==1)
               new Inwarded_Products_Periodical_Report(sd,ed);
            else if(report_type==2)
               new Credit_Sales_Periodical_Report(sd,ed);
            else if(report_type==3)
                 new Cash_Sales_Periodical_Report(sd,ed);
            else if(report_type==4)          
                 new Paid_Payments_Periodical_Report(sd,ed);
            else if(report_type==5)
                  new Received_Payments_Periodical_Report(sd,ed);
         }

        } else if (ae.getSource() == butcancel)
        {

        dispose();

        }

        
    } 
    

    public static void main(String[] args) 
    {
        Accept_Period obj = new Accept_Period(1);
    }
}