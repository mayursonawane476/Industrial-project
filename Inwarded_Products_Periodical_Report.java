import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;


public class Inwarded_Products_Periodical_Report
{

Inwarded_Products_Periodical_Report(String stdate,String endate)
{


try{

    SimpleDateFormat sdf3 = new SimpleDateFormat("dd/MM/yyyy");
    SimpleDateFormat sdf4 = new SimpleDateFormat("dd-MMM-yyyy");
    Date xdate = sdf3.parse(stdate);
    String startdate=sdf4.format(xdate);

    
   
    Date ydate = sdf3.parse(endate);
    String enddate=sdf4.format(ydate);


    BufferedWriter bw=new BufferedWriter(new FileWriter("periodicalreport1.html"));
    bw.write("<html>");
    bw.write("<head>");
    bw.write("<title>Inwarded products periodical report</title>");
    bw.write("</head>");
    bw.write("<body>");
    bw.write("<center>");
    bw.write("<h1>Inwarded digital products periodical information report</h1>"+"<br><br>");
    bw.write("</center>");
     Date dt=new Date();
    SimpleDateFormat sdf=new SimpleDateFormat("dd MMMM yyyy");
    String cdate=sdf.format(dt);
    bw.write("Report Date:"+cdate+"<br>");
    bw.write("Report for the period : "+stdate+" - "+endate+"<br><br>");
    bw.write("<center>");
    
    bw.write("<table border=1 cellpadding=0 cellspacing=0>");
    bw.write("<tr>");
    bw.write("<th>"+"Inward billno."+"</th>");
    bw.write("<th>"+"Inward date"+"</th>");
    bw.write("<th>"+"Outlet ID No. "+"</th>");

    bw.write("<th>"+"Company Outlet firm name "+"</th>");
    bw.write("<th>"+"Product IDno"+"</th>");
    bw.write("<th>"+"Digital product name"+"</th>");

    bw.write("<th>"+"Inward qty"+"</th>");
    bw.write("<th>"+"Cost per qty"+"</th>");
    bw.write("<th>"+"Inward amount"+"</th>");
   
    bw.write("</tr>");

 
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","siddharth31");
        Statement st= con.createStatement();

 ResultSet rs=st.executeQuery("select m.inward_billno, m.inward_date, m.company_outlet_idno, o.company_outlet_firmname, d.digital_product_idno, p.product_name, d.inward_qty, d.inward_cost, d.inward_qty*d.inward_cost from inwarded_products_master m, inwarded_products_details d, company_outlets_master o, digital_products_master p where m.inward_billno=d.inward_billno and m.company_outlet_idno=o.company_outlet_idno and d.digital_product_idno=p.digital_product_idno"+" and m.inward_date>='"+startdate+"' and m.inward_date<='"+enddate+"'"+" order by m.inward_date");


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
            bw.write("<td>"+String.valueOf(rs.getInt(7))+"</td>");
            bw.write("<td>"+String.valueOf(rs.getInt(8))+"</td>");
            bw.write("<td>"+String.valueOf(rs.getInt(9))+"</td>");
            
                   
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
    rt.exec("explorer periodicalreport1.html");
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
   new Inwarded_Products_Periodical_Report("01/04/2026","15/04/2026"); 
}
}

