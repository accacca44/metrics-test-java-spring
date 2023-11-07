package servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@WebServlet(
        urlPatterns = "/login"
)
public class LoginServlet extends HttpServlet {
    private static final Logger LOG = LoggerFactory.getLogger(CarListingServlet.class);
    private final ObjectMapper objectMapper = new ObjectMapper();
    private static final String correctUsername = "admin";
    private static final String correctPassword = "admin";

    @Override
    public void init() throws ServletException {
        super.init();
        ThymeleafEngineFactory.buildEngine(getServletContext());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("GET /login");

        Map<String, Object> model = new ConcurrentHashMap<>();
        ThymeleafEngineFactory.process(req, resp, "login.html", model);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("POST /login");

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (username != null && password != null) {
            if (correctUsername.equals(username) && correctPassword.equals(password)) {
                // Login successful
                HttpSession session = req.getSession();
                session.setAttribute("username", username);

                resp.sendRedirect("/keim2152-web/cars");
            } else {
                // Login failed
                resp.getWriter().write("Login failed. Please check your username and password.");
            }
        } else {
            resp.getWriter().write("Please provide both username and password.");
        }
    }
}
