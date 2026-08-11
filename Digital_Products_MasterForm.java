// Program for digital products master data manipulation form

import javax.swing.*;
import java.awt.Color;

import java.sql.*;

import java.awt.Font;
import java.awt.event.*;

public class Digital_Products_MasterForm extends JFrame implements ActionListener 
{
    JLabel lbtitle, lbproductidno, lbproductname, lbbrandname, lbmodel, lbstdcost, lbgst, lbtechconfig, lbproductsize,lbaddinfo;
    JTextField tfproductidno, tfproductname, tfbrandname, tfmodel, tfstdcost, tfgst, tftechconfig, tfproductsize,tfaddinfo;
    JButton butadd, butdelete, butmodify, butsave, butsearch, butclose, butfirst, butprevious, butnext, butlast;
    Connection con = null;
    Statement st = null;
    ResultSet rs = null;
    int autoid = 0;
    int count = 0;
    char check = 'X';

    Digital_Products_MasterForm() {
        setSize(1300, 685);
        setLayout(null);
        setTitle("Digital products primary data retrival");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.PINK);
        Font f1 = new Font("Arial Black", Font.PLAIN, 32);
        Font f2 = new Font("Arial", Font.BOLD, 22);
        Font f3 = new Font("Times new Roman", Font.BOLD, 14);

        // Label
        lbtitle = new JLabel("DIGITAL PRODUCTS master data manipulation form");
        lbproductidno = new JLabel("Digital Product's ID no.");
        lbproductname = new JLabel("Digital Product name");
        lbbrandname = new JLabel("Brand name");
        lbmodel = new JLabel("Model no/name");
        lbstdcost = new JLabel("Standard cost");
        lbgst = new JLabel("GST in %");
        lbtechconfig = new JLabel("Technical Configuration");
        lbproductsize = new JLabel("Product size/capacity");
        lbaddinfo= new JLabel("Additional information");

        // textfield
        tfproductidno = new JTextField();
        tfproductname = new JTextField();
        tfbrandname = new JTextField();
        tfmodel = new JTextField();
        tfstdcost = new JTextField();
        tfgst = new JTextField();

        tftechconfig = new JTextField();
        tfproductsize = new JTextField();
        tfaddinfo = new JTextField();

        butadd = new JButton("Add new Product");
        butdelete = new JButton("Delete record");
        butmodify = new JButton("Modify data");
        butsave = new JButton("Save data/record");
        butsearch = new JButton("Search Product");
        butfirst = new JButton("First record");
        butprevious = new JButton("Previous record");
        butnext = new JButton("Next record");
        butlast = new JButton("Last record");
        butclose = new JButton("Close the Form");

        butadd.addActionListener(this);
        butdelete.addActionListener(this);
        butmodify.addActionListener(this);
        butsave.addActionListener(this);
        butsearch.addActionListener(this);
        butclose.addActionListener(this);
        butfirst.addActionListener(this);
        butprevious.addActionListener(this);
        butnext.addActionListener(this);
        butlast.addActionListener(this);

        lbtitle.setFont(f1);
        lbproductidno.setFont(f2);
        lbproductname.setFont(f2);
        lbbrandname.setFont(f2);
        lbmodel.setFont(f2);
        lbstdcost.setFont(f2);
        lbgst.setFont(f2);

        lbtechconfig.setFont(f2);
        lbproductsize.setFont(f2);
        lbaddinfo.setFont(f2);

        tfproductidno.setFont(f3);
        tfproductname.setFont(f3);
        tfbrandname.setFont(f3);
        tfmodel.setFont(f3);
        tfstdcost.setFont(f3);
        tfgst.setFont(f3);
        tftechconfig.setFont(f3);
        tfproductsize.setFont(f3);
        tfaddinfo.setFont(f3);

        butadd.setFont(f3);
        butdelete.setFont(f3);
        butmodify.setFont(f3);
        butsave.setFont(f3);
        butsearch.setFont(f3);
        butclose.setFont(f3);
        butfirst.setFont(f3);
        butprevious.setFont(f3);
        butnext.setFont(f3);
        butlast.setFont(f3);

        add(lbtitle);
        add(lbproductidno);
        add(lbproductname);
        add(lbbrandname);
        add(lbmodel);
        add(lbstdcost);
        add(lbgst);
        add(lbtechconfig);
        add(lbproductsize);
        add(lbaddinfo);

