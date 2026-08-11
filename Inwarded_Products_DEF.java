// Program for Inwarded digital products data entry form

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;


public class Inwarded_Products_DEF extends JFrame implements ActionListener,ItemListener
{
    JLabel lbtitle1, lbtitle2, lbinwardbillno, lbinwarddate, lboutletidno, lbfirmname, lbcity; 
    JLabel lbtitle3, lbproductidno, lbproductname, lbbrandname, lbinwardqty, lbinwardcost;
    JTextField tfinwardbillno, tfinwarddate, tfoutletidno, tffirmname, tfcity;
    JTextField tfproductidno, tfproductname, tfbrandname, tfinwardqty, tfinwardcost;
    JButton butadd_master,butsave_master, butsearch, butclose,butvalidate_outlet;
    JButton butadd_details, butsave_details,butvalidate_product;
    JComboBox jcboutlet,jcbproducts;
    JTable jtproducts;
    
    

    Connection con = null;
    Statement st = null, st4=null, st6=null;
    ResultSet rs = null, rs4=null, rs6=null;
    int autoid = 0;
    int count = 0;
    double gst = 0;
    int stdcost=0;
   


    Inwarded_Products_DEF ()
{

        setSize(1300, 685);
        setLayout(null);
        setTitle("Purchased/Inwarded Digital products data entry ");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.PINK);
        Font f1 = new Font("Arial Black", Font.PLAIN, 30);
        Font f2 = new Font("Arial", Font.BOLD, 26); 
        Font f3 = new Font("Arial", Font.BOLD, 18);
        Font f4 = new Font("Times new Roman", Font.BOLD, 14);

        
        lbtitle1 = new JLabel("INWARDED DIGITAL PRODUCTS data entry form");
        lbtitle2 = new JLabel("(Entry of purchased Digital products from particular company outlet)");
        lbinwardbillno = new JLabel("Inward bill no.");
        lbinwarddate = new JLabel("Inward date");
        lboutletidno = new JLabel("Inwarded from: Outlet ID no.");
        lbfirmname = new JLabel("Company Outlet Firm name");
        lbcity = new JLabel("Outlet City");
        tfinwardbillno = new JTextField();
        tfinwarddate = new JTextField();
        tfoutletidno = new JTextField();
        tffirmname= new JTextField();
        tfcity= new JTextField();
        butadd_master = new JButton("Add new Inward Bill");
        butsave_master = new JButton("Save Inward data");
        butsearch = new JButton("Search Inward Bill");
        butclose = new JButton("Close the Form");
        butvalidate_outlet = new JButton("Validate");



        lbtitle3 = new JLabel("Purchased/Inwarded Digital Products data entry ");
        lbproductidno = new JLabel("Product's ID no.");
        lbproductname = new JLabel("Product name");
        lbbrandname = new JLabel("Brand name");
        lbinwardqty = new JLabel("Inwarded qty");
        lbinwardcost = new JLabel("Inward cost per qty");
        tfproductidno = new JTextField();
        tfproductname = new JTextField();
        tfbrandname = new JTextField();
        tfinwardqty = new JTextField();
        tfinwardcost = new JTextField();
        butadd_details = new JButton("Add new Product");
        butsave_details= new JButton("Save Product data");
        butvalidate_product = new JButton("Val");
        



        butadd_master.addActionListener(this);
        butsave_master.addActionListener(this);
        butsearch.addActionListener(this);
        butclose.addActionListener(this);
        butvalidate_outlet.addActionListener(this);
        butvalidate_product.addActionListener(this);
        butadd_details.addActionListener(this);
        butsave_details.addActionListener(this);
        


        lbtitle1.setFont(f1);
        lbtitle2.setFont(f2);
        lbinwardbillno.setFont(f3);
        lbinwarddate.setFont(f3);
        lboutletidno.setFont(f3);
        lbfirmname.setFont(f3);
        lbcity.setFont(f3);

        lbtitle3.setFont(f1);
        lbproductidno.setFont(f3);
        lbproductname.setFont(f3);
        lbbrandname.setFont(f3);
        lbinwardqty.setFont(f3);
        lbinwardcost.setFont(f3);

