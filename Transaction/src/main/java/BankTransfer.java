import java.sql.*;

public class BankTransfer {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/students";
        String username = "postgres";
        String password = "qwer";

        try (Connection con =

                     DriverManager.getConnection(url, username, password)) {

            // Disable auto-commit

            con.setAutoCommit(false);

            try {

                // Step 1: Deduct money from Rahul

                String debitSQL =

                        "UPDATE accounts SET balance = balance - ? WHERE id = ? AND balance >= ?";

                try (PreparedStatement ps =

                             con.prepareStatement(debitSQL)) {

                    ps.setBigDecimal(1, new java.math.BigDecimal("500"));

                    ps.setInt(2, 1);

                    ps.setBigDecimal(3, new java.math.BigDecimal("500"));

                    int rows = ps.executeUpdate();

                    if (rows != 1) {

                        throw new SQLException(

                                "Insufficient balance or source account not found"

                        );

                    }

                }

                // Step 2: Add money to Amit

                String creditSQL =

                        "UPDATE accounts SET balance = balance + ? WHERE id = ?";

                try (PreparedStatement ps =

                             con.prepareStatement(creditSQL)) {

                    ps.setBigDecimal(1, new java.math.BigDecimal("500"));

                    ps.setInt(2, 2);

                    int rows = ps.executeUpdate();

                    if (rows != 1) {

                        throw new SQLException("Target account not found");

                    }

                }

                // Both operations successful

                con.commit();

                System.out.println("Transaction successful!");

            } catch (Exception e) {

                // Undo both operations

                con.rollback();

                System.out.println("Transaction failed!");

                System.out.println("Rollback performed.");

                e.printStackTrace();

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}