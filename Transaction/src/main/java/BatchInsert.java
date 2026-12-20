import java.sql.*;

public class BatchInsert {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/students";
        String username = "postgres";
        String password = "qwer";

        String sql =
                "INSERT INTO students(name, email) VALUES (?, ?)";

        try (Connection con =
                     DriverManager.getConnection(url, username, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            con.setAutoCommit(false);

            try {

                for (int i = 1; i <= 100; i++) {

                    ps.setString(1, "Student" + i);

                    ps.setString(
                            2,
                            "student" + i + "@gmail.com"
                    );

                    // Add current record to batch
                    ps.addBatch();
                }

                // Execute all queued operations
                int[] results = ps.executeBatch();

                // Commit transaction
                con.commit();

                System.out.println(
                        "Total records inserted: " + results.length
                );

            } catch (Exception e) {

                con.rollback();
                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
