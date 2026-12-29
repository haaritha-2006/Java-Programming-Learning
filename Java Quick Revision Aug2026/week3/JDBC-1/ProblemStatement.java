import java.sql.*;
public class ProblemStatement{
    public static void main(String[] args) throws SQLException {
        String url="jdbc:mysql://localhost:3306/jdbcforyoutube";
        String username="root";
        String password="haari@06";
        Connection con=DriverManager.getConnection(url, username, password);
        Statement st=con.createStatement();

        int rno=1;
        String name="arul";
        String location="madurai";
        String sql="insert into student1 values("+rno+",'"+name+"','"+location+"')";

        int val=st.executeUpdate(sql);

        System.out.println(val+" row/s affected");
        con.close();
}
}