        tfinwardbillno.setFont(f4);
        tfinwarddate.setFont(f4);
        tfoutletidno.setFont(f4);
        tffirmname.setFont(f4);
        tfcity.setFont(f4);

        tfproductidno.setFont(f4);
        tfproductname.setFont(f4);
        tfbrandname.setFont(f4);
        tfinwardqty.setFont(f4);
        tfinwardcost.setFont(f4);


        butadd_master.setFont(f3);
        butsave_master.setFont(f3);
        butsearch.setFont(f3);
        butclose.setFont(f3);
        butvalidate_outlet.setFont(f3);
       
        butadd_details.setFont(f3);
        butsave_details.setFont(f3);
        butvalidate_product.setFont(f3);
     



        add(lbtitle1);
        add(lbtitle2);
        add(lbinwardbillno);
        add(tfinwardbillno);
        add(lbinwarddate);
        add(tfinwarddate);
        add(lboutletidno);
        add(tfoutletidno);
        add(lbfirmname);
        add(tffirmname);
        add(lbcity);
        add(tfcity);
        add(butadd_master);
        add(butsave_master);
        add(butsearch);
        add(butclose);
        add(butvalidate_outlet);

        add(lbtitle3);
        add(lbproductidno);
        add(tfproductidno);
        add(lbproductname);
        add(tfproductname);
        add(lbbrandname);
        add(tfbrandname);
        add(lbinwardqty);
        add(tfinwardqty);
        add(lbinwardcost);
        add(tfinwardcost);
        add(butadd_details);
        add(butsave_details);
        add(butvalidate_product);
 


        lbtitle1.setBounds(250,35,800,35);
        lbtitle2.setBounds(200,75,900,35);       
        lbinwardbillno.setBounds(225,130,125,25);
        tfinwardbillno.setBounds(400,130,150,25);
        lbinwarddate.setBounds(775,130,125,25);
        tfinwarddate.setBounds(950,130,250,25);
        lboutletidno.setBounds(100,165,250,25);
        tfoutletidno.setBounds(400,165,150,25);
       butvalidate_outlet.setBounds(600,165,150,25);
        lbfirmname.setBounds(100,200,250,25);
        tffirmname.setBounds(400,200,800,25);
        lbcity.setBounds(250,235,125,25);
        tfcity.setBounds(400,235,350,25);
        butadd_master.setBounds(125,280,250,30);
        butsave_master.setBounds(425,280,200,30);
        butsearch.setBounds(675,280,200,30);
        butclose.setBounds(925,280,200,30);

        lbtitle3.setBounds(250,380,800,35);
        lbproductidno.setBounds(55,440,150,25);
        tfproductidno.setBounds(250,440,75,25);
       butvalidate_product.setBounds(350,440,75,25);
        lbproductname.setBounds(70,475,125,25);
        tfproductname.setBounds(250,475,400,25);
        lbbrandname.setBounds(85,510,125,25);
        tfbrandname.setBounds(250,510,400,25);
        lbinwardqty.setBounds(75,545,125,25);
        tfinwardqty.setBounds(250,545,150,25);
        lbinwardcost.setBounds(20,580,180,25);
        tfinwardcost.setBounds(250,580,150,25);
        butadd_details.setBounds(150,625,200,30);
        butsave_details.setBounds(400,625,200,30);


        show_table(0);
      
        JScrollPane jsp=new JScrollPane(jtproducts);
        add(jsp);
        jsp.setBounds(700,440,600,165);


