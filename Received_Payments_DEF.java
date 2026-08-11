// Program for Inwarded digital products data entry form

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;


public class Received_Payments_DEF extends JFrame implements ActionListener, ItemListener {
    JLabel lbtitle1, lbtitle2, lbpaymentvoucherno, lbpaymentdate, lbretaileridno, lbfirmname, lbcity,lbpaymentamount, lbpaymentmode, lbreference; 
    JTextField tfpaymentvoucherno, tfpaymentdate, tfretaileridno, tffirmname, tfcity,tfpaymentamount, tfpaymentmode, tfreference;

    JButton butadd,butsave, butsearch, butclose,butvalidate_retailer;
    JComboBox jcbretailer;
  
    

    Connection con = null;
    Statement st = null, st4=null;
    ResultSet rs = null, rs4=null;
    int autoid = 0;
    int count = 0;
    


    Received_Payments_DEF ()
{

        setSize(1300, 685);
        setLayout(null);
        setTitle("Received payments data entry ");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.PINK);
        Font f1 = new Font("Arial Black", Font.PLAIN, 30);
        Font f2 = new Font("Arial", Font.BOLD, 26); 
        Font f3 = new Font("Arial", Font.BOLD, 18);
        Font f4 = new Font("Times new Roman", Font.BOLD, 14);

        
        lbtitle1 = new JLabel("RECEIVED PAYMENTS data entry form");
        lbtitle2 = new JLabel("(Entry of received payment from particular credit holder Retailer)");
        lbpaymentvoucherno = new JLabel("Received payment voucher no.");
        lbpaymentdate = new JLabel("Received payment date ");
        lbretaileridno = new JLabel("Received from: Retailer's ID no.");
        lbfirmname = new JLabel("Retailer's  firm name");
        lbcity = new JLabel("Retailer's city");
        lbpaymentamount = new JLabel("Received payment amount");
        lbpaymentmode = new JLabel("Received payment mode");
        lbreference = new JLabel("Reference of Received payment");

        tfpaymentvoucherno = new JTextField();
        tfpaymentdate = new JTextField();
        tfretaileridno = new JTextField();
        tffirmname= new JTextField();
        tfcity= new JTextField();
        tfpaymentamount = new JTextField();
        tfpaymentmode = new JTextField();
        tfreference = new JTextField();


        butadd = new JButton("Add new Payment");
        butsave = new JButton("Save Payment data");
        butsearch = new JButton("Search Payment Record");
        butclose = new JButton("Close the Form");
        butvalidate_retailer = new JButton("Validate");
    
        butadd.addActionListener(this);
        butsave.addActionListener(this);
        butsearch.addActionListener(this);
        butclose.addActionListener(this);
        butvalidate_retailer.addActionListener(this);
               


        lbtitle1.setFont(f1);
        lbtitle2.setFont(f2);
        lbpaymentvoucherno.setFont(f3);
        lbpaymentdate.setFont(f3);
        lbretaileridno.setFont(f3);
        lbfirmname.setFont(f3);
        lbcity.setFont(f3);
        lbpaymentamount.setFont(f3);
        lbpaymentmode.setFont(f3);
        lbreference.setFont(f3);
       
        tfpaymentvoucherno.setFont(f4);
        tfpaymentdate.setFont(f4);
        tfretaileridno.setFont(f4);
        tffirmname.setFont(f4);
        tfcity.setFont(f4);
        tfpaymentamount.setFont(f4);
        tfpaymentmode.setFont(f4);
        tfreference.setFont(f4);


        
        butadd.setFont(f3);
        butsave.setFont(f3);
        butsearch.setFont(f3);
        butclose.setFont(f3);
        butvalidate_retailer.setFont(f3);
       

        add(lbtitle1);
        add(lbtitle2);
        add(lbpaymentvoucherno);
        add(tfpaymentvoucherno);
        add(lbpaymentdate);
        add(tfpaymentdate);
        add(lbretaileridno);
        add(tfretaileridno);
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
        add(butvalidate_retailer);


        lbtitle1.setBounds(325,40,650,35);
        lbtitle2.setBounds(235,85,830,35);
       
        lbpaymentvoucherno.setBounds(200,200,300,25);
        tfpaymentvoucherno.setBounds(550,200,200,25);
        lbpaymentdate.setBounds(200,235,300,25);
        tfpaymentdate.setBounds(550,235,200,25);
        lbretaileridno.setBounds(200,290,300,25);
        tfretaileridno.setBounds(550,290,200,25);
       butvalidate_retailer.setBounds(800,290,150,25);
       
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

