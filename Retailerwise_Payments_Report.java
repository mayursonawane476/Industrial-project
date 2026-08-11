import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;


public class Retailerwise_Payments_Report
{

Retailerwise_Payments_Report(int retid, String stdate, String endate)
{



try{

    SimpleDateFormat sdf3 = new SimpleDateFormat("dd/MM/yyyy");
    SimpleDateFormat sdf4 = new SimpleDateFormat("dd-MMM-yyyy");
    Date xdate = sdf3.parse(stdate);
    String startdate=sdf4.format(xdate);

    
   
    Date ydate = sdf3.parse(endate);
    String enddate=sdf4.format(ydate);


    BufferedWriter bw=new BufferedWriter(new FileWriter("retailerwisereport2.html"));
    bw.write("<html>");
    bw.write("<head>");
    bw.write("<title>Retailerwise received payments report</title>");
    bw.write("</head>");
    bw.write("<body>");
    bw.write("<center>");
    bw.write("<h1>Retailer wise received payments summary report</h1>"+"<br><br>");
    bw.write("</center>");
     Date dt=new Date();
    SimpleDateFormat sdf=new SimpleDateFormat("dd MMMM yyyy");
    String cdate=sdf.format(dt);
    bw.write("Report Date:"+cdate+"<br>");
    bw.write("Report for the period : "+stdate+" - "+endate+"<br><br>");

Class.forName("oracle.jdbc.OracleDriver");
Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","siddharth31");

Statement st2= con.createStatement();


ResultSet rs2=st2.executeQuery("select * from credit_holder_retailers_master where retailer_idno="+retid);


rs2.next();
String retname=rs2.getString(2);
String retcity=rs2.getString(4);

bw.write("Company outlet idno: "+retid+"<br>");
bw.write("Company outlet firm name: "+retname+"<br>");
bw.write("Company outlet city: "+retcity+"<br><br>");
rs2.close();
rs2=null;
st2.close();
st2=null;



    bw.write("<center>");
    
    bw.write("<table border=1 cellpadding=0 cellspacing=0>");
    bw.write("<tr>");
    bw.write("<th>"+"Received payment voucherno."+"</th>");
    bw.write("<th>"+"Received payment date"+"</th>");
    bw.write("<th>"+"Received payment amount"+"</th>");
    bw.write("<th>"+"Received payment mode information"+"</th>");
    bw.write("<th>"+"Received payment reference information"+"</th>");

   
    bw.write("</tr>");

 
        
        Statement st= con.createStatement();


 ResultSet rs=st.executeQuery("select * from received_payments where received_payment_date>='"+startdate+"' and received_payment_date<='"+enddate+"'"+" and retailer_idno="+retid+" order by received_payment_date");



    SimpleDateFormat sdf2=new SimpleDateFormat("dd/MM/yyyy");
    String mydate="";
    
    int payamt=0;
    int gtot=0;

        while (rs.next())
        {
            bw.write("<tr>");
            bw.write("<td>"+String.valueOf(rs.getInt(1))+"</td>");
            mydate=sdf2.format(rs.getDate(2));
          bw.write("<td>"+mydate+"</td>");
            payamt=rs.getInt(4);
            bw.write("<td>"+String.valueOf(payamt)+"</td>");
            bw.write("<td>"+rs.getString(5)+"</td>");
            bw.write("<td>"+rs.getString(6)+"</td>");

            gtot=gtot+payamt;

            bw.write("</tr>");
        }
        
        bw.write("<tr>");
        bw.write("<td>"+"</td>");
        bw.write("<td>"+"Total received payment:"+"</td>");
        bw.write("<td>"+String.valueOf(gtot)+"</td>");
        bw.write("</tr>");

        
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
    rt.exec("explorer retailerwisereport2.html");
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
new Retailerwise_Payments_Report(1,"01/04/2026","15/04/2026"); 
}
}

