import java.sql.*;

public class UserDAO {

    public void register(String name, String email, String password) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, password);

        ps.executeUpdate();
        con.close();
        System.out.println("User Registered!");
    }

    public boolean login(String email, String password) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM users WHERE email=? AND password=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();
        boolean status = rs.next();

        con.close();
        return status;
    }
}

