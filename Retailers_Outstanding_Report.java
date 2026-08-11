import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;


public class Retailers_Outstanding_Report
{

Retailers_Outstanding_Report()
{
try{
    BufferedWriter bw=new BufferedWriter(new FileWriter("ledger2report.html"));
    bw.write("<html>");
    bw.write("<head>");
    bw.write("<title>Retailers outstanding report</title>");
    bw.write("</head>");
    bw.write("<body>");
    bw.write("<center>");
    bw.write("<h1>Retailers OUTSTANDING PAYMENT (yet to receive) report</h1>"+"<br><br>");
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
    bw.write("<th>"+"City  "+"</th>");
    bw.write("<th>"+"Owner name"+"</th>");
    bw.write("<th>"+"Outstanding payment amount"+"</th>");
   
    bw.write("</tr>");

 
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","siddharth31");
        Statement st= con.createStatement();

        ResultSet rs=st.executeQuery("select l.retailer_idno, r.retailer_firmname, r.city, r.owner_name, l.outstanding_amount from retailers_ledger l, credit_holder_retailers_master r where l.retailer_idno=r.retailer_idno order by l.retailer_idno");


        while (rs.next())
        {
            bw.write("<tr>");
            bw.write("<td>"+String.valueOf(rs.getInt(1))+"</td>");
            bw.write("<td>"+rs.getString(2)+"</td>");
            bw.write("<td>"+rs.getString(3)+"</td>");
            bw.write("<td>"+rs.getString(4)+"</td>");
            bw.write("<td>"+String.valueOf(rs.getInt(5))+"</td>");
            
                   
            bw.write("</tr>");
        }
        rs.close();
        rs=null;
        st.close();
        st=null;
        con.close();
        con=null;
 
    bw.write("</table>");
    bw.write("</center>");
    bw.write("</body>");
    bw.write("</html>");
    
    bw.close();
    Runtime rt =Runtime.getRuntime();
    rt.exec("explorer ledger2report.html");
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
   Retailers_Outstanding_Report obj=new Retailers_Outstanding_Report(); 
}
}

