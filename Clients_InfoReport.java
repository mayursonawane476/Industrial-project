import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Clients_InfoReport
{

Clients_InfoReport()
{
try{
    BufferedWriter bw=new BufferedWriter(new FileWriter("report4_webpage.html"));
    bw.write("<html>");
    bw.write("<head>");
    bw.write("<title>Clients primary report</title>");
    bw.write("</head>");
    bw.write("<body>");
    bw.write("<center>");
    bw.write("<h1>Ordinary Clients primary information report</h1>"+"<br><br>");
    bw.write("</center>");
     Date dt=new Date();
    SimpleDateFormat sdf=new SimpleDateFormat("dd MMMM yyyy");
    String cdate=sdf.format(dt);
    bw.write("Report Date:"+cdate+"<br><br>");
    bw.write("<center>");
    
    bw.write("<table border=1 cellpadding=0 cellspacing=0>");
    bw.write("<tr>");
    bw.write("<th>"+"Client ID No. "+"</th>");
    bw.write("<th>"+"Client name  "+"</th>");
    bw.write("<th>"+"Address of client"+"</th>");
    bw.write("<th>"+"Client's City "+"</th>");
    bw.write("<th>"+"Gender"+"</th>");
    bw.write("<th>"+"Birth date"+"</th>");
    bw.write("<th>"+"Mobile no."+"</th>");
    bw.write("<th>"+"Email ID"+"</th>");

    bw.write("</tr>");

 
        Class.forName("oracle.jdbc.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","siddharth31");
        Statement st= con.createStatement();
        ResultSet rs=st.executeQuery("select * from ordinary_clients_master order by client_idno ");
        SimpleDateFormat sdf2=new SimpleDateFormat("dd/MM/yyyy");
     
        String bdate="";
        String vgender="";
       
        while (rs.next())
        {
            bw.write("<tr>");
            bw.write("<td>"+String.valueOf(rs.getInt(1))+"</td>");
            bw.write("<td>"+rs.getString(2)+"</td>");
            bw.write("<td>"+rs.getString(3)+"</td>");
            bw.write("<td>"+rs.getString(4)+"</td>");
            if(rs.getString(5).equals("M"))
             vgender="Male";
            else if(rs.getString(5).equals("F"))
               vgender="Female";
            
            bw.write("<td>"+vgender+"</td>");
            bdate=sdf2.format(rs.getDate(6));
            bw.write("<td>"+bdate+"</td>");
            bw.write("<td>"+String.valueOf(rs.getLong(7))+"</td>");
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
    rt.exec("explorer report4_webpage.html");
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
   Clients_InfoReport obj=new Clients_InfoReport(); 
}
}

