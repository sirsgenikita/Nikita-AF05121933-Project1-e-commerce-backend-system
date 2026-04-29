import java.sql.*;

public class ProductDAO {

    public void addProduct(String name, double price, int stock) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO products(name,price,stock) VALUES(?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setDouble(2, price);
        ps.setInt(3, stock);

        ps.executeUpdate();
        con.close();
        System.out.println("Product Added!");
    }

    public void viewProducts() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("name") + " | ₹" +
                rs.getDouble("price") + " | Stock: " +
                rs.getInt("stock")
            );
        }
        con.close();
    }
}