        tfretaileridno.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfretaileridno.getText().length() >= 2)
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
       tfretaileridno.setEditable(false);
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

            ResultSet rs2 = st2.executeQuery("select count(*) from received_payments");
            rs2.next();
            count = rs2.getInt(1);
            rs2.close();
            rs2 = null;
            st2.close();
            st2 = null;
            st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);

            rs = st.executeQuery("select * from received_payments order by received_payment_voucherno");

            Statement st3 = con.createStatement();
            ResultSet rs3 = st3.executeQuery("select count(*) from credit_holder_retailers_master");
            rs3.next();
            int count2 = rs3.getInt(1);
            rs3.close();
            rs3 = null;
            st3.close();
            st3 = null;

            if(count2 > 0)
           {
           
            st4 = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs4 = st4.executeQuery("select retailer_idno, retailer_firmname, city from credit_holder_retailers_master order by retailer_idno");
            int rid;
            String rname,rcity;
            String ritem;
            String retailerdata[]=new String[count2];
            int i=0;
            while(rs4.next())
            { 
              rid=rs4.getInt(1);
              rname=rs4.getString(2);
              rcity=rs4.getString(3);
              ritem=String.valueOf(rid)+"$"+rname+"$"+rcity;
              retailerdata[i]=ritem;
              i++;

            }
             
             jcbretailer=new JComboBox<String>(retailerdata);
             jcbretailer.addItemListener(this);
           }
           else
          {
            String retailerdata[]={"ram","sham"};
            jcbretailer=new JComboBox<String>(retailerdata);  
            jcbretailer.addItemListener(this);
         
         }
          
          // jcbretailer.addItemListener(this);

          jcbretailer.setFont(f4);
          add(jcbretailer);
          jcbretailer.setBounds(975,290,300,25); 
 
          } catch (SQLException e1) {
            JOptionPane.showMessageDialog(this, "Problems occured while java oracle connection");
            
        } catch (ClassNotFoundException e2) {
            JOptionPane.showMessageDialog(this, "Problems occured while register the drivers");

        }


        butsave.setEnabled(false);
         butvalidate_retailer.setEnabled(false);
       
        jcbretailer.setEnabled(false);

