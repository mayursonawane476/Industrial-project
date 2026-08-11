
// Program for Inwarded digital products data entry form

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;


public class Cash_Sales_DEF extends JFrame implements ActionListener,ItemListener
{
    JLabel lbtitle1, lbtitle2, lbcashsalesbillno, lbcashsalesdate, lbclientidno, lbclientname, lbcity,lbnetamount; 
    JLabel lbtitle3, lbproductidno, lbproductname, lbbrandname, lbcashsalesqty, lbcashsalescost;
    JTextField tfcashsalesbillno, tfcashsalesdate, tfclientidno, tfclientname, tfcity,tfnetamount;
    JTextField tfproductidno, tfproductname, tfbrandname, tfcashsalesqty, tfcashsalescost;
    JButton butadd_master,butsave_master, butsearch, butclose,butvalidate_client;
    JButton butadd_details, butsave_details,butvalidate_product;
    JComboBox jcbclient,jcbproducts;
    JTable jtproducts;
    
    

    Connection con = null;
    Statement st = null, st4=null, st6=null;
    ResultSet rs = null, rs4=null, rs6=null;
    int autoid = 0;
    int count = 0;
    double gst = 0;
    int stdcost=0;
   


    Cash_Sales_DEF ()
{

        setSize(1300, 685);
        setLayout(null);
        setTitle("Cash Sales Digital products data entry ");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.PINK);
        Font f1 = new Font("Arial Black", Font.PLAIN, 30);
        Font f2 = new Font("Arial", Font.BOLD, 26); 
        Font f3 = new Font("Arial", Font.BOLD, 18);
        Font f4 = new Font("Times new Roman", Font.BOLD, 14);

        
        lbtitle1 = new JLabel("Digital products CASH SALES data entry form");
        lbtitle2 = new JLabel("(Entry of sold Digital products to particular client on cash)");
        lbcashsalesbillno = new JLabel("Cash Sales bill no.");
        lbcashsalesdate = new JLabel("Cash Sales date");
        lbclientidno = new JLabel("Cash sold to: Client ID no.");
        lbclientname = new JLabel("Client Name");
        lbcity = new JLabel("Client City");
        lbnetamount = new JLabel("Net cash sales bill amount");
        tfcashsalesbillno = new JTextField();
        tfcashsalesdate = new JTextField();
        tfclientidno = new JTextField();
        tfclientname= new JTextField();

        tfcity= new JTextField();
        tfnetamount= new JTextField();
        butadd_master = new JButton("Add new Sales Bill");
        butsave_master = new JButton("Save Sales data");
        butsearch = new JButton("Search Sales Bill");
        butclose = new JButton("Close the Form");
        butvalidate_client = new JButton("Validate");



        lbtitle3 = new JLabel("Cash sold Digital Products data entry ");
        lbproductidno = new JLabel("Product's ID no.");
        lbproductname = new JLabel("Product name");
        lbbrandname = new JLabel("Brand name");
        lbcashsalesqty = new JLabel("Cash Sales qty");
        lbcashsalescost = new JLabel("Sales cost per qty");
        tfproductidno = new JTextField();
        tfproductname = new JTextField();
        tfbrandname = new JTextField();
        tfcashsalesqty = new JTextField();
        tfcashsalescost = new JTextField();
        butadd_details = new JButton("Add new Product");
        butsave_details= new JButton("Save Product data");
        butvalidate_product = new JButton("Val");
        



        butadd_master.addActionListener(this);
        butsave_master.addActionListener(this);
        butsearch.addActionListener(this);
        butclose.addActionListener(this);
        butvalidate_client.addActionListener(this);
        butvalidate_product.addActionListener(this);
        butadd_details.addActionListener(this);
        butsave_details.addActionListener(this);
        


        lbtitle1.setFont(f1);
        lbtitle2.setFont(f2);
        lbcashsalesbillno.setFont(f3);
        lbcashsalesdate.setFont(f3);
        lbclientidno.setFont(f3);
        lbclientname.setFont(f3);
        lbcity.setFont(f3);
        lbnetamount.setFont(f3);

        lbtitle3.setFont(f1);
        lbproductidno.setFont(f3);
        lbproductname.setFont(f3);
        lbbrandname.setFont(f3);
        lbcashsalesqty.setFont(f3);
        lbcashsalescost.setFont(f3);

