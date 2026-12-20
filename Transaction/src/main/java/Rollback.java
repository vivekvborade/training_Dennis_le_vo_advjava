import java.sql.*;
import java.math.BigDecimal;

public class Rollback {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/students";
        String username = "postgres";
        String password = "qwer";

        try (Connection con =
                     DriverManager.getConnection(url, username, password)) {

            con.setAutoCommit(false);

            try {

                // Debit Rahul
                String debitSQL =
                        "UPDATE accounts SET balance = balance - ? WHERE id = ?";

                try (PreparedStatement ps =
                             con.prepareStatement(debitSQL)) {

                    ps.setBigDecimal(1, new BigDecimal("500"));
                    ps.setInt(2, 1);

                    ps.executeUpdate();
                }

                System.out.println("Rahul debited by 500");

                // Force an error
                throw new SQLException("Something went wrong!");

                // Credit Amit would have happened here.

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());

                con.rollback();

                System.out.println("Transaction rolled back!");
            }

            // Check balances
            String sql = "SELECT * FROM accounts ORDER BY id";

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                while (rs.next()) {
                    System.out.println(
                            rs.getString("holder_name") + " : " +
                                    rs.getBigDecimal("balance")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}