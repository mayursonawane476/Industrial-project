// Program for Clients products master data manipulation form

import javax.swing.*;
import java.awt.Color;
import java.sql.*;

import java.awt.Font;
import java.awt.event.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Clients_MasterForm extends JFrame implements ActionListener 
{
    JLabel lbtitle, lbclientidno, lbclientname, lbaddress, lbcity, lbgender, lbbirthdate, lbmobileno,lbemailid;
    JTextField tfclientidno, tfclientname, tfaddress, tfcity, tfbirthdate, tfmobileno,tfemailid;
    ButtonGroup bggender;
    JRadioButton rbmale,rbfemale;
    JButton butadd, butdelete, butmodify, butsave, butsearch, butclose, butfirst, butprevious, butnext, butlast;
    Connection con = null;
    Statement st = null;
    ResultSet rs = null;
    int autoid = 0;
    int count = 0;
    char check = 'X';

    Clients_MasterForm() {
        setSize(1300, 685);
        setLayout(null);
        setTitle("Clients primary data retrival");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.PINK);
        Font f1 = new Font("Arial Black", Font.PLAIN, 32);
        Font f2 = new Font("Arial", Font.BOLD, 22);
        Font f3 = new Font("Times new Roman", Font.BOLD, 14);

        // Label
        lbtitle = new JLabel("ORDINARY CLIENTS master data manipulation form");
        lbclientidno = new JLabel("Client's ID no.");
        lbclientname = new JLabel("Client's name");
        lbaddress = new JLabel("Address");
        lbcity = new JLabel("City");
        lbgender = new JLabel("Gender");
        lbbirthdate = new JLabel("Birth date");
        lbmobileno = new JLabel("Mobile number");
        lbemailid= new JLabel("Email ID");

        // textfield
        tfclientidno = new JTextField();
        tfclientname = new JTextField();
        tfaddress = new JTextField();
        tfcity = new JTextField();

        bggender=new ButtonGroup();
        rbmale=new JRadioButton("Male");
        rbfemale=new JRadioButton("Female");
        bggender.add(rbmale);
        bggender.add(rbfemale);

        tfbirthdate = new JTextField();
        tfmobileno = new JTextField();
        tfemailid = new JTextField();

        butadd = new JButton("Add new Client");
        butdelete = new JButton("Delete record");
        butmodify = new JButton("Modify data");
        butsave = new JButton("Save data/record");
        butsearch = new JButton("Search Client");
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
        lbclientidno.setFont(f2);
        lbclientname.setFont(f2);
        lbaddress.setFont(f2);
        lbcity.setFont(f2);
        lbgender.setFont(f2);
        lbbirthdate.setFont(f2);
        lbmobileno.setFont(f2);
        lbemailid.setFont(f2);

        tfclientidno.setFont(f3);
        tfclientname.setFont(f3);
        tfaddress.setFont(f3);
        tfcity.setFont(f3);
        rbmale.setFont(f3);
        rbfemale.setFont(f3);
        tfbirthdate.setFont(f3);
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
        add(lbclientidno);
        add(lbclientname);
        add(lbaddress);
        add(lbcity);
        add(lbgender);
        add(lbbirthdate);
        add(lbmobileno);
        add(lbemailid);

        add(tfclientidno);
        add(tfclientname);
        add(tfaddress);
        add(tfcity);
        add(rbmale);
        add(rbfemale);
        add(tfbirthdate);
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

        lbtitle.setBounds(200, 45, 990, 35);
        lbclientidno.setBounds(200, 150, 300, 25);
        tfclientidno.setBounds(550, 150, 200, 25);
        lbclientname.setBounds(200, 200, 300, 25);
        tfclientname.setBounds(550, 200, 500, 25);
        lbaddress.setBounds(200, 250, 300, 25);
        tfaddress.setBounds(550, 250, 700, 25);
        lbcity.setBounds(200, 300, 300, 25);
        tfcity.setBounds(550, 300, 300, 25);
        lbgender.setBounds(200, 350, 300, 25);
        rbmale.setBounds(550, 350, 150, 25);
        rbfemale.setBounds(750, 350, 150, 25);
        lbbirthdate.setBounds(200, 400, 300, 25);
        tfbirthdate.setBounds(550, 400, 300, 25);
        lbmobileno.setBounds(200, 450, 300, 25);
        tfmobileno.setBounds(550, 450, 300, 25);
        lbemailid.setBounds(200, 500, 300, 25);
        tfemailid.setBounds(550, 500,500, 25);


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



        tfclientidno.setEditable(false);
        tfclientname.setEditable(false);
        tfaddress.setEditable(false);
        tfcity.setEditable(false);
        rbmale.setEnabled(false);
        rbfemale.setEnabled(false);
        tfbirthdate.setEditable(false);
        tfmobileno.setEditable(false);
        tfemailid.setEditable(false);

        tfclientidno.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfclientidno.getText().length() >= 3)
                            ke.consume();
                        if (ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9')
                            return;
                        else
                            ke.consume();
                    }
                });
        tfclientname.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfclientname.getText().length() >= 30)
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
        

        tfbirthdate.addKeyListener(
                new KeyAdapter() {
                    public void keyTyped(KeyEvent ke) {
                        if (tfbirthdate.getText().length() >= 10)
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
            ResultSet rs2 = st2.executeQuery("select count(*) from ordinary_clients_master");
            rs2.next();
            count = rs2.getInt(1);
            rs2.close();
            rs2 = null;
            st2.close();
            st2 = null;
            st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs = st.executeQuery("select * from ordinary_clients_master order by client_idno");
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
            tfclientidno.setEditable(true);
            tfclientname.setEditable(true);
            tfaddress.setEditable(true);
            tfcity.setEditable(true);
            rbmale.setEnabled(true);
            rbfemale.setEnabled(true);
            tfbirthdate.setEditable(true);
            tfmobileno.setEditable(true);
            tfemailid.setEditable(true);

            tfclientidno.setText("");
            tfclientname.setText("");
            tfaddress.setText("");
            tfcity.setText("");
            bggender.clearSelection();
            tfbirthdate.setText("");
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

            tfclientidno.setText(String.valueOf(autoid + 1));
            tfclientidno.setEditable(false);

            Date dt=new Date();
            SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
            String currentdate=sdf.format(dt);
            tfbirthdate.setText(currentdate);

            tfclientname.requestFocus();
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
            tfclientidno.setEditable(false);
            tfclientname.setEditable(true);
            tfaddress.setEditable(true);
            tfcity.setEditable(true);
            rbmale.setEnabled(true);
            rbfemale.setEnabled(true);
            tfbirthdate.setEditable(true);
            tfmobileno.setEditable(true);
            tfemailid.setEditable(true);
            tfclientname.requestFocus();
            check = 'M';
            butsave.setEnabled(true);

        } else if (ae.getSource() == butsave) 
            {
            if (check == 'A' || check == 'M') {

                if (tfclientname.getText().length() == 0) {
                    tfclientname.requestFocus();
                    JOptionPane.showMessageDialog(this, "Client's name is empty, please enter client name ");
                } else if (tfaddress.getText().length() == 0) {
                    tfaddress.requestFocus();
                    JOptionPane.showMessageDialog(this, "Client's address is empty, please enter address ");
                } else if (tfcity.getText().length() == 0) {
                    tfcity.requestFocus();
                    JOptionPane.showMessageDialog(this,"Client's city name is empty, please enter city name");
                } else if (rbmale.isSelected()==false && rbfemale.isSelected()==false ) {
                    
                    JOptionPane.showMessageDialog(this,"You did not select any radio button for Client's gender , please select either Male or Female ");
                } else if (tfbirthdate.getText().length() == 0) {
                    tfbirthdate.requestFocus();
                    JOptionPane.showMessageDialog(this, "Client's birth date is empty, please enter birth date");
                } else if (tfmobileno.getText().length() == 0) {
                    tfmobileno.requestFocus();
                    JOptionPane.showMessageDialog(this, "Client's mobile number is empty, please enter mobile number");
                }else if (tfemailid.getText().length() == 0) {
                    tfemailid.requestFocus();
                    JOptionPane.showMessageDialog(this, "Client's eamil ID is empty, please enter email ID");
                }  
                else {
                    if (check == 'A') {
                        try {
                            PreparedStatement pst = con
                                    .prepareStatement("insert into ordinary_clients_master values(?,?,?,?,?,?,?,?)");
                            pst.setInt(1, Integer.parseInt(tfclientidno.getText()));
                            pst.setString(2, tfclientname.getText());
                            pst.setString(3, tfaddress.getText());
                            pst.setString(4, tfcity.getText());
                            String vgender="";
                            if(rbmale.isSelected())
                              vgender="M";
                            else if(rbfemale.isSelected())
                                vgender="F";



                        pst.setString(5, vgender);
                        pst.setString(6, tfbirthdate.getText());
                        pst.setLong(7, Long.parseLong(tfmobileno.getText()));
                        pst.setString(8, tfemailid.getText());
                        pst.executeUpdate();
                            JOptionPane.showMessageDialog(this, "Client's record is added/ saved successfully");
                            pst.close();
                            pst = null;
                            count++;
                            rs = st.executeQuery("Select * from ordinary_clients_master order by client_idno");
                            rs.last();
                            butsave.setEnabled(false);
                            check = 'X';
                            buttons_enable_disable();

                        } catch (SQLException e4) {
                            JOptionPane.showMessageDialog(this, "Problems occured while inserting record ");
                        }
                    } else if (check == 'M') {
                        try {
                            PreparedStatement pst2 = con.prepareStatement("update ordinary_clients_master set client_name=?, address=?, city=?, gender=?, birth_date=?, client_mobileno=?, client_emailid=? where client_idno=?");
                            pst2.setString(1, tfclientname.getText());
                            pst2.setString(2, tfaddress.getText());
                            pst2.setString(3, tfcity.getText());
                            String vgender="";
                            if(rbmale.isSelected())
                              vgender="M";
                            else if(rbfemale.isSelected())
                                vgender="F";
                            pst2.setString(4, vgender);
                            pst2.setString(5, tfbirthdate.getText());
                            pst2.setLong(6,Long.parseLong(tfmobileno.getText()));
                            pst2.setString(7,tfemailid.getText());
                            pst2.setInt(8, Integer.parseInt(tfclientidno.getText()));

                            pst2.executeUpdate();
                            JOptionPane.showMessageDialog(this,"Client's  record is modified successfully");
                            pst2.close();
                            pst2 = null;

                            rs = st.executeQuery("Select * from ordinary_clients_master order by client_idno");
                            butsave.setEnabled(false);
                            check = 'X';
                            buttons_enable_disable();

                        } catch (SQLException e11) {
                            JOptionPane.showMessageDialog(this, "Problems occured while modifying the record ");
                        }

                    }
                    tfclientname.setEditable(false);
                    tfaddress.setEditable(false);
                    tfcity.setEditable(false);
                    rbmale.setEnabled(false);
                    rbfemale.setEnabled(false);

                    tfbirthdate.setEditable(false);
                    tfmobileno.setEditable(false);
                    tfemailid.setEditable(false);

                }
            } 
              else if (check == 'D') {

                try {
                    PreparedStatement pst3 = con
                            .prepareStatement("delete from ordinary_clients_master  where client_idno=?");
                    pst3.setInt(1, Integer.parseInt(tfclientidno.getText()));

                    pst3.executeUpdate();
                    JOptionPane.showMessageDialog(this, "Client's record is deleted successfully");
                    pst3.close();
                    pst3 = null;
                    count--;
                    rs = st.executeQuery("Select * from ordinary_clients_master order by client_idno");
                    if (count == 0) {
                        tfclientidno.setText("");
                        tfclientname.setText("");
                        tfaddress.setText("");
                        tfcity.setText("");
                        bggender.clearSelection();
                        tfbirthdate.setText("");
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
            String cid = JOptionPane.showInputDialog(this,
                    "Enter  Client's it ID number, whose record you want to search ");
            int chk = 0;
            try {
                rs.beforeFirst();
                while (rs.next()) {
                    if (rs.getInt(1) == Integer.parseInt(cid)) {
                        chk = 1;
                        break;
                    }
                }
                if (chk == 1) {
                    show_record();
                    JOptionPane.showMessageDialog(this, "Entered Client's record is found and shown on screen");

                } else {
                    rs.last();
                    show_record();
                    JOptionPane.showMessageDialog(this, "Invalid Client's ID number, such record not found");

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
            String vgender = rs.getString(5);
            SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
            String vdate = sdf.format(rs.getDate(6));
            long vmobile = rs.getLong(7);
            String vemail = rs.getString(8);

    

            tfclientidno.setText(String.valueOf(vid));
            tfclientname.setText(vname);
            tfaddress.setText(vaddress);
            tfcity.setText(vcity);
            if(vgender.equals("M"))
                rbmale.setSelected(true);
            else if(vgender.equals("F"))
                rbfemale.setSelected(true);
            tfbirthdate.setText(vdate);
            tfmobileno.setText(String.valueOf(vmobile));
            tfemailid.setText(vemail);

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
        Clients_MasterForm obj = new Clients_MasterForm();
    }
}