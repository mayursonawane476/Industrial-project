// Program for Inwarded digital products data entry form

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;


public class Paid_Payments_DEF extends JFrame implements ActionListener, ItemListener {
    JLabel lbtitle1, lbtitle2, lbpaymentvoucherno, lbpaymentdate, lboutletidno, lbfirmname, lbcity,lbpaymentamount, lbpaymentmode, lbreference; 
    JTextField tfpaymentvoucherno, tfpaymentdate, tfoutletidno, tffirmname, tfcity,tfpaymentamount, tfpaymentmode, tfreference;

    JButton butadd,butsave, butsearch, butclose,butvalidate_outlet;
    JComboBox jcboutlet;
  
    

    Connection con = null;
    Statement st = null, st4=null;
    ResultSet rs = null, rs4=null;
    int autoid = 0;
    int count = 0;
    


    Paid_Payments_DEF ()
{

        setSize(1300, 685);
        setLayout(null);
        setTitle("Paid payments data entry ");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.PINK);
        Font f1 = new Font("Arial Black", Font.PLAIN, 30);
        Font f2 = new Font("Arial", Font.BOLD, 26); 
        Font f3 = new Font("Arial", Font.BOLD, 18);
        Font f4 = new Font("Times new Roman", Font.BOLD, 14);

        
        lbtitle1 = new JLabel("PAID PAYMENTS data entry form");
        lbtitle2 = new JLabel("(Entry of paid payment to particular Company Outlet)");
        lbpaymentvoucherno = new JLabel("Paid payment voucher no.");
        lbpaymentdate = new JLabel("Paid payment date ");
        lboutletidno = new JLabel("Paid to: Outlet ID no.");
        lbfirmname = new JLabel("Company Outlet firm name");
        lbcity = new JLabel("Outlet city");
        lbpaymentamount = new JLabel("Paid payment amount");
        lbpaymentmode = new JLabel("Paid payment mode");
        lbreference = new JLabel("Reference of paid payment");

        tfpaymentvoucherno = new JTextField();
        tfpaymentdate = new JTextField();
        tfoutletidno = new JTextField();
        tffirmname= new JTextField();
        tfcity= new JTextField();
        tfpaymentamount = new JTextField();
        tfpaymentmode = new JTextField();
        tfreference = new JTextField();


        butadd = new JButton("Add new Payment");
        butsave = new JButton("Save Payment data");
        butsearch = new JButton("Search Payment Record");
        butclose = new JButton("Close the Form");
        butvalidate_outlet = new JButton("Validate");
    
        butadd.addActionListener(this);
        butsave.addActionListener(this);
        butsearch.addActionListener(this);
        butclose.addActionListener(this);
        butvalidate_outlet.addActionListener(this);
               


        lbtitle1.setFont(f1);
        lbtitle2.setFont(f2);
        lbpaymentvoucherno.setFont(f3);
        lbpaymentdate.setFont(f3);
        lboutletidno.setFont(f3);
        lbfirmname.setFont(f3);
        lbcity.setFont(f3);
        lbpaymentamount.setFont(f3);
        lbpaymentmode.setFont(f3);
        lbreference.setFont(f3);
       
        tfpaymentvoucherno.setFont(f4);
        tfpaymentdate.setFont(f4);
        tfoutletidno.setFont(f4);
        tffirmname.setFont(f4);
        tfcity.setFont(f4);
        tfpaymentamount.setFont(f4);
        tfpaymentmode.setFont(f4);
        tfreference.setFont(f4);


        
        butadd.setFont(f3);
        butsave.setFont(f3);
        butsearch.setFont(f3);
        butclose.setFont(f3);
        butvalidate_outlet.setFont(f3);
       

        add(lbtitle1);
        add(lbtitle2);
        add(lbpaymentvoucherno);
        add(tfpaymentvoucherno);
        add(lbpaymentdate);
        add(tfpaymentdate);
        add(lboutletidno);
        add(tfoutletidno);
        add(lbfirmname);
        add(tffirmname);
        add(lbcity);
        add(tfcity);
        add(lbpaymentamount);
        add(tfpaymentamount);
        add(lbpaymentmode);
        add(tfpaymentmode);
        add(lbreference);
        add(tfreference);
        
        add(butadd);
        add(butsave);
        add(butsearch);
        add(butclose);
        add(butvalidate_outlet);


        lbtitle1.setBounds(375,40,550,35);
        lbtitle2.setBounds(300,85,700,35);
       