        add(tfproductidno);
        add(tfproductname);
        add(tfbrandname);
        add(tfmodel);
        add(tfstdcost);
        add(tfgst);
        add(tftechconfig);
        add(tfproductsize);
        add(tfaddinfo);

        add(butadd);
        add(butdelete);
        add(butmodify);
        add(butsave);
        add(butsearch);
        add(butfirst);
        add(butprevious);
        add(butnext);
        add(butlast);
        add(butclose);

        lbtitle.setBounds(200, 45, 990, 35);
        lbproductidno.setBounds(200, 150, 300, 25);
        tfproductidno.setBounds(550, 150, 200, 25);
        lbproductname.setBounds(200, 200, 300, 25);
        tfproductname.setBounds(550, 200, 600, 25);
        lbbrandname.setBounds(200, 250, 300, 25);
        tfbrandname.setBounds(550, 250, 600, 25);
        lbmodel.setBounds(200, 300, 300, 25);
        tfmodel.setBounds(550, 300, 600, 25);
        lbstdcost.setBounds(200, 350, 300, 25);

        tfstdcost.setBounds(550, 350, 200, 25);

        lbgst.setBounds(800, 350, 140, 25);
        tfgst.setBounds(950, 350, 200, 25);
        lbtechconfig.setBounds(200, 400, 300, 25);
        tftechconfig.setBounds(550, 400, 600, 25);
        lbproductsize.setBounds(200, 450, 300, 25);
        tfproductsize.setBounds(550, 450, 600, 25);
        lbaddinfo.setBounds(200, 500, 300, 25);
        tfaddinfo.setBounds(550, 500,600, 25);


        butadd.setBounds(150, 570, 150, 30);
        butdelete.setBounds(350, 570, 150, 30);
        butmodify.setBounds(550, 570, 150, 30);
        butsave.setBounds(750, 570, 150, 30);
        butsearch.setBounds(950, 570, 150, 30);
        butfirst.setBounds(150, 620, 150, 30);
        butprevious.setBounds(350, 620, 150, 30);
        butnext.setBounds(550, 620, 150, 30);
        butlast.setBounds(750, 620, 150, 30);
        butclose.setBounds(950, 620, 150, 30);