        tfinwardbillno.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfinwardbillno.getText().length() >= 6)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });


               tfinwarddate.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfinwarddate.getText().length() >= 10)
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

        tfproductidno.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfproductidno.getText().length() >= 3)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });


        tfinwardqty.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfinwardqty.getText().length() >= 3)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });

        tfinwardcost.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfinwardcost.getText().length() >= 6)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });



      tfinwardbillno.setEditable(false);
      tfinwarddate.setEditable(false);
      tfoutletidno.setEditable(false);
      tffirmname.setEditable(false);
      tfcity.setEditable(false);
      tfproductidno.setEditable(false);
      tfproductname.setEditable(false);
      tfbrandname.setEditable(false);
      tfinwardqty.setEditable(false);
      tfinwardcost.setEditable(false);

           
      

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521/XE",
                    "system",
                    "siddharth31");
             //JOptionPane.showMessageDialog(this, "java oracle connection made sucessfully");

            Statement st2 = con.createStatement();
            ResultSet rs2 = st2.executeQuery("select count(*) from inwarded_products_master");
            rs2.next();
            count = rs2.getInt(1);
            rs2.close();
            rs2 = null;
            st2.close();
            st2 = null;
            st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs = st.executeQuery("select * from inwarded_products_master order by inward_billno");


         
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

          jcboutlet.setFont(f4);
          add(jcboutlet);
          jcboutlet.setBounds(775,165,300,25);


           
            Statement st5 = con.createStatement();
            ResultSet rs5 = st5.executeQuery("select count(*) from digital_products_master");
            rs5.next();
            int count3 = rs5.getInt(1);
            rs5.close();
            rs5 = null;
            st5.close();
            st5 = null;
           
            if(count3 > 0)
           {
              
            st6 = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            JOptionPane.showMessageDialog(this, "apeksha");
            rs6 = st6.executeQuery("select digital_product_idno, product_name, brand_name, gst_in_per,standard_cost from digital_products_master order by digital_product_idno");
             
            int pid;
            String pname,bname;
            String pitem;
            String productdata[]=new String[count3];
            int j=0;
            while(rs6.next())
            { 
              pid=rs6.getInt(1);
              pname=rs6.getString(2);
              bname=rs6.getString(3);
              gst = rs6.getDouble(4);
             
              stdcost = rs6.getInt(5);
               
              pitem=String.valueOf(pid)+"$"+pname+"$"+bname+"$"+String.valueOf(gst)+"$"+String.valueOf(stdcost);
              productdata[j]=pitem;
              j++;

            }
             
             jcbproducts=new JComboBox<String>(productdata);
            jcbproducts.addItemListener(this);
           }
           else
          {
            String productdata[]={"ram","sham"}; 
            jcbproducts=new JComboBox<String>(productdata);  
            jcbproducts.addItemListener(this);
         
          }

          jcbproducts.setFont(f4);
          add(jcbproducts);
          jcbproducts.setBounds(450,440,200,25);

            
           
            
        } catch (SQLException e1) {
            JOptionPane.showMessageDialog(this, "Problems occured while java oracle connection");
            
        } catch (ClassNotFoundException e2) {
            JOptionPane.showMessageDialog(this, "Problems occured while register the drivers");

        }

     



        butsave_master.setEnabled(false);
      
        butadd_details.setEnabled(true);
        butsave_details.setEnabled(false);
        butvalidate_outlet.setEnabled(false);
        butvalidate_product.setEnabled(false);
        jcboutlet.setEnabled(false);
        jcbproducts.setEnabled(false);



 // JTextField tfinwardbillno, tfinwarddate, tfoutletidno, tffirmname, tfcity;
    // JTextField tfproductidno, tfproductname, tfbrandname, tfinwardqty, tfinwardcost;

        setVisible(true);

    }

   void show_table(int ch)
 {

        String heading[]={"Product ID no.","Digital Product name","Brand name","Inward qty","Cost per qty"};
        String data[][]={};
        jtproducts=new JTable(data,heading);
        JScrollPane jsp=new JScrollPane(jtproducts);
        add(jsp);
        jsp.setBounds(700,440,600,165);



 }


  public void actionPerformed(ActionEvent ae) 
    {
         
        if(ae.getSource()==butadd_master)
        {


           tfinwardbillno.setEditable(true);
           tfinwarddate.setEditable(true);
           tfoutletidno.setEditable(true);
           tffirmname.setEditable(true);
           tfcity.setEditable(true);

           tfinwardbillno.setText("");
           tfinwarddate.setText("");
           tfoutletidno.setText("");
           tffirmname.setText("");
           tfcity.setText("");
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

            tfinwardbillno.setText(String.valueOf(autoid + 1));
            tfinwardbillno.setEditable(false);
            Date dt=new Date();
            SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
            String currentdate=sdf.format(dt);
            tfinwarddate.setText(currentdate);

            tfinwarddate.requestFocus();
            butsave_master.setEnabled(true);
            butvalidate_outlet.setEnabled(true);
            jcboutlet.setEnabled(true);




        }
        else if(ae.getSource()==butsave_master)
        {
             

               if (tfinwarddate.getText().length() == 0) {
                    tfinwarddate.requestFocus();
                    JOptionPane.showMessageDialog(this, "inward date is empty, please enter inward date ");
                } else if (tfoutletidno.getText().length() == 0) {
                    tfoutletidno.requestFocus();
                    JOptionPane.showMessageDialog(this, " company Outletidno is empty, please enter the outletidno ");
                } else if (tffirmname.getText().length() == 0 || tfcity.getText().length() == 0 ) {
                    
                    JOptionPane.showMessageDialog(this,"comapny outlet's IDNo is not validate,please validate outlet IDNo");
                
                } 

                else {
                   
                        try {

                            SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
                            Date myDate = sdf2.parse(tfinwarddate.getText());
                            java.sql.Date inwarDate = new java.sql.Date(myDate.getTime());
                            PreparedStatement pst = con .prepareStatement("insert into inwarded_products_master values(?,?,?)");
                           
                            pst.setInt(1, Integer.parseInt(tfinwardbillno.getText()));
                          
                            pst.setDate(2, inwarDate);
                           
                            pst.setInt(3, Integer.parseInt(tfoutletidno.getText()));
                          
                           
                            pst.executeUpdate();
                            
                            JOptionPane.showMessageDialog(this, "inwaredbill's record is added sucessfully");
                            pst.close();
                            pst = null;
                            count++;
                           
                            rs = st.executeQuery("Select * from inwarded_products_master order by inward_billno");
                         
                            butsave_master.setEnabled(false);
                            butvalidate_outlet.setEnabled(false);
                            jcboutlet.setEnabled(false);
                           
                            

                        } catch (SQLException e4) {
                            JOptionPane.showMessageDialog(this, "Problems occured while adding, saving inwared bill master record ");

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
             JOptionPane.showMessageDialog(this, "No inward bill record found,so can not search");
            }
            else
            {

            
            String bno = JOptionPane.showInputDialog(this,"Enter inward bill no , whose record you want to search ");
            int chk = 0;
           
            try {
                rs.beforeFirst();
                while (rs.next()) {
                    if (rs.getInt(1) == Integer.parseInt(bno)) {
                        chk = 1;
                        break;
                    }
                }
                if (chk == 1) {
                    tfinwardbillno.setText(bno);
                    SimpleDateFormat sdf3 = new SimpleDateFormat("dd/MM/yyyy");
                    String inwarddate2 = sdf3.format(rs.getDate(2));
                    tfinwarddate.setText(inwarddate2);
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
            
             
            
                    
                    JOptionPane.showMessageDialog(this, "Entered inward bill record is found and shown on screen");

                } else {
                     JOptionPane.showMessageDialog(this, "Invalid inward bill no, such record not found");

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
    
        else if(ae.getSource()==butvalidate_product)
        {
            if(tfproductidno.getText().length()==0)
         {
            tfproductidno.requestFocus();
            JOptionPane.showMessageDialog(this, "Digital product's idno is blank,please enter the digital product idno  ");

         }
         else
         {
          
           try {
             int chk=0;
             int prid=0;
             String prname="",brname="";
             
             rs6.beforeFirst();
             while(rs6.next())
             {
              prid=rs6.getInt(1);
              prname=rs6.getString(2);
              brname=rs6.getString(3);
              gst = rs6.getDouble(4);
              stdcost=rs6.getInt(5);
             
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
              tfinwardcost.setText(String.valueOf(stdcost));
              tfinwardqty.requestFocus();
             
            }
          else
          {
          tfproductidno.requestFocus();
          JOptionPane.showMessageDialog(this, "Entered product ID no is invalid, please enter correct ID number of the digital product");

          }
          

            } catch (SQLException e13) {
                JOptionPane.showMessageDialog(this, "Problems occured while validating the digital product");
            }


         }


        }

        else if(ae.getSource()==butadd_details)
        {
           if(tfinwardbillno.getText().length()==0 || tfinwarddate.getText().length()==0 || tfoutletidno.getText().length()==0 || tffirmname.getText().length()==0 || tfcity.getText().length()==0)
           {
             JOptionPane.showMessageDialog(this, "inward bill master data is not entered competely,please enter complete master data");
           }
           else
           {

           

           tfproductidno.setEditable(true);
           tfproductname.setEditable(true);
           tfbrandname.setEditable(true);
           tfinwardqty.setEditable(true);
           tfinwardcost.setEditable(true);


             tfproductidno.setText("");
             tfproductname.setText("");
             tfbrandname.setText("");
             tfinwardqty.setText("");
             tfinwardcost.setText("");
             tfproductname.setEditable(false);
             tfbrandname.setEditable(false);

            tfproductidno.requestFocus();
            butsave_details.setEnabled(true);
            butvalidate_product.setEnabled(true);
          
            jcbproducts.setEnabled(true);
        }



        }
        else if(ae.getSource()==butsave_details)
        {
             if(tfinwardbillno.getText().length()==0 || tfinwarddate.getText().length()==0 || tfoutletidno.getText().length()==0 || tffirmname.getText().length()==0 || tfcity.getText().length()==0)
           {
             JOptionPane.showMessageDialog(this, "inward bill master data is not entered competely,please enter complete master data");
           }

         else if (tfproductidno.getText().length() == 0) {
                    tfproductidno.requestFocus();
                    JOptionPane.showMessageDialog(this, "digital products IDNo is empty, please enter product IDNo ");
                } else if (tfproductname.getText().length() == 0 || tfbrandname.getText().length() == 0 ) {
                    
                    JOptionPane.showMessageDialog(this,"digital products IDNo is not validate,please validate product IDNo");
                
                } 
                
          else if (tfinwardqty.getText().length() == 0) {
                    tfinwardqty.requestFocus();
                    JOptionPane.showMessageDialog(this, " products inward quantity is empty, please enter inwarded quantity ");
                } 
                 else if (tfinwardcost.getText().length() == 0) {
                    tfinwardcost.requestFocus();
                    JOptionPane.showMessageDialog(this, " products inward cost is empty, please enter inwarded cost ");
                } 
                else {
                   
                        try {

                            
                            PreparedStatement pst2 = con .prepareStatement("insert into inwarded_products_details values(?,?,?,?)");
                           
                            pst2.setInt(1, Integer.parseInt(tfinwardbillno.getText()));
                            pst2.setInt(2, Integer.parseInt(tfproductidno.getText()));
                            pst2.setInt(3, Integer.parseInt(tfinwardqty.getText()));
                            pst2.setInt(4, Integer.parseInt(tfinwardcost.getText()));
                           
                            pst2.executeUpdate();
                            
                            JOptionPane.showMessageDialog(this, "inwarded products record is added sucessfully");
                            
                            pst2.close();
                            pst2= null;
                            double productamount = Integer.parseInt(tfinwardqty.getText())*Integer.parseInt(tfinwardcost.getText());
                            double gstamount = gst*productamount/100;
                            double netamount = productamount+gstamount;

                        
                           
                            
                         
                            butsave_details.setEnabled(false);
                            butvalidate_product.setEnabled(false);
                            jcbproducts.setEnabled(false);
                           
                            

                        } catch (SQLException e6) {
                            JOptionPane.showMessageDialog(this, "Problems occured while adding, saving inwarded products record ");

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
            tfinwardqty.requestFocus();



        }
         else if(ie.getSource()==jcbproducts)
        {
            String productitem = (String)jcbproducts.getSelectedItem();
            String pitem[] = productitem.split("\\$");
            tfproductidno.setText(pitem[0]);
            tfproductname.setText(pitem[1]);
            tfbrandname.setText(pitem[2]);
            gst = Double.parseDouble(pitem[3]);
            tfinwardcost.setText(pitem[4]);
            tfinwardqty.requestFocus();



        }
    }
    public static void main(String[] args) 
    {
        Inwarded_Products_DEF obj = new Inwarded_Products_DEF ();
    }
}