import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection()) {

            System.out.println("Connection successful!");

            System.out.println(con.getCatalog());

//            StudentOperations.addTable();
//            StudentOperations.addStudent("Den","Dennnn@mail.com");
//            StudentOperations.updateStudent(1,"NOTDENNIS");

            StudentOperations.getStudent();


        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
