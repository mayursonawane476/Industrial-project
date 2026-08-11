// Program for Inwarded digital products data entry form

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;


public class Credit_Sales_DEF extends JFrame implements ActionListener,ItemListener
{
    JLabel lbtitle1, lbtitle2, lbcreditsalesbillno, lbcreditsalesdate, lbretaileridno, lbfirmname, lbcity; 
    JLabel lbtitle3, lbproductidno, lbproductname, lbbrandname, lbcreditsalesqty, lbcreditsalescost;
    JTextField tfcreditsalesbillno, tfcreditsalesdate, tfretaileridno, tffirmname, tfcity;
    JTextField tfproductidno, tfproductname, tfbrandname, tfcreditsalesqty, tfcreditsalescost;
    JButton butadd_master,butsave_master, butsearch, butclose,butvalidate_retailer;
    JButton butadd_details, butsave_details,butvalidate_product;
    JComboBox jcbretailer,jcbproducts;
    JTable jtproducts;
    
    

    Connection con = null;
    Statement st = null, st4=null, st6=null;
    ResultSet rs = null, rs4=null, rs6=null;
    int autoid = 0;
    int count = 0;
    double gst = 0;
    int stdcost=0;
   


    Credit_Sales_DEF ()
{

        setSize(1300, 685);
        setLayout(null);
        setTitle("Credit Sales Digital products data entry ");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.PINK);
        Font f1 = new Font("Arial Black", Font.PLAIN, 30);
        Font f2 = new Font("Arial", Font.BOLD, 26); 
        Font f3 = new Font("Arial", Font.BOLD, 18);
        Font f4 = new Font("Times new Roman", Font.BOLD, 14);

        
        lbtitle1 = new JLabel("Digital products CREDIT SALES data entry form");
        lbtitle2 = new JLabel("(Entry of sold Digital products to particular retailer on credit)");
        lbcreditsalesbillno = new JLabel("Credit Sales bill no.");
        lbcreditsalesdate = new JLabel("Credit Sales date");
        lbretaileridno = new JLabel("Credit sold to: Retailer ID no.");
        lbfirmname = new JLabel("Retailer Firm name");
        lbcity = new JLabel("Retailer City");
        tfcreditsalesbillno = new JTextField();
        tfcreditsalesdate = new JTextField();
        tfretaileridno = new JTextField();
        tffirmname= new JTextField();
        tfcity= new JTextField();
        butadd_master = new JButton("Add new Sales Bill");
        butsave_master = new JButton("Save Sales data");
        butsearch = new JButton("Search Sales Bill");
        butclose = new JButton("Close the Form");
        butvalidate_retailer = new JButton("Validate");



        lbtitle3 = new JLabel("Credit sold Digital Products data entry ");
        lbproductidno = new JLabel("Product's ID no.");
        lbproductname = new JLabel("Product name");
        lbbrandname = new JLabel("Brand name");
        lbcreditsalesqty = new JLabel("Credit Sales qty");
        lbcreditsalescost = new JLabel("Sales cost per qty");
        tfproductidno = new JTextField();
        tfproductname = new JTextField();
        tfbrandname = new JTextField();
        tfcreditsalesqty = new JTextField();
        tfcreditsalescost = new JTextField();
        butadd_details = new JButton("Add new Product");
        butsave_details= new JButton("Save Product data");
        butvalidate_product = new JButton("Val");
        



        butadd_master.addActionListener(this);
        butsave_master.addActionListener(this);
        butsearch.addActionListener(this);
        butclose.addActionListener(this);
        butvalidate_retailer.addActionListener(this);
        butvalidate_product.addActionListener(this);
        butadd_details.addActionListener(this);
        butsave_details.addActionListener(this);
        


        lbtitle1.setFont(f1);
        lbtitle2.setFont(f2);
        lbcreditsalesbillno.setFont(f3);
        lbcreditsalesdate.setFont(f3);
        lbretaileridno.setFont(f3);
        lbfirmname.setFont(f3);
        lbcity.setFont(f3);

        lbtitle3.setFont(f1);
        lbproductidno.setFont(f3);
        lbproductname.setFont(f3);
        lbbrandname.setFont(f3);
        lbcreditsalesqty.setFont(f3);
        lbcreditsalescost.setFont(f3);