        tfcashsalesbillno.setFont(f4);
        tfcashsalesdate.setFont(f4);
        tfclientidno.setFont(f4);
        tfclientname.setFont(f4);
        tfcity.setFont(f4);
        tfnetamount.setFont(f4);
        tfproductidno.setFont(f4);
        tfproductname.setFont(f4);
        tfbrandname.setFont(f4);
        tfcashsalesqty.setFont(f4);
        tfcashsalescost.setFont(f4);


        butadd_master.setFont(f3);
        butsave_master.setFont(f3);
        butsearch.setFont(f3);
        butclose.setFont(f3);
        butvalidate_client.setFont(f3);
       
        butadd_details.setFont(f3);
        butsave_details.setFont(f3);
        butvalidate_product.setFont(f3);
     



        add(lbtitle1);
        add(lbtitle2);
        add(lbcashsalesbillno);
        add(tfcashsalesbillno);
        add(lbcashsalesdate);
        add(tfcashsalesdate);
        add(lbclientidno);
        add(tfclientidno);
        add(lbclientname);
        add(tfclientname);
        add(lbcity);
        add(tfcity);
        add(lbnetamount);
        add(tfnetamount);
        add(butadd_master);
        add(butsave_master);
        add(butsearch);
        add(butclose);
        add(butvalidate_client);

        add(lbtitle3);
        add(lbproductidno);
        add(tfproductidno);
        add(lbproductname);
        add(tfproductname);
        add(lbbrandname);
        add(tfbrandname);
        add(lbcashsalesqty);
        add(tfcashsalesqty);
        add(lbcashsalescost);
        add(tfcashsalescost);
        add(butadd_details);
        add(butsave_details);
        add(butvalidate_product);
 


        lbtitle1.setBounds(275,35,750,40);
        lbtitle2.setBounds(275,75,750,35);       
        lbcashsalesbillno.setBounds(175,130,175,25);
        tfcashsalesbillno.setBounds(400,130,150,25);
        lbcashsalesdate.setBounds(750,130,150,25);
        tfcashsalesdate.setBounds(950,130,250,25);
        lbclientidno.setBounds(105,165,240,25);
        tfclientidno.setBounds(400,165,150,25);
       butvalidate_client.setBounds(600,165,150,25);
        lbclientname.setBounds(225,200,125,25);
        tfclientname.setBounds(400,200,800,25);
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
        lbcashsalesqty.setBounds(60,545,140,25);
        tfcashsalesqty.setBounds(250,545,150,25);
        lbcashsalescost.setBounds(30,580,175,25);
        tfcashsalescost.setBounds(250,580,150,25);
        lbnetamount.setBounds(850,625,240,25);
        tfnetamount.setBounds(1100,625,200,25);
        butadd_details.setBounds(150,625,200,30);
        butsave_details.setBounds(400,625,200,30);

        show_table(0,0);
       // JScrollPane jsp=new JScrollPane(jtproducts);
        //add(jsp);
        //jsp.setBounds(700,440,600,165);
      

       