//JTextField tfpaymentvoucherno, tfpaymentdate, tfretaileridno, tffirmname, tfcity,tfpaymentamount, tfpaymentmode, tfreference;

        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae) 
    {

        
        if(ae.getSource()==butadd)
        {
           


                 tfpaymentvoucherno.setEditable(true);
                 tfpaymentdate.setEditable(true);
                 tfretaileridno.setEditable(true);
                tffirmname.setEditable(true);
                tfcity.setEditable(true);
                tfpaymentamount.setEditable(true);
                tfpaymentmode.setEditable(true);
                tfreference.setEditable(true);


                tfpaymentvoucherno.setText("");
                tfpaymentdate.setText("");
                tfretaileridno.setText("");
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
            butvalidate_retailer.setEnabled(true);
            jcbretailer.setEnabled(true);



        }
        else if(ae.getSource()==butsave)
        {
         if (tfpaymentdate.getText().length() == 0) {
                    tfpaymentdate.requestFocus();
                    JOptionPane.showMessageDialog(this, "Received payment date is empty, please enter Received payment date ");
                } else if (tfretaileridno.getText().length() == 0) {
                    tfretaileridno.requestFocus();
                    JOptionPane.showMessageDialog(this, "Retailer ID no is empty, please enter the Retailer id no ");
                } else if (tffirmname.getText().length() == 0 || tfcity.getText().length() == 0 ) {
                     tfretaileridno.requestFocus();
                    JOptionPane.showMessageDialog(this,"Retailers ID no is not validate,please validate reatailer ID no");
                
                } else if (tfpaymentamount.getText().length() == 0) {
                    tfpaymentamount.requestFocus();
                    JOptionPane.showMessageDialog(this, " Received payment amount is empty, please enter the Received payment amount ");
                }else if (tfpaymentmode.getText().length() == 0) {
                    tfpaymentmode.requestFocus();
                    JOptionPane.showMessageDialog(this, "Information about Received payment is empty, please enter payment mode information ");
                }else if (tfreference.getText().length() == 0) {
                    tfreference.requestFocus();
                    JOptionPane.showMessageDialog(this, "Information about payment reference is empty, please enter payment reference information ");
                }

                else {
                   
                        try {

                            SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
                            Date myDate = sdf2.parse(tfpaymentdate.getText());
                            java.sql.Date paymentDate = new java.sql.Date(myDate.getTime());

                            PreparedStatement pst = con .prepareStatement("insert into received_payments values(?,?,?,?,?,?)");
                           
                            pst.setInt(1, Integer.parseInt(tfpaymentvoucherno.getText()));
                          
                            pst.setDate(2, paymentDate);
                           
                            pst.setInt(3, Integer.parseInt(tfretaileridno.getText()));
                            
                            pst.setInt(4, Integer.parseInt(tfpaymentamount.getText()));
                            
                            pst.setString(5, tfpaymentmode.getText());
                            pst.setString(6, tfreference.getText());
                           
                            pst.executeUpdate();
                            
                            JOptionPane.showMessageDialog(this, "Received payment record is added/saved sucessfully");
                            pst.close();
                            pst = null;

                             PreparedStatement pst4 = con.prepareStatement("update retailers_ledger set outstanding_amount=outstanding_amount-? where retailer_idno=?");
                           
                            pst4.setInt(1,Integer.parseInt(tfpaymentamount.getText()));
                            pst4.setInt(2, Integer.parseInt(tfretaileridno.getText()));
                            pst4.executeUpdate();
                            pst4.close();
                            pst4=null;
                            count++;
                           
                            rs = st.executeQuery("Select * from received_payments order by received_payment_voucherno");
                         
                            butsave.setEnabled(false);
                            butvalidate_retailer.setEnabled(false);
                            jcbretailer.setEnabled(false);
                            tfpaymentvoucherno.setEditable(false);
                            tfpaymentdate.setEditable(false);
                             tfretaileridno.setEditable(false);
                
                            tfpaymentamount.setEditable(false);
                         tfpaymentmode.setEditable(false);
                          tfreference.setEditable(false);

                           
                            

                        } catch (SQLException e4) {
                            JOptionPane.showMessageDialog(this, "Problems occured while adding, saving Received payments record "+e4.getMessage());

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

            
            String vno = JOptionPane.showInputDialog(this,"Enter Received payment voucher no , whose record you want to search ");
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
                    tfretaileridno.setText(String.valueOf(rs.getInt(3)));
                    int retid=0;
                    String retname="",retcity="";
             
                    rs4.beforeFirst();
                    while(rs4.next())
             {
              retid=rs4.getInt(1);
              retname=rs4.getString(2);
              retcity=rs4.getString(3);
             
              if(Integer.parseInt(tfretaileridno.getText())==retid)
              {
                
               
               break;

              }

              }
          
           
              tffirmname.setText(retname);
              tfcity.setText(retcity);
              tfpaymentamount.setText(String.valueOf(rs.getInt(4)));
              tfpaymentmode.setText(rs.getString(5));
              tfreference.setText(rs.getString(6));
              
              JOptionPane.showMessageDialog(this, "Entered Received payments record is found and shown on screen");

                } else {
                    tfpaymentvoucherno.setText("");
                    
                    tfpaymentdate.setText("");
                    tfretaileridno.setText("");
                    tffirmname.setText("");
                    tfcity.setText("");
                    tfpaymentamount.setText("");
                    tfpaymentmode.setText("");
                    tfreference.setText("");
                    
                     JOptionPane.showMessageDialog(this, "Invalid Received payment voucherno, such record not found");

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
       else if(ae.getSource()==butvalidate_retailer)
        {
         if(tfretaileridno.getText().length()==0)
         {
            tfretaileridno.requestFocus();
            JOptionPane.showMessageDialog(this, "Retailer's ID no is blank so cannot validate it");

         }
         else
         {
          
           try {
             int chk=0;
             int retid=0;
             String retname="",retcity="";
             
             rs4.beforeFirst();
             while(rs4.next())
             {
              retid=rs4.getInt(1);
              retname=rs4.getString(2);
              retcity=rs4.getString(3);
             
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
              tfpaymentamount.requestFocus();
             
            }
          else
          {
          tfretaileridno.requestFocus();
          JOptionPane.showMessageDialog(this, "Entered Retailer's ID no is invalid, please enter correct ID number of the Retailer");

          }
          

            } catch (SQLException e12) {
                JOptionPane.showMessageDialog(this, "Problems occured while validating the Retailer");
            }


         }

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
            tfpaymentamount.requestFocus();


        }
    }
    public static void main(String[] args) 
    {
        Received_Payments_DEF obj = new Received_Payments_DEF();
    }
}