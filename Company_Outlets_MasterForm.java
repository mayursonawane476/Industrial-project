// Program for Company outlets master data manipulation form

import javax.swing.*;
import java.awt.Color;

import java.sql.*;

import java.awt.Font;
import java.awt.event.*;

public class Company_Outlets_MasterForm extends JFrame implements ActionListener 
{
    JLabel lbtitle, lboutletidno, lbfirmname, lbaddress, lbcity, lbperson, lbmobileno, lbemailid;
    JTextField tfoutletidno, tffirmname, tfaddress, tfcity, tfperson, tfmobileno, tfemailid;
    JButton butadd, butdelete, butmodify, butsave, butsearch, butclose, butfirst, butprevious, butnext, butlast;
    Connection con = null;
    Statement st = null;
    ResultSet rs = null;
    int autoid = 0;
    int count = 0;
    char check = 'X';

    Company_Outlets_MasterForm() {
        setSize(1300, 685);
        setLayout(null);
        setTitle("Company Outlet primary data retrival");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.PINK);
        Font f1 = new Font("Arial Black", Font.PLAIN, 32);
        Font f2 = new Font("Arial", Font.BOLD, 22);
        Font f3 = new Font("Times new Roman", Font.BOLD, 14);

        // Label
        lbtitle = new JLabel("COMPANY OUTLETS master data manipulation form");
        lboutletidno = new JLabel("Company Outlet's ID no.");
        lbfirmname = new JLabel("Company Outlet Firm name");
        lbaddress = new JLabel("Outlet Address");
        lbcity = new JLabel("Outlet City");
        lbperson = new JLabel("Contact person ");
        lbmobileno = new JLabel("Mobile number");
        lbemailid = new JLabel("Email ID");

        // textfield
        tfoutletidno = new JTextField();
        tffirmname = new JTextField();
        tfaddress = new JTextField();
        tfcity = new JTextField();
        tfperson = new JTextField();
        tfmobileno = new JTextField();
        tfemailid = new JTextField();

        butadd = new JButton("Add new Outlet");
        butdelete = new JButton("Delete record");
        butmodify = new JButton("Modify data");
        butsave = new JButton("Save data/record");
        butsearch = new JButton("Search Outlet");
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
        lboutletidno.setFont(f2);
        lbfirmname.setFont(f2);
        lbaddress.setFont(f2);
        lbcity.setFont(f2);
        lbperson.setFont(f2);
        lbmobileno.setFont(f2);
        lbemailid.setFont(f2);

        tfoutletidno.setFont(f3);
        tffirmname.setFont(f3);
        tfaddress.setFont(f3);
        tfcity.setFont(f3);
        tfperson.setFont(f3);
        tfmobileno.setFont(f3);
        tfemailid.setFont(f3);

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
        add(lboutletidno);
        add(lbfirmname);
        add(lbaddress);
        add(lbcity);
        add(lbperson);
        add(lbmobileno);
        add(lbemailid);

        add(tfoutletidno);
        add(tffirmname);
        add(tfaddress);
        add(tfcity);
        add(tfperson);
        add(tfmobileno);
        add(tfemailid);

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

        lbtitle.setBounds(200, 50, 990, 35);
        lboutletidno.setBounds(200, 180, 300, 25);
        tfoutletidno.setBounds(550, 180, 200, 25);
        lbfirmname.setBounds(200, 230, 300, 25);
        tffirmname.setBounds(550, 230, 500, 25);
        lbaddress.setBounds(200, 280, 300, 25);
        tfaddress.setBounds(550, 280,700, 25);
        lbcity.setBounds(200, 330, 300, 25);
        tfcity.setBounds(550, 330, 300, 25);
        lbperson.setBounds(200, 380, 300, 25);
        tfperson.setBounds(550, 380, 500, 25);
        lbmobileno.setBounds(200, 430, 300, 25);
        tfmobileno.setBounds(550, 430, 300, 25);
        lbemailid.setBounds(200, 480, 300, 25);
        tfemailid.setBounds(550, 480, 300, 25);
        


        butadd.setBounds(150, 550, 150, 30);
        butdelete.setBounds(350, 550, 150, 30);
        butmodify.setBounds(550, 550, 150, 30);
        butsave.setBounds(750, 550, 150, 30);
        butsearch.setBounds(950, 550, 150, 30);
        butfirst.setBounds(150, 600, 150, 30);
        butprevious.setBounds(350, 600, 150, 30);
        butnext.setBounds(550, 600, 150, 30);
        butlast.setBounds(750, 600, 150, 30);
        butclose.setBounds(950, 600, 150, 30);