        tfcashsalesbillno.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfcashsalesbillno.getText().length() >= 6)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });


               tfcashsalesdate.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfcashsalesdate.getText().length() >= 10)
                            ke.consume();
                    }
                });

        tfclientidno.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfclientidno.getText().length() >= 2)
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


        tfcashsalesqty.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfcashsalesqty.getText().length() >= 3)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });

        tfcashsalescost.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfcashsalescost.getText().length() >= 6)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });



      tfcashsalesbillno.setEditable(false);
      tfcashsalesdate.setEditable(false);
      tfclientidno.setEditable(false);
      tfclientname.setEditable(false);
      tfcity.setEditable(false);
      tfproductidno.setEditable(false);
      tfproductname.setEditable(false);
      tfbrandname.setEditable(false);
      tfcashsalesqty.setEditable(false);
      tfcashsalescost.setEditable(false);
      tfnetamount.setEditable(false);

           
      

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521/XE",
                    "system",
                    "siddharth31");
             //JOptionPane.showMessageDialog(this, "java oracle connection made sucessfully");

            Statement st2 = con.createStatement();
            ResultSet rs2 = st2.executeQuery("select count(*) from cash_sales_master");
            rs2.next();
            count = rs2.getInt(1);
            rs2.close();
            rs2 = null;
            st2.close();
            st2 = null;
            st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs = st.executeQuery("select * from cash_sales_master order by cashsales_billno");


         
            Statement st3 = con.createStatement();
            ResultSet rs3 = st3.executeQuery("select count(*) from ordinary_clients_master");
            rs3.next();
            int count2 = rs3.getInt(1);
            rs3.close();
            rs3 = null;
            st3.close();
            st3 = null;

            if(count2 > 0)
           {
              
             st4 = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
             rs4 = st4.executeQuery("select client_idno, client_name, city from ordinary_clients_master order by client_idno");
            int cid;
            String cname,ccity;
            String citem;
            String cilentdata[]=new String[count2];
            int i=0;
            while(rs4.next())
            { 
              cid=rs4.getInt(1);
              cname=rs4.getString(2);
              ccity=rs4.getString(3);
              citem=String.valueOf(cid)+"$"+cname+"$"+ccity;
              cilentdata[i]=citem;
              i++;

            }
             
             jcbclient=new JComboBox<String>(cilentdata);
             jcbclient.addItemListener(this);
           }
           else
          {
            String cilentdata[]={"ram","sham"};
            jcbclient=new JComboBox<String>(cilentdata);  
            jcbclient.addItemListener(this);
         
          }

          jcbclient.setFont(f4);
          add(jcbclient);
          jcbclient.setBounds(775,165,300,25);


           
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
        butvalidate_client.setEnabled(false);
        butvalidate_product.setEnabled(false);
        jcbclient.setEnabled(false);
        jcbproducts.setEnabled(false);



 // JTextField tfcashsalesbillno, tfcashsalesdate, tfclientidno, tfclientname, tfcity;
    // JTextField tfproductidno, tfproductname, tfbrandname, tfcashsalesqty, tfcashsalescost;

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
            ResultSet rs7 = st7.executeQuery("select count(*) from cash_sales_details where cashsales_billno="+String.valueOf(billno));
           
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
            ResultSet rs8 = st8.executeQuery("select w.digital_product_idno,p.product_name,p.brand_name,w.cashsales_qty,w.cashsales_cost from cash_sales_details w, digital_products_master p where w.digital_product_idno=p.digital_product_idno and w.cashsales_billno="+String.valueOf(billno)+" order by w.digital_product_idno");
           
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


           tfcashsalesbillno.setEditable(true);
           tfcashsalesdate.setEditable(true);
           tfclientidno.setEditable(true);
           tfclientname.setEditable(true);
           tfcity.setEditable(true);

           tfcashsalesbillno.setText("");
           tfcashsalesdate.setText("");
           tfclientidno.setText("");
           tfclientname.setText("");
           tfcity.setText("");
           tfclientname.setEditable(false);
           tfcity.setEditable(false);


            try {
                if (count > 0) {
                    rs.last();
                    autoid = rs.getInt(1);
                }
            } catch (SQLException e3) {
                JOptionPane.showMessageDialog(this, "Problems occured while generarting auto code");
            }

            tfcashsalesbillno.setText(String.valueOf(autoid + 1));
            tfcashsalesbillno.setEditable(false);
            Date dt=new Date();
            SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
            String currentdate=sdf.format(dt);
            tfcashsalesdate.setText(currentdate);

            tfcashsalesdate.requestFocus();
            butsave_master.setEnabled(true);
            butvalidate_client.setEnabled(true);
            jcbclient.setEnabled(true);




        }
        else if(ae.getSource()==butsave_master)
        {
             

               if (tfcashsalesdate.getText().length() == 0) {
                    tfcashsalesdate.requestFocus();
                    JOptionPane.showMessageDialog(this, "Cash sales date is empty, please enter Cash sales date ");
                } else if (tfclientidno.getText().length() == 0) {
                    tfclientidno.requestFocus();
                    JOptionPane.showMessageDialog(this, "  Clientidno is empty, please enter the clientidno ");
                } else if (tfclientname.getText().length() == 0 || tfcity.getText().length() == 0 ) {
                    
                    JOptionPane.showMessageDialog(this,"Client's IDNo is not validated ,please validate Client IDNo");
                
                } 

                else {
                   
                        try {

                            SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
                            Date myDate = sdf2.parse(tfcashsalesdate.getText());
                            java.sql.Date cashsalesDate = new java.sql.Date(myDate.getTime());
                            PreparedStatement pst = con .prepareStatement("insert into cash_sales_master values(?,?,?)");
                           
                            pst.setInt(1, Integer.parseInt(tfcashsalesbillno.getText()));
                          
                            pst.setDate(2, cashsalesDate);
                           
                            pst.setInt(3, Integer.parseInt(tfclientidno.getText()));
                          
                           
                            pst.executeUpdate();
                            
                            JOptionPane.showMessageDialog(this, "Cashsales record is added sucessfully");
                            pst.close();
                            pst = null;
                            count++;
                           
                            rs = st.executeQuery("Select * from cash_sales_master order by cashsales_billno");
                         
                            butsave_master.setEnabled(false);
                            butvalidate_client.setEnabled(false);
                            jcbclient.setEnabled(false);
                           
                            

                        } catch (SQLException e4) {
                            JOptionPane.showMessageDialog(this, "Problems occured while adding, saving cash sales master record ");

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
             JOptionPane.showMessageDialog(this, "No cash sales bill record found,so can not search");
            }
            else
            {

            
            String bno = JOptionPane.showInputDialog(this,"Enter cash sales bill no , whose record you want to search ");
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
                    tfcashsalesbillno.setText(bno);
                    SimpleDateFormat sdf3 = new SimpleDateFormat("dd/MM/yyyy");
                    String cashsalesdate2 = sdf3.format(rs.getDate(2));
                    tfcashsalesdate.setText(cashsalesdate2);
                    tfclientidno.setText(String.valueOf(rs.getInt(3)));
                    int clid=0;
                    String clname="",clcity="";
             
                    rs4.beforeFirst();
                    while(rs4.next())
             {
              clid=rs4.getInt(1);
              clname=rs4.getString(2);
              clcity=rs4.getString(3);
             
              if(Integer.parseInt(tfclientidno.getText())==clid)
              {
                
               
               break;

              }

              }
          
           
              tfclientname.setText(clname);
              tfcity.setText(clcity);
              show_table(1, Integer.parseInt(bno));
            
              JOptionPane.showMessageDialog(this, "Entered cash sales bill record is found and shown on screen");

                } else {
                    tfcashsalesbillno.setText("");
                    
                    tfcashsalesdate.setText("");
                    tfclientidno.setText("");
                    

             
          
           
              tfclientname.setText("");
              tfcity.setText("");
                    show_table(0, 0);
                     JOptionPane.showMessageDialog(this, "Invalid cash sales bill no, such record not found");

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
       else if(ae.getSource()==butvalidate_client)
        {
            if(tfclientidno.getText().length()==0)
         {
            tfclientidno.requestFocus();
            JOptionPane.showMessageDialog(this, "Client's idno is blank so cannot validate it");

         }
         else
         {
          
           try {
             int chk=0;
             int clid=0;
             String clname="",clcity="";
             
             rs4.beforeFirst();
             while(rs4.next())
             {
              clid=rs4.getInt(1);
              clname=rs4.getString(2);
              clcity=rs4.getString(3);
             
              if(Integer.parseInt(tfclientidno.getText())==clid)
              {
                
               chk=1;
               break;

              }

              }
           if(chk==1)
           {
              tfclientname.setText(clname);
              tfcity.setText(clcity);
            
             
            }
          else
          {
          tfclientidno.requestFocus();
          JOptionPane.showMessageDialog(this, "Entered Client's ID no is invalid, please enter correct ID number of the client");

          }
          

            } catch (SQLException e12) {
                JOptionPane.showMessageDialog(this, "Problems occured while validating the client");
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
              tfcashsalescost.setText(String.valueOf(stdcost));
              tfcashsalesqty.requestFocus();
             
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
           if(tfcashsalesbillno.getText().length()==0 || tfcashsalesdate.getText().length()==0 || tfclientidno.getText().length()==0 || tfclientname.getText().length()==0 || tfcity.getText().length()==0)
           {
             JOptionPane.showMessageDialog(this, "Cash sales bill master data is not entered competely,please enter complete master data");
           }
           else
           {

           

           tfproductidno.setEditable(true);
           tfproductname.setEditable(true);
           tfbrandname.setEditable(true);
           tfcashsalesqty.setEditable(true);
           tfcashsalescost.setEditable(true);


             tfproductidno.setText("");
             tfproductname.setText("");
             tfbrandname.setText("");
             tfcashsalesqty.setText("");
             tfcashsalescost.setText("");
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
             if(tfcashsalesbillno.getText().length()==0 || tfcashsalesdate.getText().length()==0 || tfclientidno.getText().length()==0 || tfclientname.getText().length()==0 || tfcity.getText().length()==0)
           {
             JOptionPane.showMessageDialog(this, "Cash sales bill master data is not entered competely,please enter complete master data");
           }

         else if (tfproductidno.getText().length() == 0) {
                    tfproductidno.requestFocus();
                    JOptionPane.showMessageDialog(this, "digital products IDNo is empty, please enter product IDNo ");
                } else if (tfproductname.getText().length() == 0 || tfbrandname.getText().length() == 0 ) {
                    
                    JOptionPane.showMessageDialog(this,"digital products IDNo is not validate,please validate product IDNo");
                
                } 
                
          else if (tfcashsalesqty.getText().length() == 0) {
                    tfcashsalesqty.requestFocus();
                    JOptionPane.showMessageDialog(this, " products cash sales qty is empty, please enter cash sold qty ");
                } 
                 else if (tfcashsalescost.getText().length() == 0) {
                    tfcashsalescost.requestFocus();
                    JOptionPane.showMessageDialog(this, " products cash sales cost is empty, please enter cash sales cost ");
                } 
                else {
                   
                        try {

                            
                            PreparedStatement pst2 = con .prepareStatement("insert into cash_sales_details values(?,?,?,?)");
                           
                            pst2.setInt(1, Integer.parseInt(tfcashsalesbillno.getText()));
                            pst2.setInt(2, Integer.parseInt(tfproductidno.getText()));
                            pst2.setInt(3, Integer.parseInt(tfcashsalesqty.getText()));
                            pst2.setInt(4, Integer.parseInt(tfcashsalescost.getText()));
                           
                            pst2.executeUpdate();
                            
                            JOptionPane.showMessageDialog(this, "cash sales products record is added sucessfully");
                            
                            pst2.close();
                            pst2= null;
                            show_table(1, Integer.parseInt(tfcashsalesbillno.getText()));
                            PreparedStatement pst3 = con .prepareStatement("update products_current_stock set current_stock=current_stock-? where digital_product_idno=?");
                           
                            pst3.setInt(1, Integer.parseInt(tfcashsalesqty.getText()));
                            pst3.setInt(2, Integer.parseInt(tfproductidno.getText()));
                            pst3.executeUpdate();
                            pst3.close();
                            pst3=null;
                            double productamount = Integer.parseInt(tfcashsalesqty.getText())*Integer.parseInt(tfcashsalescost.getText());
                            double gstamount = gst*productamount/100;
                            double netamount = productamount+gstamount;
                                  
                           
                            
                         
                            butsave_details.setEnabled(false);
                            butvalidate_product.setEnabled(false);
                            jcbproducts.setEnabled(false);
                           
                            

                        } catch (SQLException e6) {
                            JOptionPane.showMessageDialog(this, "Problems occured while adding, saving cash sales products record ");

                        }
                       
                    }
        }



    }
    public void itemStateChanged(ItemEvent ie)
    {
        if(ie.getSource()==jcbclient)
        {
            String clientitem = (String)jcbclient.getSelectedItem();
            String citem[] = clientitem.split("\\$");
            tfclientidno.setText(citem[0]);
            tfclientname.setText(citem[1]);
            tfcity.setText(citem[2]);
            tfcashsalesqty.requestFocus();



        }
         else if(ie.getSource()==jcbproducts)
        {
            String productitem = (String)jcbproducts.getSelectedItem();
            String pitem[] = productitem.split("\\$");
            tfproductidno.setText(pitem[0]);
            tfproductname.setText(pitem[1]);
            tfbrandname.setText(pitem[2]);
            gst = Double.parseDouble(pitem[3]);
            tfcashsalescost.setText(pitem[4]);
            tfcashsalesqty.requestFocus();



        }
    }
    public static void main(String[] args) 
    {
        Cash_Sales_DEF obj = new Cash_Sales_DEF ();
    }
}


