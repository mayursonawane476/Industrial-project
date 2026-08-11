import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class Retailers_InfoReport
{

Retailers_InfoReport()
{
try{
    BufferedWriter bw=new BufferedWriter(new FileWriter("report3_webpage.html"));
    bw.write("<html>");
    bw.write("<head>");
    bw.write("<title>Retailers primary report</title>");
    bw.write("</head>");
    bw.write("<body>");
    bw.write("<center>");
    bw.write("<h1>Credit holder Retailers primary information report</h1>"+"<br><br>");
    bw.write("</center>");
     Date dt=new Date();
    SimpleDateFormat sdf=new SimpleDateFormat("dd MMMM yyyy");
    String cdate=sdf.format(dt);
    bw.write("Report Date:"+cdate+"<br><br>");
    bw.write("<center>");
    
    bw.write("<table border=1 cellpadding=0 cellspacing=0>");
    bw.write("<tr>");
    bw.write("<th>"+"Retailer ID No. "+"</th>");
    bw.write("<th>"+"Retailer firm name  "+"</th>");
    bw.write("<th>"+"Address of retailer"+"</th>");
    bw.write("<th>"+"Retailers City "+"</th>");
    bw.write("<th>"+"owner name"+"</th>");
    bw.write("<th>"+"Mobile no."+"</th>");
    bw.write("<th>"+"Email ID"+"</th>");

    bw.write("</tr>");

 
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","siddharth31");
        Statement st= con.createStatement();
        ResultSet rs=st.executeQuery("select * from credit_holder_retailers_master order by retailer_idno ");
        while (rs.next())
        {
            bw.write("<tr>");
            bw.write("<td>"+String.valueOf(rs.getInt(1))+"</td>");
            bw.write("<td>"+rs.getString(2)+"</td>");
            bw.write("<td>"+rs.getString(3)+"</td>");
            bw.write("<td>"+rs.getString(4)+"</td>");
            bw.write("<td>"+rs.getString(5)+"</td>");
            bw.write("<td>"+String.valueOf(rs.getLong(6))+"</td>");
            bw.write("<td>"+rs.getString(7)+"</td>");
            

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
    rt.exec("explorer report3_webpage.html");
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
   Retailers_InfoReport obj=new Retailers_InfoReport(); 
}
}

