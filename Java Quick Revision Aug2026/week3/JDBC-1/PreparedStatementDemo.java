import java.sql.*;
public class PreparedStatementDemo{
    public static void main(String[] args) throws SQLException{
        String url="jdbc:mysql://localhost:3306/jdbcforyoutube";
        String username="root";
        String password="haari@06";

        Connection con=DriverManager.getConnection(url, username, password);

        int rno=5;
        String name="deepika";
        String location="hyderabad";

        String sql="insert into student1 values(?,?,?)";

        PreparedStatement st=con.prepareStatement(sql);

        st.setInt(1,rno);
        st.setString(2,name);
        st.setString(3,location);

        int val=st.executeUpdate();

        System.out.println(val+" row/s affected");

        con.close();

    }
}
