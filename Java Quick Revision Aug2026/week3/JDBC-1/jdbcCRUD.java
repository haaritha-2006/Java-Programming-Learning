import java.sql.*;
public class jdbcCRUD {
    public static void main(String[] args) throws SQLException {
        String url="jdbc:mysql://localhost:3306/jdbcforyoutube";
        String username="root";
        String password="haari@06";

        Connection con=DriverManager.getConnection(url, username, password);
        
        Statement st=con.createStatement();

        /*  
        CREATE:
        String sql="create table course(cid int,cname varchar(20))";
         */

        /*
        INSERT:
        String sql="insert into course values(103,'engineering')";
        */
        
        /*
        UPDATE:
        String sql="update student1 set location='Trichy' where rno=1";
        */

        String sql="delete from student1 where rno=1";

        //int val used to store no of rows updated
        int val=st.executeUpdate(sql); //result set not needed because we dont need any output to return

        System.out.println(val+" row/s affected");
        con.close();
    }
}
