import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;


public class Productwise_CreditSales_Report
{

Productwise_CreditSales_Report(int prodid, String stdate, String endate)
{

try{

    SimpleDateFormat sdf3 = new SimpleDateFormat("dd/MM/yyyy");
    SimpleDateFormat sdf4 = new SimpleDateFormat("dd-MMM-yyyy");
    Date xdate = sdf3.parse(stdate);
    String startdate=sdf4.format(xdate);

    
   
    Date ydate = sdf3.parse(endate);
    String enddate=sdf4.format(ydate);


    BufferedWriter bw=new BufferedWriter(new FileWriter("productwisereport2.html"));
    bw.write("<html>");
    bw.write("<head>");
    bw.write("<title>Productwise creditsales report</title>");
    bw.write("</head>");
    bw.write("<body>");
    bw.write("<center>");
    bw.write("<h1>Digital product wise credit sales summary report</h1>"+"<br><br>");
    bw.write("</center>");
     Date dt=new Date();
    SimpleDateFormat sdf=new SimpleDateFormat("dd MMMM yyyy");
    String cdate=sdf.format(dt);
    bw.write("Report Date:"+cdate+"<br>");
    bw.write("Report for the period : "+stdate+" - "+endate+"<br><br>");

Class.forName("oracle.jdbc.OracleDriver");
Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","siddharth31");

Statement st2= con.createStatement();
ResultSet rs2=st2.executeQuery("select * from digital_products_master where digital_product_idno="+prodid);
rs2.next();
String prodname=rs2.getString(2);
String brandname=rs2.getString(3);
double gst=rs2.getDouble(6);

bw.write("Digital products idno: "+prodid+"<br>");
bw.write("Product name: "+prodname+"<br>");
bw.write("Brand name: "+brandname+"<br><br>");
bw.write("GST in %: "+gst+"<br><br>");
rs2.close();
rs2=null;
st2.close();
st2=null;



    bw.write("<center>");
    
    bw.write("<table border=1 cellpadding=0 cellspacing=0>");
    bw.write("<tr>");
    bw.write("<th>"+"CreditSales billno."+"</th>");
    bw.write("<th>"+"CreditSales date"+"</th>");
    bw.write("<th>"+"Retailer IDno"+"</th>");
    bw.write("<th>"+"Retailer firm name"+"</th>");
    bw.write("<th>"+"Retailer city"+"</th>");
    bw.write("<th>"+"CreditSales qty"+"</th>");
    bw.write("<th>"+"Cost per qty"+"</th>");
    bw.write("<th>"+"CreditSales amount"+"</th>");
    bw.write("<th>"+"GST amount"+"</th>");
    bw.write("<th>"+"Net Sales amount"+"</th>");
   
    bw.write("</tr>");

 
        
        Statement st= con.createStatement();

 ResultSet rs=st.executeQuery("select m.creditsales_billno, m.creditsales_date, m.retailer_idno, r.retailer_firmname, r.city, d.creditsales_qty, d.creditsales_cost from credit_sales_master m, credit_sales_details d, credit_holder_retailers_master r where m.creditsales_billno=d.creditsales_billno and m.retailer_idno=r.retailer_idno"+" and m.creditsales_date>='"+startdate+"' and m.creditsales_date<='"+enddate+"'"+" and d.digital_product_idno="+prodid+" order by m.creditsales_date");

    SimpleDateFormat sdf2=new SimpleDateFormat("dd/MM/yyyy");
    String mydate="";
    
    int qty=0, cost=0;
    int amt=0;
    double gstamt=0,netamt=0;
    double gtot=0;

        while (rs.next())
        {
            bw.write("<tr>");
            bw.write("<td>"+String.valueOf(rs.getInt(1))+"</td>");
            mydate=sdf2.format(rs.getDate(2));
          bw.write("<td>"+mydate+"</td>");
            bw.write("<td>"+String.valueOf(rs.getInt(3))+"</td>");
            bw.write("<td>"+rs.getString(4)+"</td>");
             bw.write("<td>"+rs.getString(5)+"</td>");
            
            qty=rs.getInt(6);
            bw.write("<td>"+String.valueOf(qty)+"</td>");

            cost=rs.getInt(7);
            bw.write("<td>"+String.valueOf(cost)+"</td>");

            amt=qty*cost;
            bw.write("<td>"+String.valueOf(amt)+"</td>");

            gstamt=gst*(double)amt/100;
            bw.write("<td>"+String.valueOf(gstamt)+"</td>");

            netamt=amt+gstamt;
            bw.write("<td>"+String.valueOf(netamt)+"</td>");

            gtot=gtot+netamt;

            bw.write("</tr>");
        }
        
        bw.write("<tr>");
        bw.write("<td>"+"</td>");
        bw.write("<td>"+"</td>");
        bw.write("<td>"+"</td>");
        bw.write("<td>"+"</td>");
        bw.write("<td>"+"</td>");
        bw.write("<td>"+"</td>");
        bw.write("<td>"+"</td>");
        bw.write("<td>"+"</td>");
        bw.write("<td>"+"Total creditsales:"+"</td>");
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
    rt.exec("explorer productwisereport2.html");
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
new Productwise_CreditSales_Report(1,"01/04/2026","15/04/2026"); 
}
}

