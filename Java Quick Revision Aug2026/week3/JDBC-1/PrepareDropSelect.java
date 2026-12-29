import java.sql.*;
public class PrepareDropSelect {
    public static void main(String[] args) throws SQLException{
        String url="jdbc:mysql://localhost:3306/jdbcforyoutube";
        String username="root";
        String password="haari@06";

        Connection con=DriverManager.getConnection(url, username, password);

        /*DROP:
                String sql="drop table course";

                PreparedStatement st=con.prepareStatement(sql);
        */

        String sql="select*from student1 where rno=?";

        PreparedStatement st=con.prepareStatement(sql);

        st.setInt(1,5);

        ResultSet rs=st.executeQuery();

        while(rs.next()){
            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));

        }

        con.close();

        
    }
}
/*
                    DATABASE
                       │
                       ▼

              ┌───────────────────┐
              │     student1      │
              ├─────┬────────┬────┤
              │ rno │ name   │ loc│
              ├─────┼────────┼────┤
              │ 1   │ Hari   │ ...│
              │ 2   │ Arun   │ ...│
              │ 5   │ Deepika│ Hyd│  ◄── நாம் தேடும் row
              │ 6   │ Ram    │ ...│
              └─────┴────────┴────┘
                       │
                       │
                       ▼

        SQL QUERY
        ─────────

        SELECT * FROM student1
        WHERE rno = 5

                       │
                       ▼

        Database filters the rows
        and returns only rno = 5

                       │
                       ▼

              ┌───────────────────┐
              │     RESULT SET    │
              ├─────┬────────┬────┤
              │ rno │ name   │ loc│
              ├─────┼────────┼────┤
              │ 5   │ Deepika│ Hyd│
              └─────┴────────┴────┘

                       │
                       ▼

        ResultSet rs = st.executeQuery();

                       │
                       ▼


        INITIAL POSITION OF CURSOR

                    Cursor
                      ↓

              BEFORE FIRST ROW

              ┌───────────────────┐
              │ 5 │ Deepika │ Hyd │
              └───────────────────┘


                       │
                       ▼

              while(rs.next())

                       │
                       ▼

        rs.next() moves cursor
        to the FIRST available row


              ┌───────────────────┐
              │ 5 │ Deepika │ Hyd │
              │ ↑                 │
              │ CURSOR            │
              └───────────────────┘

                       │
                       ▼

              Row exists? → YES

                       │
                       ▼

        System.out.println(
            rs.getInt(1)
            rs.getString(2)
            rs.getString(3)
        );

                       │
                       ▼

              OUTPUT

              5 Deepika Hyderabad


                       │
                       ▼

              while checks again

                  rs.next()

                       │
                       ▼

              Is next row available?

                       │
                    NO ❌
                       │
                       ▼

                 LOOP STOPS
*/