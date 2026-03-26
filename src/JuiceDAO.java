import java.sql.*;

public class JuiceDAO {

    Connection con = DBConnection.getConnection();

    // ───── CREATE ─────────────────────────────────
    public void addJuice(String juiceName, String ingredients, String size,
                         double price, String category, String availability) {
        try {
            String sql = "INSERT INTO juices "
                       + "(juice_name, ingredients, size, price, category, availability) "
                       + "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, juiceName);
            ps.setString(2, ingredients);
            ps.setString(3, size);
            ps.setDouble(4, price);
            ps.setString(5, category);
            ps.setString(6, availability);
            ps.executeUpdate();
            System.out.println("✅ Juice Added Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── READ (View All) ────────────────────────
    public void viewAllJuices() {
        try {
            String sql   = "SELECT * FROM juices";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n-------- All Juices --------");
            while (rs.next()) {
                System.out.println(
                    "ID: "              + rs.getInt   ("id")           +
                    " | Juice: "        + rs.getString("juice_name")   +
                    " | Ingredients: "  + rs.getString("ingredients")  +
                    " | Size: "         + rs.getString("size")         +
                    " | Price: Rs."     + rs.getDouble("price")        +
                    " | Category: "     + rs.getString("category")     +
                    " | Available: "    + rs.getString("availability")
                );
            }
            System.out.println("----------------------------");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── READ (Search by Category) ──────────────
    public void searchByCategory(String category) {
        try {
            String sql = "SELECT * FROM juices WHERE category = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n---- Juices in Category: " + category + " ----");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    "ID: "             + rs.getInt   ("id")          +
                    " | Juice: "       + rs.getString("juice_name")  +
                    " | Size: "        + rs.getString("size")        +
                    " | Price: Rs."    + rs.getDouble("price")       +
                    " | Available: "   + rs.getString("availability")
                );
            }
            if (!found) {
                System.out.println("⚠️ No juices found in category: " + category);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── UPDATE ─────────────────────────────────
    public void updateJuice(int id, double newPrice, String newAvailability) {
        try {
            String sql = "UPDATE juices SET price=?, availability=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, newPrice);
            ps.setString(2, newAvailability);
            ps.setInt   (3, id);
            ps.executeUpdate();
            System.out.println("✅ Juice Updated Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── DELETE ─────────────────────────────────
    public void deleteJuice(int id) {
        try {
            String sql = "DELETE FROM juices WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Juice Deleted Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
