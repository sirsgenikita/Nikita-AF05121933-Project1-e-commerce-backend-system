import java.sql.*;

public class OrderDAO {

    // 🛒 Add to Cart
    public void addToCart(int userId, int productId, int qty) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO cart(user_id, product_id, quantity) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);
        ps.setInt(2, productId);
        ps.setInt(3, qty);

        ps.executeUpdate();
        con.close();

        System.out.println("Added to Cart!");
    }

    // 👀 View Cart
    public void viewCart(int userId) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql =
            "SELECT p.name, p.price, c.quantity " +
            "FROM cart c JOIN products p ON c.product_id = p.id " +
            "WHERE c.user_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getString("name") + " | ₹" +
                rs.getDouble("price") + " | Qty: " +
                rs.getInt("quantity")
            );
        }

        con.close();
    }

    // 💳 Place Order (🔥 MAIN ADVANCED FEATURE)
    public void placeOrder(int userId) throws Exception {
        Connection con = DBConnection.getConnection();

        try {
            con.setAutoCommit(false); // start transaction

            // 1. Calculate total
            String totalQuery =
                "SELECT SUM(p.price * c.quantity) AS total " +
                "FROM cart c JOIN products p ON c.product_id = p.id " +
                "WHERE c.user_id = ?";

            PreparedStatement ps1 = con.prepareStatement(totalQuery);
            ps1.setInt(1, userId);
            ResultSet rs = ps1.executeQuery();

            double total = 0;
            if (rs.next()) total = rs.getDouble("total");

            // 2. Insert order
            PreparedStatement ps2 = con.prepareStatement(
                "INSERT INTO orders(user_id, total) VALUES (?, ?)"
            );
            ps2.setInt(1, userId);
            ps2.setDouble(2, total);
            ps2.executeUpdate();

            // 3. Update stock
            String updateStock =
                "UPDATE products p JOIN cart c ON p.id = c.product_id " +
                "SET p.stock = p.stock - c.quantity " +
                "WHERE c.user_id = ?";

            PreparedStatement ps3 = con.prepareStatement(updateStock);
            ps3.setInt(1, userId);
            ps3.executeUpdate();

            // 4. Clear cart
            PreparedStatement ps4 = con.prepareStatement(
                "DELETE FROM cart WHERE user_id = ?"
            );
            ps4.setInt(1, userId);
            ps4.executeUpdate();

            con.commit(); // ✅ success
            System.out.println("Order Placed Successfully!");

        } catch (Exception e) {
            con.rollback(); // ❌ failure
            System.out.println("Order Failed!");
        } finally {
            con.close();
        }
    }
}