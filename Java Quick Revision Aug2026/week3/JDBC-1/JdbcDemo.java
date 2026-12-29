/*
7steps:
1.import package
2.load and register driver
3.establish connection
4.create a statement(normal stmt,prepared stmt,callable stmt)
5.execute stmt/query sql
6.process resuts
7.close connection
*/
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
public class JdbcDemo {
    public static void main(String[] args) throws SQLException {
        String url="jdbc:mysql://localhost:3306/jdbcforyoutube";
        String username="root";
        String password="haari@06";

        Connection con=DriverManager.getConnection(url, username, password);
        
        Statement st=con.createStatement();
        
        String sql="select * from student1";//where rno=2

        ResultSet rs=st.executeQuery(sql); //executeQuery is only for select
        rs.next();//skipping headings / column name

        System.out.println(rs.getInt("rno")+" "+rs.getString("stdname")+" "+rs.getString("location"));
//above print only the first row

        while(rs.next()){//while loop next row iruka? true means execute print of the next rows
                System.out.println(rs.getInt("rno")+" "+rs.getString("stdname")+" "+rs.getString("location"));

        }
        con.close();



    }
}
