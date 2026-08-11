import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;


public class Received_Payments_Periodical_Report
{

Received_Payments_Periodical_Report(String stdate,String endate)
{



try{

    SimpleDateFormat sdf3 = new SimpleDateFormat("dd/MM/yyyy");
    SimpleDateFormat sdf4 = new SimpleDateFormat("dd-MMM-yyyy");
    Date xdate = sdf3.parse(stdate);
    String startdate=sdf4.format(xdate);

    
   
    Date ydate = sdf3.parse(endate);
    String enddate=sdf4.format(ydate);


    BufferedWriter bw=new BufferedWriter(new FileWriter("periodicalreport5.html"));
    bw.write("<html>");
    bw.write("<head>");
    bw.write("<title>Received payments periodical report</title>");
    bw.write("</head>");
    bw.write("<body>");
    bw.write("<center>");
    bw.write("<h1>Retailers RECEIVED PAYMENTS periodical information report</h1>"+"<br><br>");
    bw.write("</center>");
     Date dt=new Date();
    SimpleDateFormat sdf=new SimpleDateFormat("dd MMMM yyyy");
    String cdate=sdf.format(dt);
    bw.write("Report Date:"+cdate+"<br>");
    bw.write("Report for the period : "+stdate+" - "+endate+"<br><br>");
    bw.write("<center>");
    
    bw.write("<table border=1 cellpadding=0 cellspacing=0>");
    bw.write("<tr>");
    bw.write("<th>"+"Received payment voucher no."+"</th>");
    bw.write("<th>"+"Received payment date"+"</th>");
    bw.write("<th>"+"Retailer IDno. "+"</th>");

    bw.write("<th>"+"Retailer firm name "+"</th>");
    bw.write("<th>"+"Received payment amount"+"</th>");
    bw.write("<th>"+"Received payment mode information"+"</th>");
    bw.write("<th>"+"Received payment reference information"+"</th>");

   
    bw.write("</tr>");

 
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","siddharth31");
        Statement st= con.createStatement();

ResultSet rs=st.executeQuery("select p.Received_payment_voucherno, p.Received_payment_date, p.retailer_idno, r.retailer_firmname, p.Received_payment_amount, p.payment_mode_info, p.payment_reference_info from Received_payments p, credit_holder_retailers_master r where p.retailer_idno=r.retailer_idno "+" and p.Received_payment_date>='"+startdate+"' and p.Received_payment_date<='"+enddate+"'"+"  order by p.Received_payment_date");

    SimpleDateFormat sdf2=new SimpleDateFormat("dd/MM/yyyy");
    String mydate="";
    
    
        while (rs.next())
        {
            bw.write("<tr>");
            bw.write("<td>"+String.valueOf(rs.getInt(1))+"</td>");
            mydate=sdf2.format(rs.getDate(2));
          bw.write("<td>"+mydate+"</td>");
            bw.write("<td>"+String.valueOf(rs.getInt(3))+"</td>");
            bw.write("<td>"+rs.getString(4)+"</td>");
            bw.write("<td>"+String.valueOf(rs.getInt(5))+"</td>");
            bw.write("<td>"+rs.getString(6)+"</td>");
            bw.write("<td>"+rs.getString(7)+"</td>");
                               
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
    rt.exec("explorer periodicalreport5.html");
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
    catch(ParseException pe){}

}
public static void main(String args[]) 
{
   new Received_Payments_Periodical_Report("01/04/2026","15/04/2026"); 
}
}