        tfoutletidno.setEditable(false);
        tffirmname.setEditable(false);
        tfaddress.setEditable(false);
        tfcity.setEditable(false);
        tfperson.setEditable(false);
        tfmobileno.setEditable(false);
        tfemailid.setEditable(false);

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
        tffirmname.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tffirmname.getText().length() >= 30)
                            ke.consume();
                    }
                });

        tfaddress.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfaddress.getText().length() >= 75)
                            ke.consume();
                    }
                });
        tfcity.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfcity.getText().length() >= 15)
                            ke.consume();
                    }
                });
        tfperson.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfperson.getText().length() >=25)
                            ke.consume();
                        
                    }
                });
        tfmobileno.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfmobileno.getText().length() >= 10)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });
        tfemailid.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfemailid.getText().length() >= 25)
                            ke.consume();
                        
                    }
                });

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE",
                    "system",
                    "siddharth31");
            //JOptionPane.showMessageDialog(this, "java oracle connection made sucessfully");

            Statement st2 = con.createStatement();
            ResultSet rs2 = st2.executeQuery("select count(*) from company_outlets_master");
            rs2.next();
            count = rs2.getInt(1);
            rs2.close();
            rs2 = null;
            st2.close();
            st2 = null;
            st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs = st.executeQuery("select * from company_outlets_master order by company_outlet_idno");
            if (count > 0) {

                rs.first();
                show_record();
            }
        } catch (SQLException e1) {
            JOptionPane.showMessageDialog(this, "Problems occured while java oracle connection");
        } catch (ClassNotFoundException e2) {
            JOptionPane.showMessageDialog(this, "Problems occured while register the drivers");

        } catch (Exception e) {
            e.printStackTrace();
        }
        buttons_enable_disable();
        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == butadd) {
            tfoutletidno.setEditable(true);
            tffirmname.setEditable(true);
            tfaddress.setEditable(true);
            tfcity.setEditable(true);
            tfperson.setEditable(true);
            tfmobileno.setEditable(true);
            tfemailid.setEditable(true);

            tfoutletidno.setText("");
            tffirmname.setText("");
            tfaddress.setText("");
            tfcity.setText("");
            tfperson.setText("");
            tfmobileno.setText("");
            tfemailid.setText("");

            try {
                if (count > 0) {
                    rs.last();
                    autoid = rs.getInt(1);
                }
            } catch (SQLException e3) {
                JOptionPane.showMessageDialog(this, "Problems occured while generarting auto code");
            }

            tfoutletidno.setText(String.valueOf(autoid + 1));
            tfoutletidno.setEditable(false);
            tffirmname.requestFocus();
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
            tfoutletidno.setEditable(false);
            tffirmname.setEditable(true);
            tfaddress.setEditable(true);
            tfcity.setEditable(true);
            tfperson.setEditable(true);
            tfmobileno.setEditable(true);
            tfemailid.setEditable(true);
            tffirmname.requestFocus();
            check = 'M';
            butsave.setEnabled(true);

        } else if (ae.getSource() == butsave) 
            {
            if (check == 'A' || check == 'M') {

                if (tffirmname.getText().length() == 0) {
                    tffirmname.requestFocus();
                    JOptionPane.showMessageDialog(this, "Company Outlet firm name is empty, please enter Company Outlet firm name ");
                } else if (tfaddress.getText().length() == 0) {
                    tfaddress.requestFocus();
                    JOptionPane.showMessageDialog(this, "Outlet address is empty, please enter the Address ");
                } else if (tfcity.getText().length() == 0) {
                    tfcity.requestFocus();
                    JOptionPane.showMessageDialog(this,"Outlet city is empty, please enter the City");
                } else if (tfperson.getText().length() == 0) {
                    tfperson.requestFocus();
                    JOptionPane.showMessageDialog(this,"Contact person is empty, please enter the Contact person");
                } else if (tfmobileno.getText().length() == 0) {
                    tfmobileno.requestFocus();
                    JOptionPane.showMessageDialog(this, "Mobile number is empty, please enter Mobile number");
                } else if (tfemailid.getText().length() == 0) {
                    tfemailid.requestFocus();
                    JOptionPane.showMessageDialog(this, "Email ID is empty, please enter Eamil Id");
                }
                else {
                    if (check == 'A') {
                        try {
                            PreparedStatement pst = con
                                    .prepareStatement("insert into company_outlets_master values(?,?,?,?,?,?,?)");
                            pst.setInt(1, Integer.parseInt(tfoutletidno.getText()));
                            pst.setString(2, tffirmname.getText());
                            pst.setString(3, tfaddress.getText());
                            pst.setString(4, tfcity.getText());
                            pst.setString(5, tfperson.getText());
                            pst.setLong(6, Long.parseLong(tfmobileno.getText()));
                            pst.setString(7, tfemailid.getText());
                            pst.executeUpdate();

                            PreparedStatement pst4 = con
                                    .prepareStatement("insert into outlets_ledger values(?,?)");
                            pst4.setInt(1, Integer.parseInt(tfoutletidno.getText()));
                            pst4.setInt(2,0);
                            pst4.executeUpdate();

                            JOptionPane.showMessageDialog(this, "Company Outlet's record is added/saved successfully");
                            pst.close();
                            pst = null;
                            count++;
                            rs = st.executeQuery("Select * from company_outlets_master order by company_outlet_idno");
                            rs.last();
                            butsave.setEnabled(false);
                            check = 'X';
                            buttons_enable_disable();

                        } catch (SQLException e4) {
                            JOptionPane.showMessageDialog(this, "Problems occured while inserting record ");
                        }
                    } else if (check == 'M') {
                        try {
                            PreparedStatement pst2 = con.prepareStatement("update company_outlets_master set company_outlet_firmname=?, address=?, city=?, contact_person=?, person_mobileno=?, person_emailid=? where company_outlet_idno=?");
                            pst2.setString(1, tffirmname.getText());
                            pst2.setString(2, tfaddress.getText());
                            pst2.setString(3, tfcity.getText());
                            pst2.setString(4,tfperson.getText());
                            pst2.setLong(5, Long.parseLong(tfmobileno.getText()));
                            pst2.setString(6,tfemailid.getText());
                            pst2.setInt(7, Integer.parseInt(tfoutletidno.getText()));

                            pst2.executeUpdate();
                            JOptionPane.showMessageDialog(this,"Company outlet's record is modified successfully");
                            pst2.close();
                            pst2 = null;

                            rs = st.executeQuery("Select * from company_outlets_master order by company_outlet_idno");
                            butsave.setEnabled(false);
                            check = 'X';
                            buttons_enable_disable();

                        } catch (SQLException e11) {
                            JOptionPane.showMessageDialog(this, "Problems occured while modifying the record ");
                        }

                    }
                    tffirmname.setEditable(false);
                    tfaddress.setEditable(false);
                    tfcity.setEditable(false);
                    tfperson.setEditable(false);
                    tfmobileno.setEditable(false);
                    tfemailid.setEditable(false);

                }
            } 
              else if (check == 'D') {

                try {
                    PreparedStatement pst3 = con
                            .prepareStatement("delete from company_outlets_master  where company_outlet_idno=?");
                    pst3.setInt(1, Integer.parseInt(tfoutletidno.getText()));

                    pst3.executeUpdate();
                    JOptionPane.showMessageDialog(this, "Company outlet's record is deleted successfully");
                    pst3.close();
                    pst3 = null;
                    count--;
                    rs = st.executeQuery("Select * from company_outlets_master order by company_outlet_idno");
                    if (count == 0) {
                        tfoutletidno.setText("");
                        tffirmname.setText("");
                        tfaddress.setText("");
                        tfcity.setText("");
                        tfperson.setText("");
                        tfmobileno.setText("");
                        tfemailid.setText("");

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
            String oid = JOptionPane.showInputDialog(this,
                    "Enter Company Outlet's it ID number, whose record you want to search ");
            int chk = 0;
            try {
                rs.beforeFirst();
                while (rs.next()) {
                    if (rs.getInt(1) == Integer.parseInt(oid)) {
                        chk = 1;
                        break;
                    }
                }
                if (chk == 1) {
                    show_record();
                    JOptionPane.showMessageDialog(this, "Entered Company Outlet's record is found and shown on screen");

                } else {
                    rs.last();
                    show_record();
                    JOptionPane.showMessageDialog(this, "Invalid Company Outlet ID number, such record not found");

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
            String vaddress = rs.getString(3);
            String vcity = rs.getString(4);
            String vperson = rs.getString(5);
            Long vmobileno = rs.getLong(6);
            String vemailid = rs.getString(7);

    

            tfoutletidno.setText(String.valueOf(vid));
            tffirmname.setText(vname);
            tfaddress.setText(vaddress);
            tfcity.setText(vcity);
            tfperson.setText(vperson);
            tfmobileno.setText(String.valueOf(vmobileno));
            tfemailid.setText(vemailid);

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
        Company_Outlets_MasterForm obj = new Company_Outlets_MasterForm();
    }
}