        tfproductidno.setEditable(false);
        tfproductname.setEditable(false);
        tfbrandname.setEditable(false);
        tfmodel.setEditable(false);
        tfstdcost.setEditable(false);
        tfgst.setEditable(false);
        tftechconfig.setEditable(false);
        tfproductsize.setEditable(false);
        tfaddinfo.setEditable(false);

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
        tfproductname.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfproductname.getText().length() >= 30)
                            ke.consume();
                    }
                });

        tfbrandname.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfbrandname.getText().length() >= 25)
                            ke.consume();
                    }
                });
        tfmodel.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfmodel.getText().length() >= 30)
                            ke.consume();
                    }
                });
        tfstdcost.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfstdcost.getText().length() >=6)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });

                tfgst.addKeyListener(
                    new KeyAdapter() {
                        public void keyTyped(KeyEvent ke) {
                            if (tfgst.getText().length() >=5)
                                ke.consume();
                            if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9' || ke.getKeyChar() == '.')
                                return;
                            else
                                ke.consume();
                        }
                    });


        tftechconfig.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tftechconfig.getText().length() >= 30)
                            ke.consume();
                    }
                });
        tfproductsize.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfproductsize.getText().length() >= 25)
                            ke.consume();
                        
                    }
                });

      tfaddinfo.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfaddinfo.getText().length() >= 30)
                            ke.consume();
                        
                    }
                });



        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521/XE",
                    "system",
                    "siddharth31");
            //JOptionPane.showMessageDialog(this, "java oracle connection made sucessfully");

            Statement st2 = con.createStatement();
            ResultSet rs2 = st2.executeQuery("select count(*) from digital_products_master");
            rs2.next();
            count = rs2.getInt(1);
            rs2.close();
            rs2 = null;
            st2.close();
            st2 = null;
            st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs = st.executeQuery("select * from digital_products_master order by digital_product_idno");
            if (count > 0) {

                rs.first();
                show_record();
            }
        } catch (SQLException e1) {
            JOptionPane.showMessageDialog(this, "Problems occured while java oracle connection");
            // JOptionPane.showMessageDialog(this, "SQL Error: " + e1.getMessage());
        } catch (ClassNotFoundException e2) {
            JOptionPane.showMessageDialog(this, "Problems occured while register the drivers");

        }
        buttons_enable_disable();
        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == butadd) {
            tfproductidno.setEditable(true);
            tfproductname.setEditable(true);
            tfbrandname.setEditable(true);
            tfmodel.setEditable(true);
            tfstdcost.setEditable(true);
            tfgst.setEditable(true);
            tftechconfig.setEditable(true);
            tfproductsize.setEditable(true);
            tfaddinfo.setEditable(true);

            tfproductidno.setText("");
            tfproductname.setText("");
            tfbrandname.setText("");
            tfmodel.setText("");
            tfstdcost.setText("");
            tfgst.setText("");
            tftechconfig.setText("");
            tfproductsize.setText("");
            tfaddinfo.setText("");

            try {
                if (count > 0) {
                    rs.last();
                    autoid = rs.getInt(1);
                }
            } catch (SQLException e3) {
                JOptionPane.showMessageDialog(this, "Problems occured while generarting auto code");
            }

            tfproductidno.setText(String.valueOf(autoid + 1));
            tfproductidno.setEditable(false);
            tfproductname.requestFocus();
            butsave.setEnabled(true);

            check = 'A';
        } else if (ae.getSource() == butdelete) {
            int ans;
            ans = JOptionPane.showConfirmDialog(this, "Are you sure to delete this record ?", "ConfirmationWindow",
                    JOptionPane.YES_NO_OPTION);
            if (ans == JOptionPane.YES_OPTION) {
                check = 'D';
                butsave.setEnabled(true);
                JOptionPane.showMessageDialog(this, "To delete this record permanently click on SAVE button");

            }

        } else if (ae.getSource() == butmodify) {
            tfproductidno.setEditable(false);
            tfproductname.setEditable(true);
            tfbrandname.setEditable(true);
            tfmodel.setEditable(true);
            tfstdcost.setEditable(true);
            tfgst.setEditable(true);
            tftechconfig.setEditable(true);
            tfproductsize.setEditable(true);
            tfaddinfo.setEditable(true);
            tfproductname.requestFocus();
            check = 'M';
            butsave.setEnabled(true);

        } else if (ae.getSource() == butsave) 
            {
            if (check == 'A' || check == 'M') {

                if (tfproductname.getText().length() == 0) {
                    tfproductname.requestFocus();
                    JOptionPane.showMessageDialog(this, "Digital product name is empty, please enter digital product name ");
                } else if (tfbrandname.getText().length() == 0) {
                    tfbrandname.requestFocus();
                    JOptionPane.showMessageDialog(this, "Product's brand name is empty, please enter brandname ");
                } else if (tfmodel.getText().length() == 0) {
                    tfmodel.requestFocus();
                    JOptionPane.showMessageDialog(this,"Product's model no/name is empty, please enter model no/name");
                } else if (tfstdcost.getText().length() == 0) {
                    tfstdcost.requestFocus();
                    JOptionPane.showMessageDialog(this,"Product's standard cost is empty, please enter cost");
                } 
                else if (tfgst.getText().length() == 0) {
                    tfgst.requestFocus();
                    JOptionPane.showMessageDialog(this,"Product's GST is empty, please enter GST in %");
                } 
                else if (tftechconfig.getText().length() == 0) {
                    tftechconfig.requestFocus();
                    JOptionPane.showMessageDialog(this, "Product's technical configuration is empty, please enter technical configuration");
                } else if (tfproductsize.getText().length() == 0) {
                    tfproductsize.requestFocus();
                    JOptionPane.showMessageDialog(this, "Product's size/capacity is empty, please enter product's size/capacity");
                }else if (tfaddinfo.getText().length() == 0) {
                    tfaddinfo.requestFocus();
                    JOptionPane.showMessageDialog(this, "Product's additional information is empty, please enter additional information");
                }  
                else {
                    if (check == 'A') {
                        try {
                            PreparedStatement pst = con
                                    .prepareStatement("insert into digital_products_master values(?,?,?,?,?,?,?,?,?)");
                            pst.setInt(1, Integer.parseInt(tfproductidno.getText()));
                            pst.setString(2, tfproductname.getText());
                            pst.setString(3, tfbrandname.getText());
                            pst.setString(4, tfmodel.getText());
                            pst.setInt(5, Integer.parseInt(tfstdcost.getText()));
                            pst.setDouble(6, Double.parseDouble(tfgst.getText()));
                            pst.setString(7, tftechconfig.getText());
                            pst.setString(8, tfproductsize.getText());
                            pst.setString(9, tfaddinfo.getText());
                            pst.executeUpdate();

                            PreparedStatement pst4 = con
                                    .prepareStatement("insert into products_current_stock values(?,?)");
                            pst4.setInt(1, Integer.parseInt(tfproductidno.getText()));
                            pst4.setInt(2,0);
                            pst4.executeUpdate();

                            JOptionPane.showMessageDialog(this, "Digital product's record is added/ saved successfully");
                            pst.close();
                            pst = null;
                            count++;
                            rs = st.executeQuery("Select * from digital_products_master order by digital_product_idno");
                            rs.last();
                            butsave.setEnabled(false);
                            check = 'X';
                            buttons_enable_disable();

                        } catch (SQLException e4) {
                            JOptionPane.showMessageDialog(this, "Problems occured while inserting record ");
                        }
                    } else if (check == 'M') {
                        try {
                            PreparedStatement pst2 = con.prepareStatement("update digital_products_master set product_name=?, brand_name=?, model_no_name=?, standard_cost=?, gst_in_per=? ,technical_config=?, product_size=?, additional_info=? where digital_product_idno=?");
                            pst2.setString(1, tfproductname.getText());
                            pst2.setString(2, tfbrandname.getText());
                            pst2.setString(3, tfmodel.getText());
                            pst2.setInt(4,Integer.parseInt(tfstdcost.getText()));
                            pst2.setDouble(5,Double.parseDouble(tfgst.getText()));
                            pst2.setString(6, tftechconfig.getText());
                            pst2.setString(7,tfproductsize.getText());
                            pst2.setString(8,tfaddinfo.getText());
                            pst2.setInt(9, Integer.parseInt(tfproductidno.getText()));

                            pst2.executeUpdate();
                            JOptionPane.showMessageDialog(this,"Digital product's record is modified successfully");
                            pst2.close();
                            pst2 = null;

                            rs = st.executeQuery("Select * from digital_products_master order by digital_product_idno");
                            butsave.setEnabled(false);
                            check = 'X';
                            buttons_enable_disable();

                        } catch (SQLException e11) {
                            JOptionPane.showMessageDialog(this, "Problems occured while modifying the record ");
                        }

                    }
                    tfproductname.setEditable(false);
                    tfbrandname.setEditable(false);
                    tfmodel.setEditable(false);
                    tfstdcost.setEditable(false);
                    tfgst.setEditable(false);
                    tftechconfig.setEditable(false);
                    tfproductsize.setEditable(false);
                    tfaddinfo.setEditable(false);

                }
            } 
              else if (check == 'D') {

                try {
                    PreparedStatement pst3 = con
                            .prepareStatement("delete from digital_products_master  where digital_product_idno=?");
                    pst3.setInt(1, Integer.parseInt(tfproductidno.getText()));

                    pst3.executeUpdate();
                    JOptionPane.showMessageDialog(this, "Digital product's record is deleted successfully");
                    pst3.close();
                    pst3 = null;
                    count--;
                    rs = st.executeQuery("Select * from digital_products_master order by digital_product_idno");
                    if (count == 0) {
                        tfproductidno.setText("");
                        tfproductname.setText("");
                        tfbrandname.setText("");
                        tfmodel.setText("");
                        tfstdcost.setText("");
                        tfgst.setText("");
                        tftechconfig.setText("");
                        tfproductsize.setText("");
                        tfaddinfo.setText("");

                    }

                    else {

                        rs.first();
                        show_record();
                    }

                    check = 'X';
                    buttons_enable_disable();

                } catch (SQLException e12) {
                    JOptionPane.showMessageDialog(this, "Problems occured while deleting the record ");
                }
                
            }

        } else if (ae.getSource() == butsearch) {
            String pid = JOptionPane.showInputDialog(this,
                    "Enter  Digital product's it ID number, whose record you want to search ");
            int chk = 0;
            try {
                rs.beforeFirst();
                while (rs.next()) {
                    if (rs.getInt(1) == Integer.parseInt(pid)) {
                        chk = 1;
                        break;
                    }
                }
                if (chk == 1) {
                    show_record();
                    JOptionPane.showMessageDialog(this, "Entered Digital Product's record is found and shown on screen");

                } else {
                    rs.last();
                    show_record();
                    JOptionPane.showMessageDialog(this, "Invalid Digital product's ID number, such record not found");

                }

            } catch (SQLException e13) {
                JOptionPane.showMessageDialog(this, "Problems occured while Searching the record");
            }
            buttons_enable_disable();
        } else if (ae.getSource() == butfirst) {
            try {
                if (count > 0) {
                    rs.first();
                    show_record();

                }

            } catch (SQLException e6) {
                JOptionPane.showMessageDialog(this, "Problems occured while showing first record ");
            }
            buttons_enable_disable();

        } else if (ae.getSource() == butprevious) {

            try {
                if (!rs.isFirst()) {
                    rs.previous();
                    show_record();

                }

            } catch (SQLException e7) {
                JOptionPane.showMessageDialog(this, "Problems occured while showing previous record ");
            }
            buttons_enable_disable();

        } else if (ae.getSource() == butnext) {

            try {
                if (!rs.isLast()) {
                    rs.next();
                    show_record();

                }

            } catch (SQLException e8) {
                JOptionPane.showMessageDialog(this, "Problems occured while showing next record ");
            }
            buttons_enable_disable();

        } else if (ae.getSource() == butlast) {

            try {
                if (count > 0) {
                    rs.last();
                    show_record();

                }

            } catch (SQLException e9) {
                JOptionPane.showMessageDialog(this, "Problems occured while showing last record ");
            }
            buttons_enable_disable();

        } else if (ae.getSource() == butclose) {
            try {
                rs.close();
                rs = null;
                st.close();
                st = null;
                con.close();
                con = null;

            } catch (SQLException e5) {
                JOptionPane.showMessageDialog(this, "Problems occured while closing the form ");
            }
            dispose();
        }

    }

    void show_record() {
        try {
            int vid = rs.getInt(1);
            String vname = rs.getString(2);
            String vbrandname = rs.getString(3);
            String vmodel = rs.getString(4);
            int vstdcost = rs.getInt(5);
            double vgst = rs.getDouble(6);
            
            String vtech = rs.getString(7);
            String vsize = rs.getString(8);
            String vinfo = rs.getString(9);

    

            tfproductidno.setText(String.valueOf(vid));
            tfproductname.setText(vname);
            tfbrandname.setText(vbrandname);
            tfmodel.setText(vmodel);
            tfstdcost.setText(String.valueOf(vstdcost));
            tfgst.setText(String.valueOf(vgst));

            tftechconfig.setText(vtech);
            tfproductsize.setText(vsize);
            tfaddinfo.setText(vinfo);

        } catch (SQLException e4) {
            JOptionPane.showMessageDialog(this, "Problems occured while showing the record ");
        }
    }

    void buttons_enable_disable() {
        try {
            if (count == 0) {
                butadd.setEnabled(true);
                butdelete.setEnabled(false);
                butmodify.setEnabled(false);

                butsave.setEnabled(false);
                butsearch.setEnabled(false);

                butfirst.setEnabled(false);
                butprevious.setEnabled(false);

                butnext.setEnabled(false);
                butlast.setEnabled(false);

                butclose.setEnabled(true);

            } else if (count == 1) {

                butadd.setEnabled(true);
                butdelete.setEnabled(true);
                butmodify.setEnabled(true);

                butsave.setEnabled(false);
                butsearch.setEnabled(false);

                butfirst.setEnabled(false);
                butprevious.setEnabled(false);

                butnext.setEnabled(false);
                butlast.setEnabled(false);

                butclose.setEnabled(true);

            } else {
                butadd.setEnabled(true);
                butdelete.setEnabled(true);
                butmodify.setEnabled(true);

                butsave.setEnabled(false);
                butsearch.setEnabled(true);
                if (rs.isFirst()) {

                    butfirst.setEnabled(false);
                    butprevious.setEnabled(false);

                    butnext.setEnabled(true);
                    butlast.setEnabled(true);
                } else if (rs.isLast()) {
                    butfirst.setEnabled(true);
                    butprevious.setEnabled(true);

                    butnext.setEnabled(false);
                    butlast.setEnabled(false);

                } else {
                    butfirst.setEnabled(true);
                    butprevious.setEnabled(true);

                    butnext.setEnabled(true);
                    butlast.setEnabled(true);

                }

                butclose.setEnabled(true);

            }
        } catch (SQLException e10) {
            JOptionPane.showMessageDialog(this, "Problems occured while buttons eanbled disabled");

        }

    }

    public static void main(String[] args) {
        Digital_Products_MasterForm obj = new Digital_Products_MasterForm();
    }
}