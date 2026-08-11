import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;


public class Outletwise_Inward_Report
{

Outletwise_Inward_Report(int outid, String stdate, String endate)
{



try{

    SimpleDateFormat sdf3 = new SimpleDateFormat("dd/MM/yyyy");
    SimpleDateFormat sdf4 = new SimpleDateFormat("dd-MMM-yyyy");
    Date xdate = sdf3.parse(stdate);
    String startdate=sdf4.format(xdate);

    
   
    Date ydate = sdf3.parse(endate);
    String enddate=sdf4.format(ydate);


    BufferedWriter bw=new BufferedWriter(new FileWriter("outletwisereport1.html"));
    bw.write("<html>");
    bw.write("<head>");
    bw.write("<title>Outletwise inwarded products periodical report</title>");
    bw.write("</head>");
    bw.write("<body>");
    bw.write("<center>");
    bw.write("<h1>Company outlet wise inwarded digital products summary report</h1>"+"<br><br>");
    bw.write("</center>");
     Date dt=new Date();
    SimpleDateFormat sdf=new SimpleDateFormat("dd MMMM yyyy");
    String cdate=sdf.format(dt);
    bw.write("Report Date:"+cdate+"<br>");
    bw.write("Report for the period : "+stdate+" - "+endate+"<br><br>");

Class.forName("oracle.jdbc.OracleDriver");
Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","siddharth31");

Statement st2= con.createStatement();
ResultSet rs2=st2.executeQuery("select * from company_outlets_master where company_outlet_idno="+outid);
rs2.next();
String outname=rs2.getString(2);
String outcity=rs2.getString(4);

bw.write("Company outlet idno: "+outid+"<br>");
bw.write("Company outlet firm name: "+outname+"<br>");
bw.write("Company outlet city: "+outcity+"<br><br>");
rs2.close();
rs2=null;
st2.close();
st2=null;



    bw.write("<center>");
    
    bw.write("<table border=1 cellpadding=0 cellspacing=0>");
    bw.write("<tr>");
    bw.write("<th>"+"Inward billno."+"</th>");
    bw.write("<th>"+"Inward date"+"</th>");
    bw.write("<th>"+"Product IDno"+"</th>");
    bw.write("<th>"+"Digital product name"+"</th>");
    bw.write("<th>"+"GST in %"+"</th>");
    bw.write("<th>"+"Inward qty"+"</th>");
    bw.write("<th>"+"Cost per qty"+"</th>");
    bw.write("<th>"+"Inward amount"+"</th>");
    bw.write("<th>"+"GST amount"+"</th>");
    bw.write("<th>"+"Net bill amount"+"</th>");
   
    bw.write("</tr>");

 
        
        Statement st= con.createStatement();

 ResultSet rs=st.executeQuery("select m.inward_billno, m.inward_date, d.digital_product_idno, p.product_name, p.gst_in_per, d.inward_qty, d.inward_cost from inwarded_products_master m, inwarded_products_details d, digital_products_master p where m.inward_billno=d.inward_billno and d.digital_product_idno=p.digital_product_idno"+" and m.inward_date>='"+startdate+"' and m.inward_date<='"+enddate+"'"+" and m.company_outlet_idno="+outid+" order by m.inward_date");


    SimpleDateFormat sdf2=new SimpleDateFormat("dd/MM/yyyy");
    String mydate="";
    
    int qty=0, cost=0;
    int amt=0;
    double gst=0, gstamt=0,netamt=0;
    double gtot=0;

        while (rs.next())
        {
            bw.write("<tr>");
            bw.write("<td>"+String.valueOf(rs.getInt(1))+"</td>");
            mydate=sdf2.format(rs.getDate(2));
          bw.write("<td>"+mydate+"</td>");
            bw.write("<td>"+String.valueOf(rs.getInt(3))+"</td>");
            bw.write("<td>"+rs.getString(4)+"</td>");

            gst=rs.getDouble(5);
            bw.write("<td>"+String.valueOf(gst)+"</td>");
            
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
        bw.write("<td>"+"Grand total:"+"</td>");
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
    rt.exec("explorer outletwisereport1.html");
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
   new Outletwise_Inward_Report(1,"01/04/2026","15/04/2026"); 
}
}