        lbpaymentvoucherno.setBounds(200,200,300,25);
        tfpaymentvoucherno.setBounds(550,200,200,25);
        lbpaymentdate.setBounds(200,235,300,25);
        tfpaymentdate.setBounds(550,235,200,25);
        lboutletidno.setBounds(200,290,300,25);
        tfoutletidno.setBounds(550,290,200,25);
       butvalidate_outlet.setBounds(800,290,150,25);
       
        lbfirmname.setBounds(200,325,300,25);
        tffirmname.setBounds(550,325,600,25);
        lbcity.setBounds(200,360,300,25);
        tfcity.setBounds(550,360,350,25);

        lbpaymentamount.setBounds(200,415,300,25);
        tfpaymentamount.setBounds(550,415,200,25);
        lbpaymentmode.setBounds(200,450,300,25);
        tfpaymentmode.setBounds(550,450,600,25);
        lbreference.setBounds(200,485,300,25);
        tfreference.setBounds(550,485,600,25);



        butadd.setBounds(110,590,250,30);
        butsave.setBounds(390,590,250,30);
        butsearch.setBounds(670,590,250,30);
        butclose.setBounds(950,590,250,30);

        tfpaymentvoucherno.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfpaymentvoucherno.getText().length() >= 6)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });

               tfpaymentdate.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfpaymentdate.getText().length() >= 10)
                            ke.consume();
                    }
                });

        tfoutletidno.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfoutletidno.getText().length() >= 2)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });

        tfpaymentamount.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfpaymentamount.getText().length() >= 7)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });

               tfpaymentmode.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfpaymentmode.getText().length() >= 40)
                            ke.consume();
                    }
                });

                tfreference.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfreference.getText().length() >= 40)
                            ke.consume();
                    }
                });


       tfpaymentvoucherno.setEditable(false);
       tfpaymentdate.setEditable(false);
       tfoutletidno.setEditable(false);
       tffirmname.setEditable(false);
       tfcity.setEditable(false);
       tfpaymentamount.setEditable(false);
       tfpaymentmode.setEditable(false);
       tfreference.setEditable(false);




        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521/XE",
                    "system",
                    "siddharth31");
            // JOptionPane.showMessageDialog(this, "java oracle connection made sucessfully");

            Statement st2 = con.createStatement();

            ResultSet rs2 = st2.executeQuery("select count(*) from paid_payments");
            rs2.next();
            count = rs2.getInt(1);
            rs2.close();
            rs2 = null;
            st2.close();
            st2 = null;
            st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs = st.executeQuery("select * from paid_payments order by paid_payment_voucherno");

            Statement st3 = con.createStatement();
            ResultSet rs3 = st3.executeQuery("select count(*) from company_outlets_master");
            rs3.next();
            int count2 = rs3.getInt(1);
            rs3.close();
            rs3 = null;
            st3.close();
            st3 = null;

            if(count2 > 0)
           {
           
            st4 = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs4 = st4.executeQuery("select company_outlet_idno, company_outlet_firmname, city from company_outlets_master order by company_outlet_idno");
            int oid;
            String oname,ocity;
            String oitem;
            String outletdata[]=new String[count2];
            int i=0;
            while(rs4.next())
            { 
              oid=rs4.getInt(1);
              oname=rs4.getString(2);
              ocity=rs4.getString(3);
              oitem=String.valueOf(oid)+"$"+oname+"$"+ocity;
              outletdata[i]=oitem;
              i++;

            }
             
             jcboutlet=new JComboBox<String>(outletdata);
             jcboutlet.addItemListener(this);
           }
           else
          {
            String outletdata[]={"ram","sham"};
            jcboutlet=new JComboBox<String>(outletdata);  
            jcboutlet.addItemListener(this);
         
         }
          //jcboutlet=new JComboBox<String>(outletdata);
          jcboutlet.addItemListener(this);

          jcboutlet.setFont(f4);
          add(jcboutlet);
          jcboutlet.setBounds(975,290,300,25); 
 
          } catch (SQLException e1) {
            JOptionPane.showMessageDialog(this, "Problems occured while java oracle connection");
            
        } catch (ClassNotFoundException e2) {
            JOptionPane.showMessageDialog(this, "Problems occured while register the drivers");

        }


        butsave.setEnabled(false);
         butvalidate_outlet.setEnabled(false);
       
        jcboutlet.setEnabled(false);

