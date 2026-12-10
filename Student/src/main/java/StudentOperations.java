import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentOperations {

    public static void addTable() {
        String query = "CREATE TABLE IF NOT EXISTS students (" +
                "id SERIAL PRIMARY KEY, " +
                "name VARCHAR(100) NOT NULL, " +
                "email VARCHAR(150) UNIQUE NOT NULL)";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            st.executeUpdate(query);
            System.out.println("Students table ready");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void addStudent(String name, String email) {
        String query = "INSERT INTO students (name, email) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setString(2, email);

            int rows = ps.executeUpdate();
            System.out.println(rows + " student record inserted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateStudent(int id, String name) {
        String query = "UPDATE students SET name = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            System.out.println(rows + " student record updated");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void getStudent() {
        String query = "SELECT id, name, email FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getString("email"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}