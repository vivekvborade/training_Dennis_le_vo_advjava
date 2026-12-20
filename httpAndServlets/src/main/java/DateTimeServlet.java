import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/datetime")
public class DateTimeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get current date and time
        LocalDateTime currentDateTime =
                LocalDateTime.now();

        // Format date and time
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd-MM-yyyy HH:mm:ss"
                );

        String formattedDateTime =
                currentDateTime.format(formatter);

        // Display in browser
        response.setContentType("text/html");

        response.getWriter().println(
                "<h1>Current Date and Time</h1>"
        );

        response.getWriter().println(
                "<h2>" + formattedDateTime + "</h2>"
        );
    }
}