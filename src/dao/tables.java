package dao;
import java.sql.Connection;
import java.sql.Statement;
import javax.swing.JOptionPane;
//{}()"":
public class tables {
    public static void main(String args[]){
        Connection con = null;
        Statement st = null;
        try{
            con = ConnectionProvider.getCon();
            st = con.createStatement();
//            st.executeUpdate("CREATE TABLE appuser(id INT AUTO_INCREMENT PRIMARY KEY, userRole VARCHAR(50), name VARCHAR(60), mobileNo VARCHAR(10))");
//            st.executeUpdate("CREATE TABLE category(category_pk INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(200))");
//            st.executeUpdate("CREATE TABLE product(product_pk INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(200),quantity INT,price INT, description VARCHAR (200),category_fk INT)");
//            st.executeUpdate("CREATE TABLE customer(customer_pk INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(200), mobilenumber VARCHAR(20), email VARCHAR(100))");
              st.executeUpdate("CREATE TABLE orderdetails(order_pk INT AUTO_INCREMENT PRIMARY KEY,orderid varchar(200),customer_fk int,orderdate varchar(200),totalpaid int)");
                
              JOptionPane.showMessageDialog(null, "Table created successfully!");
        }
        catch(Exception ee){
            JOptionPane.showMessageDialog(null, ee);
        }
        finally{
            try{
                if(st != null) st.close();
                if(con != null) con.close();
            }
            catch(Exception e){ 
                // Optional: log this exception
            }
        }
    }
}