        tfcreditsalesbillno.setFont(f4);
        tfcreditsalesdate.setFont(f4);
        tfretaileridno.setFont(f4);
        tffirmname.setFont(f4);
        tfcity.setFont(f4);

        tfproductidno.setFont(f4);
        tfproductname.setFont(f4);
        tfbrandname.setFont(f4);
        tfcreditsalesqty.setFont(f4);
        tfcreditsalescost.setFont(f4);


        butadd_master.setFont(f3);
        butsave_master.setFont(f3);
        butsearch.setFont(f3);
        butclose.setFont(f3);
        butvalidate_retailer.setFont(f3);
       
        butadd_details.setFont(f3);
        butsave_details.setFont(f3);
        butvalidate_product.setFont(f3);
     



        add(lbtitle1);
        add(lbtitle2);
        add(lbcreditsalesbillno);
        add(tfcreditsalesbillno);
        add(lbcreditsalesdate);
        add(tfcreditsalesdate);
        add(lbretaileridno);
        add(tfretaileridno);
        add(lbfirmname);
        add(tffirmname);
        add(lbcity);
        add(tfcity);
        add(butadd_master);
        add(butsave_master);
        add(butsearch);
        add(butclose);
        add(butvalidate_retailer);

        add(lbtitle3);
        add(lbproductidno);
        add(tfproductidno);
        add(lbproductname);
        add(tfproductname);
        add(lbbrandname);
        add(tfbrandname);
        add(lbcreditsalesqty);
        add(tfcreditsalesqty);
        add(lbcreditsalescost);
        add(tfcreditsalescost);
        add(butadd_details);
        add(butsave_details);
        add(butvalidate_product);
 


        lbtitle1.setBounds(250,35,800,40);
        lbtitle2.setBounds(250,75,800,35);       
        lbcreditsalesbillno.setBounds(175,130,175,25);
        tfcreditsalesbillno.setBounds(400,130,150,25);
        lbcreditsalesdate.setBounds(750,130,150,25);
        tfcreditsalesdate.setBounds(950,130,250,25);
        lbretaileridno.setBounds(90,165,260,25);
        tfretaileridno.setBounds(400,165,150,25);
       butvalidate_retailer.setBounds(600,165,150,25);
        lbfirmname.setBounds(100,200,250,25);
        tffirmname.setBounds(400,200,800,25);
        lbcity.setBounds(240,235,125,25);
        tfcity.setBounds(400,235,350,25);
        butadd_master.setBounds(125,280,250,30);
        butsave_master.setBounds(425,280,200,30);
        butsearch.setBounds(675,280,200,30);
        butclose.setBounds(925,280,200,30);

        lbtitle3.setBounds(300,380,700,40);
        lbproductidno.setBounds(55,440,150,25);
        tfproductidno.setBounds(250,440,75,25);
       butvalidate_product.setBounds(350,440,75,25);
        lbproductname.setBounds(70,475,125,25);
        tfproductname.setBounds(250,475,400,25);
        lbbrandname.setBounds(85,510,125,25);
        tfbrandname.setBounds(250,510,400,25);
        lbcreditsalesqty.setBounds(50,545,150,25);
        tfcreditsalesqty.setBounds(250,545,150,25);
        lbcreditsalescost.setBounds(30,580,175,25);
        tfcreditsalescost.setBounds(250,580,150,25);
        butadd_details.setBounds(150,625,200,30);
        butsave_details.setBounds(400,625,200,30);

        show_table(0,0);
       // JScrollPane jsp=new JScrollPane(jtproducts);
        //add(jsp);
        //jsp.setBounds(700,440,600,165);
      

       

