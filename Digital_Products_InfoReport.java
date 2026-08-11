import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class Digital_Products_InfoReport
{

Digital_Products_InfoReport()
{
try{
    BufferedWriter bw=new BufferedWriter(new FileWriter("report1_webpage.html"));
    bw.write("<html>");
    bw.write("<head>");
    bw.write("<title>Digital products primary report</title>");
    bw.write("</head>");
    bw.write("<body>");
    bw.write("<center>");
    bw.write("<h1>Digital Products primary information report</h1>"+"<br><br>");
    bw.write("</center>");
     Date dt=new Date();
    SimpleDateFormat sdf=new SimpleDateFormat("dd MMMM yyyy");
    String cdate=sdf.format(dt);
    bw.write("Report Date:"+cdate+"<br><br>");
    bw.write("<center>");
    
    bw.write("<table border=1 cellpadding=0 cellspacing=0>");
    bw.write("<tr>");
    bw.write("<th>"+"Product ID No. "+"</th>");
    bw.write("<th>"+"Digital product name  "+"</th>");
    bw.write("<th>"+"Brand name  "+"</th>");
    bw.write("<th>"+"Model number/name "+"</th>");
    bw.write("<th>"+"Standard cost"+"</th>");
    bw.write("<th>"+"Technical Configuration"+"</th>");
    bw.write("<th>"+"Product size/capacity"+"</th>");
    bw.write("<th>"+"Additional information"+"</th>");

    bw.write("</tr>");

 
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","siddharth31");
        Statement st= con.createStatement();
        ResultSet rs=st.executeQuery("select * from digital_products_master order by digital_product_idno ");
        while (rs.next())
        {
            bw.write("<tr>");
            bw.write("<td>"+String.valueOf(rs.getInt(1))+"</td>");
            bw.write("<td>"+rs.getString(2)+"</td>");
            bw.write("<td>"+rs.getString(3)+"</td>");
            bw.write("<td>"+rs.getString(4)+"</td>");
            bw.write("<td>"+String.valueOf(rs.getInt(5))+"</td>");
            bw.write("<td>"+rs.getString(6)+"</td>");
            bw.write("<td>"+rs.getString(7)+"</td>");
            bw.write("<td>"+rs.getString(8)+"</td>");
            

            bw.write("</tr>");
        }
        rs.close();
        rs=null;
        st=null;
        con.close();
        con=null;
 
    bw.write("</table>");
    bw.write("</center>");
    bw.write("</body>");
    bw.write("</html>");
    
    bw.close();
    Runtime rt =Runtime.getRuntime();
    rt.exec("explorer report1_webpage.html");
    }
    catch(IOException e)
    {

    }  
    catch(SQLException e1)
    {
    }
    catch(ClassNotFoundException e2)
    {
    }  

}
public static void main(String args[]) 
{
   Digital_Products_InfoReport obj=new Digital_Products_InfoReport(); 
}
}

