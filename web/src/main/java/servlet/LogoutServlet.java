package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@WebServlet(
        urlPatterns = "/logout"
)
public class LogoutServlet extends HttpServlet {
    private static final Logger LOG = LoggerFactory.getLogger(CarListingServlet.class);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        LOG.info("GET /logout");
        HttpSession session = request.getSession(false);

        if (session != null) {
            // Invalidate the session
            session.invalidate();
            response.getWriter().write("You have been logged out successfully.");
        } else {
            response.getWriter().write("You are not logged in.");
        }
    }
}