        tfcreditsalesbillno.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfcreditsalesbillno.getText().length() >= 6)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });


               tfcreditsalesdate.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfcreditsalesdate.getText().length() >= 10)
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


        tfcreditsalesqty.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfcreditsalesqty.getText().length() >= 3)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });

        tfcreditsalescost.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfcreditsalescost.getText().length() >= 6)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });



      tfcreditsalesbillno.setEditable(false);
      tfcreditsalesdate.setEditable(false);
      tfretaileridno.setEditable(false);
      tffirmname.setEditable(false);
      tfcity.setEditable(false);
      tfproductidno.setEditable(false);
      tfproductname.setEditable(false);
      tfbrandname.setEditable(false);
      tfcreditsalesqty.setEditable(false);
      tfcreditsalescost.setEditable(false);

           
      

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521/XE",
                    "system",
                    "siddharth31");
             //JOptionPane.showMessageDialog(this, "java oracle connection made sucessfully");

            Statement st2 = con.createStatement();
            ResultSet rs2 = st2.executeQuery("select count(*) from credit_sales_master");
            rs2.next();
            count = rs2.getInt(1);
            rs2.close();
            rs2 = null;
            st2.close();
            st2 = null;
            st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs = st.executeQuery("select * from credit_sales_master order by creditsales_billno");


         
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

          jcbretailer.setFont(f4);
          add(jcbretailer);
          jcbretailer.setBounds(775,165,300,25);


           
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
        butvalidate_retailer.setEnabled(false);
        butvalidate_product.setEnabled(false);
        jcbretailer.setEnabled(false);
        jcbproducts.setEnabled(false);



 // JTextField tfcreditsalesbillno, tfcreditsalesdate, tfretaileridno, tffirmname, tfcity;
    // JTextField tfproductidno, tfproductname, tfbrandname, tfcreditsalesqty, tfcreditsalescost;

        setVisible(true);

    }
    void show_table(int ch,int billno)
    {
        String heading[]={"Product ID no.","Digital Product name","Brand name","Sales qty","Cost per qty"};
        if(ch==0)
        {

        
        String data[][]={};
        jtproducts=new JTable(data,heading);
        JScrollPane jsp=new JScrollPane(jtproducts);
        add(jsp);
        jsp.setBounds(700,440,600,165);
        }
        else
        {
            try{
            Statement st7 = con.createStatement();
            ResultSet rs7 = st7.executeQuery("select count(*) from credit_sales_details where creditsales_billno="+String.valueOf(billno));
           
            rs7.next();
            int count7 = rs7.getInt(1);
            rs7.close();
            rs7=null;
            st7.close();
            st7=null;
            if(count7==0)
            {
            String data[][]= {};
            jtproducts=new JTable(data,heading);
            JScrollPane jsp=new JScrollPane(jtproducts);
           add(jsp);
           jsp.setBounds(700,440,600,165);

            }
            else
            {
         
            String data[][]= new String[count7][5];
            Statement st8 = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs8 = st8.executeQuery("select w.digital_product_idno,p.product_name,p.brand_name,w.creditsales_qty,w.creditsales_cost from credit_sales_details w, digital_products_master p where w.digital_product_idno=p.digital_product_idno and w.creditsales_billno="+String.valueOf(billno)+" order by w.digital_product_idno");
           
            int pid;
            String pname,bname;
            int qty, cost;
            
            int i=0;
            while(rs8.next())
            {
              
              pid=rs8.getInt(1);
              pname=rs8.getString(2);
              bname=rs8.getString(3);
              qty=rs8.getInt(4);
              cost=rs8.getInt(5);
              
              data[i][0]=String.valueOf(pid);
              data[i][1]=pname;
              data[i][2]=bname;
              data[i][3]=String.valueOf(qty);
              data[i][4]=String.valueOf(cost);
              i++;

              
            }
              
            rs8.close();
            rs8=null;
            st8.close();
            st8=null;
           
            jtproducts=new JTable(data,heading);
            JScrollPane jsp=new JScrollPane(jtproducts);
             add(jsp);
             jsp.setBounds(700,440,600,165);
           
            }
        }
            catch (SQLException e14) {
            JOptionPane.showMessageDialog(this, "Problems occured while constructing the table");

        }
    }

            
 }

    public void actionPerformed(ActionEvent ae) 
    {
         
        if(ae.getSource()==butadd_master)
        {


           tfcreditsalesbillno.setEditable(true);
           tfcreditsalesdate.setEditable(true);
           tfretaileridno.setEditable(true);
           tffirmname.setEditable(true);
           tfcity.setEditable(true);

           tfcreditsalesbillno.setText("");
           tfcreditsalesdate.setText("");
           tfretaileridno.setText("");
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

            tfcreditsalesbillno.setText(String.valueOf(autoid + 1));
            tfcreditsalesbillno.setEditable(false);
            Date dt=new Date();
            SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
            String currentdate=sdf.format(dt);
            tfcreditsalesdate.setText(currentdate);

            tfcreditsalesdate.requestFocus();
            butsave_master.setEnabled(true);
            butvalidate_retailer.setEnabled(true);
            jcbretailer.setEnabled(true);




        }
        else if(ae.getSource()==butsave_master)
        {
             

               if (tfcreditsalesdate.getText().length() == 0) {
                    tfcreditsalesdate.requestFocus();
                    JOptionPane.showMessageDialog(this, "Credit sales date is empty, please enter Credit sales date ");
                } else if (tfretaileridno.getText().length() == 0) {
                    tfretaileridno.requestFocus();
                    JOptionPane.showMessageDialog(this, "  Retaileridno is empty, please enter the retaileridno ");
                } else if (tffirmname.getText().length() == 0 || tfcity.getText().length() == 0 ) {
                    
                    JOptionPane.showMessageDialog(this,"Retailer's IDNo is not validate,please validate Retailer IDNo");
                
                } 

                else {
                   
                        try {

                            SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
                            Date myDate = sdf2.parse(tfcreditsalesdate.getText());
                            java.sql.Date creditsalesDate = new java.sql.Date(myDate.getTime());
                            PreparedStatement pst = con .prepareStatement("insert into credit_sales_master values(?,?,?)");
                           
                            pst.setInt(1, Integer.parseInt(tfcreditsalesbillno.getText()));
                          
                            pst.setDate(2, creditsalesDate);
                           
                            pst.setInt(3, Integer.parseInt(tfretaileridno.getText()));
                          
                           
                            pst.executeUpdate();
                            
                            JOptionPane.showMessageDialog(this, "Creditsales record is added sucessfully");
                            pst.close();
                            pst = null;
                            count++;
                           
                            rs = st.executeQuery("Select * from credit_sales_master order by creditsales_billno");
                         
                            butsave_master.setEnabled(false);
                            butvalidate_retailer.setEnabled(false);
                            jcbretailer.setEnabled(false);
                           
                            

                        } catch (SQLException e4) {
                            JOptionPane.showMessageDialog(this, "Problems occured while adding, saving credit sales master record ");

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
             JOptionPane.showMessageDialog(this, "No credit sales bill record found,so can not search");
            }
            else
            {

            
            String bno = JOptionPane.showInputDialog(this,"Enter credit sales bill no , whose record you want to search ");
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
                    tfcreditsalesbillno.setText(bno);
                    SimpleDateFormat sdf3 = new SimpleDateFormat("dd/MM/yyyy");
                    String creditsalesdate2 = sdf3.format(rs.getDate(2));
                    tfcreditsalesdate.setText(creditsalesdate2);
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
              show_table(1, Integer.parseInt(bno));
            
              JOptionPane.showMessageDialog(this, "Entered credit sales bill record is found and shown on screen");

                } else {
                    tfcreditsalesbillno.setText("");
                    
                    tfcreditsalesdate.setText("");
                    tfretaileridno.setText("");
                    

             
          
           
              tffirmname.setText("");
              tfcity.setText("");
                    show_table(0, 0);
                     JOptionPane.showMessageDialog(this, "Invalid credit sales bill no, such record not found");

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
                rs4= null;
                st4.close();
                st4 = null;
                rs6.close();
                rs6= null;
                st6.close();
                st6 = null;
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
             
              if(Integer.parseInt(tfretaileridno.getText())==outid)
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
          tfretaileridno.requestFocus();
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
              tfcreditsalescost.setText(String.valueOf(stdcost));
              tfcreditsalesqty.requestFocus();
             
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
           if(tfcreditsalesbillno.getText().length()==0 || tfcreditsalesdate.getText().length()==0 || tfretaileridno.getText().length()==0 || tffirmname.getText().length()==0 || tfcity.getText().length()==0)
           {
             JOptionPane.showMessageDialog(this, "Credit sales bill master data is not entered competely,please enter complete master data");
           }
           else
           {

           

           tfproductidno.setEditable(true);
           tfproductname.setEditable(true);
           tfbrandname.setEditable(true);
           tfcreditsalesqty.setEditable(true);
           tfcreditsalescost.setEditable(true);


             tfproductidno.setText("");
             tfproductname.setText("");
             tfbrandname.setText("");
             tfcreditsalesqty.setText("");
             tfcreditsalescost.setText("");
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
             if(tfcreditsalesbillno.getText().length()==0 || tfcreditsalesdate.getText().length()==0 || tfretaileridno.getText().length()==0 || tffirmname.getText().length()==0 || tfcity.getText().length()==0)
           {
             JOptionPane.showMessageDialog(this, "Credit sales bill master data is not entered competely,please enter complete master data");
           }

         else if (tfproductidno.getText().length() == 0) {
                    tfproductidno.requestFocus();
                    JOptionPane.showMessageDialog(this, "digital products IDNo is empty, please enter product IDNo ");
                } else if (tfproductname.getText().length() == 0 || tfbrandname.getText().length() == 0 ) {
                    
                    JOptionPane.showMessageDialog(this,"digital products IDNo is not validate,please validate product IDNo");
                
                } 
                
          else if (tfcreditsalesqty.getText().length() == 0) {
                    tfcreditsalesqty.requestFocus();
                    JOptionPane.showMessageDialog(this, " products credit sales qty is empty, please enter credit sold qty ");
                } 
                 else if (tfcreditsalescost.getText().length() == 0) {
                    tfcreditsalescost.requestFocus();
                    JOptionPane.showMessageDialog(this, " products credit sales cost is empty, please enter credit sales cost ");
                } 
                else {
                   
                        try {

                            
                            PreparedStatement pst2 = con .prepareStatement("insert into credit_sales_details values(?,?,?,?)");
                           
                            pst2.setInt(1, Integer.parseInt(tfcreditsalesbillno.getText()));
                            pst2.setInt(2, Integer.parseInt(tfproductidno.getText()));
                            pst2.setInt(3, Integer.parseInt(tfcreditsalesqty.getText()));
                            pst2.setInt(4, Integer.parseInt(tfcreditsalescost.getText()));
                           
                            pst2.executeUpdate();
                            
                            JOptionPane.showMessageDialog(this, "credit sales products record is added sucessfully");
                            
                            pst2.close();
                            pst2= null;
                            show_table(1, Integer.parseInt(tfcreditsalesbillno.getText()));
                            PreparedStatement pst3 = con .prepareStatement("update products_current_stock set current_stock=current_stock-? where digital_product_idno=?");
                           
                            pst3.setInt(1, Integer.parseInt(tfcreditsalesqty.getText()));
                            pst3.setInt(2, Integer.parseInt(tfproductidno.getText()));
                            pst3.executeUpdate();
                            pst3.close();
                            pst3=null;
                            double productamount = Integer.parseInt(tfcreditsalesqty.getText())*Integer.parseInt(tfcreditsalescost.getText());
                            double gstamount = gst*productamount/100;
                            double netamount = productamount+gstamount;
                            PreparedStatement pst4 = con .prepareStatement("update retailers_ledger set outstanding_amount=outstanding_amount+? where retailer_idno=?");
                           
                            pst4.setInt(1,(int)Math.round(netamount));
                            pst4.setInt(2, Integer.parseInt(tfretaileridno.getText()));
                            pst4.executeUpdate();
                            pst4.close();
                            pst4=null;

                        
                           
                            
                         
                            butsave_details.setEnabled(false);
                            butvalidate_product.setEnabled(false);
                            jcbproducts.setEnabled(false);
                           
                            

                        } catch (SQLException e6) {
                            JOptionPane.showMessageDialog(this, "Problems occured while adding, saving credit sales products record ");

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
            tfcreditsalesqty.requestFocus();



        }
         else if(ie.getSource()==jcbproducts)
        {
            String productitem = (String)jcbproducts.getSelectedItem();
            String pitem[] = productitem.split("\\$");
            tfproductidno.setText(pitem[0]);
            tfproductname.setText(pitem[1]);
            tfbrandname.setText(pitem[2]);
            gst = Double.parseDouble(pitem[3]);
            tfcreditsalescost.setText(pitem[4]);
            tfcreditsalesqty.requestFocus();



        }
    }
    public static void main(String[] args) 
    {
        Credit_Sales_DEF obj = new Credit_Sales_DEF ();
    }
}