//JTextField tfpaymentvoucherno, tfpaymentdate, tfoutletidno, tffirmname, tfcity,tfpaymentamount, tfpaymentmode, tfreference;

        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae) 
    {

        
        if(ae.getSource()==butadd)
        {
           


                 tfpaymentvoucherno.setEditable(true);
                 tfpaymentdate.setEditable(true);
                 tfoutletidno.setEditable(true);
                tffirmname.setEditable(true);
                tfcity.setEditable(true);
                tfpaymentamount.setEditable(true);
                tfpaymentmode.setEditable(true);
                tfreference.setEditable(true);


                tfpaymentvoucherno.setText("");
                tfpaymentdate.setText("");
                tfoutletidno.setText("");
                tffirmname.setText("");
                tfcity.setText("");
                tfpaymentamount.setText("");
                tfpaymentmode.setText("");
                tfreference.setText("");
                tffirmname.setEditable(false);
                tfcity.setEditable(false);
   
       

            try {
                if (count > 0) {
                    rs.last();
                    autoid = rs.getInt(1);
                }
            } catch (SQLException e3) {
                JOptionPane.showMessageDialog(this, "Problems occured while generarting auto code");
            }

            tfpaymentvoucherno.setText(String.valueOf(autoid + 1));
            tfpaymentvoucherno.setEditable(false);
            Date dt=new Date();
            SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
            String currentdate=sdf.format(dt);
            tfpaymentdate.setText(currentdate);

            tfpaymentdate.requestFocus();
            butsave.setEnabled(true);
            butvalidate_outlet.setEnabled(true);
            jcboutlet.setEnabled(true);



        }
        else if(ae.getSource()==butsave)
        {
         if (tfpaymentdate.getText().length() == 0) {
                    tfpaymentdate.requestFocus();
                    JOptionPane.showMessageDialog(this, "Paid payment date is empty, please enter payment date ");
                } else if (tfoutletidno.getText().length() == 0) {
                    tfoutletidno.requestFocus();
                    JOptionPane.showMessageDialog(this, " company Outletidno is empty, please enter the outletidno ");
                } else if (tffirmname.getText().length() == 0 || tfcity.getText().length() == 0 ) {
                     tfoutletidno.requestFocus();
                    JOptionPane.showMessageDialog(this,"comapny outlet's IDNo is not validate,please validate outlet IDNo");
                
                } else if (tfpaymentamount.getText().length() == 0) {
                    tfpaymentamount.requestFocus();
                    JOptionPane.showMessageDialog(this, " Paid payment amount is empty, please enter the paid payment amount ");
                }else if (tfpaymentmode.getText().length() == 0) {
                    tfpaymentmode.requestFocus();
                    JOptionPane.showMessageDialog(this, " information amount paid payment is empty, please enter payment mode information ");
                }else if (tfreference.getText().length() == 0) {
                    tfreference.requestFocus();
                    JOptionPane.showMessageDialog(this, " information about payment reference is empty, please enter payment reference information ");
                }

                else {
                   
                        try {

                            SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
                            Date myDate = sdf2.parse(tfpaymentdate.getText());
                            java.sql.Date paymentDate = new java.sql.Date(myDate.getTime());
                            PreparedStatement pst = con .prepareStatement("insert into paid_payments values(?,?,?,?,?,?)");
                           
                            pst.setInt(1, Integer.parseInt(tfpaymentvoucherno.getText()));
                          
                            pst.setDate(2, paymentDate);
                           
                            pst.setInt(3, Integer.parseInt(tfoutletidno.getText()));
                            
                            pst.setInt(4, Integer.parseInt(tfpaymentamount.getText()));
                            
                            pst.setString(5, tfpaymentmode.getText());
                            pst.setString(6, tfreference.getText());
                           
                            pst.executeUpdate();
                            
                            JOptionPane.showMessageDialog(this, "paid payment record is added,saved sucessfully");
                            pst.close();
                            pst = null;
                             PreparedStatement pst4 = con .prepareStatement("update outlets_ledger set outstanding_amount=outstanding_amount-? where company_outlet_idno=?");
                           
                            pst4.setInt(1,Integer.parseInt(tfpaymentamount.getText()));
                            pst4.setInt(2, Integer.parseInt(tfoutletidno.getText()));
                            pst4.executeUpdate();
                            pst4.close();
                            pst4=null;
                            count++;
                           
                            rs = st.executeQuery("Select * from paid_payments order by paid_payment_voucherno");
                         
                            butsave.setEnabled(false);
                            butvalidate_outlet.setEnabled(false);
                            jcboutlet.setEnabled(false);
                            tfpaymentvoucherno.setEditable(true);
                            tfpaymentdate.setEditable(false);
                             tfoutletidno.setEditable(false);
                
                            tfpaymentamount.setEditable(false);
                         tfpaymentmode.setEditable(false);
                          tfreference.setEditable(false);

                           
                            

                        } catch (SQLException e4) {
                            JOptionPane.showMessageDialog(this, "Problems occured while adding, saving paid payments record ");

                        }
                        catch (ParseException pe) {
                            JOptionPane.showMessageDialog(this, "Problems occured while date format conversion ");

                        }
                    }

        }
        else if(ae.getSource()==butsearch)
        {
            if(count==0)
            {
             JOptionPane.showMessageDialog(this, "No paid payments record found,so can not search");
            }
            else
            {

            
            String vno = JOptionPane.showInputDialog(this,"Enter paid payment voucher no , whose record you want to search ");
            int chk = 0;
           
            try {
                rs.beforeFirst();
                while (rs.next()) {
                    if (rs.getInt(1) == Integer.parseInt(vno)) {
                        chk = 1;
                        break;
                    }
                }
                if (chk == 1) {
                    tfpaymentvoucherno.setText(vno);
                    SimpleDateFormat sdf3 = new SimpleDateFormat("dd/MM/yyyy");
                    String paymentdate2 = sdf3.format(rs.getDate(2));
                    tfpaymentdate.setText(paymentdate2);
                    tfoutletidno.setText(String.valueOf(rs.getInt(3)));
                    int outid=0;
                    String outname="",outcity="";
             
                    rs4.beforeFirst();
                    while(rs4.next())
             {
              outid=rs4.getInt(1);
              outname=rs4.getString(2);
              outcity=rs4.getString(3);
             
              if(Integer.parseInt(tfoutletidno.getText())==outid)
              {
                
               
               break;

              }

              }
          
           
              tffirmname.setText(outname);
              tfcity.setText(outcity);
              tfpaymentamount.setText(String.valueOf(rs.getInt(4)));
              tfpaymentmode.setText(rs.getString(5));
              tfreference.setText(rs.getString(6));
              
              JOptionPane.showMessageDialog(this, "Entered paid payments record is found and shown on screen");

                } else {
                    tfpaymentvoucherno.setText("");
                    
                    tfpaymentdate.setText("");
                    tfoutletidno.setText("");
                    tffirmname.setText("");
                    tfcity.setText("");
                    tfpaymentamount.setText("");
                    tfpaymentmode.setText("");
                    tfreference.setText("");
                    
                     JOptionPane.showMessageDialog(this, "Invalid paid payment voucherno, such record not found");

                }

            } catch (SQLException e13) {
                JOptionPane.showMessageDialog(this, "Problems occured while Searching the record");
            }
          


        }


        }
        else if(ae.getSource()==butclose)
        {

          try {
                rs.close();
                rs = null;
                st.close();
                st = null;
                rs4.close();
                rs4 = null;
                st4.close();
                st4= null;

                con.close();
                con = null;

            } catch (SQLException e11) {
                JOptionPane.showMessageDialog(this, "Problems occured while closing the form ");
            }
            dispose();


        }
       else if(ae.getSource()==butvalidate_outlet)
        {
         if(tfoutletidno.getText().length()==0)
         {
            tfoutletidno.requestFocus();
            JOptionPane.showMessageDialog(this, "Company outlet's idno is blank so cannot validate it");

         }
         else
         {
          
           try {
             int chk=0;
             int outid=0;
             String outname="",outcity="";
             
             rs4.beforeFirst();
             while(rs4.next())
             {
              outid=rs4.getInt(1);
              outname=rs4.getString(2);
              outcity=rs4.getString(3);
             
              if(Integer.parseInt(tfoutletidno.getText())==outid)
              {
                
               chk=1;
               break;

              }

              }
           if(chk==1)
           {
              tffirmname.setText(outname);
              tfcity.setText(outcity);
              tfpaymentamount.requestFocus();
             
            }
          else
          {
          tfoutletidno.requestFocus();
          JOptionPane.showMessageDialog(this, "Entered Outlet's ID no is invalid, please enter correct ID number of the company oulet");

          }
          

            } catch (SQLException e12) {
                JOptionPane.showMessageDialog(this, "Problems occured while validating the company outlet");
            }


         }

        }

    }
    public void itemStateChanged(ItemEvent ie)
    {
        if(ie.getSource()==jcboutlet)
        {
            String outletitem = (String)jcboutlet.getSelectedItem();
            String oitem[] = outletitem.split("\\$");
            tfoutletidno.setText(oitem[0]);
            tffirmname.setText(oitem[1]);
            tfcity.setText(oitem[2]);
            tfpaymentamount.requestFocus();


        }
    }
    public static void main(String[] args) 
    {
        Paid_Payments_DEF obj = new Paid_Payments_DEF();
    }
}