package servlet;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.keim2152.backend.dto.IncomingUserDto;
import edu.bbte.idde.keim2152.backend.model.User;
import edu.bbte.idde.keim2152.backend.repository.DaoFactory;
import edu.bbte.idde.keim2152.backend.repository.RepositoryException;
import edu.bbte.idde.keim2152.backend.repository.UserDao;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.Collection;

@Slf4j
@WebServlet(
        name = "UserServlet",
        urlPatterns = "/users"
)
public class UserServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    DaoFactory daoFactory = DaoFactory.getInstance();
    UserDao userDao = daoFactory.getUserDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        log.info("GET /users");
        resp.setHeader("Content-Type", "application/json");

        // Check for specified user - id
        try {
            String id = req.getParameter("id");
            if (id != null) {
                User user = userDao.findById(Long.parseLong(id));

                // If the selected user does not exist in the database return 404
                if (user == null) {
                    resp.setStatus(404);
                } else {
                    objectMapper.writeValue(resp.getOutputStream(), user);
                }
            } else {
                // otherwise return all the users
                Collection<User> users = userDao.findAll();
                objectMapper.writeValue(resp.getOutputStream(), users);
            }
        } catch (RepositoryException e) {
            log.error(e.getMessage());
            objectMapper.writeValue(resp.getOutputStream(), e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        log.info("POST /users");

        try {
            User user = objectMapper.readValue(req.getInputStream(), User.class);
            userDao.create(user);
            log.info("Received new user: " + user);
        } catch (JsonMappingException e) {
            log.error("Json mapping exception");
            resp.sendRedirect(req.getContextPath() + "/users");
        } catch (JsonParseException e) {
            log.error("JSONParseException");
            resp.sendRedirect(req.getContextPath() + "/users");
        } catch (IOException e) {
            log.error("IO Exception");
            resp.sendRedirect(req.getContextPath() + "/users");
        } catch (RepositoryException e) {
            log.error(e.getMessage());
            objectMapper.writeValue(resp.getOutputStream(), e.getMessage());
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        log.info("DELETE /users");

        String id = req.getParameter("id");
        if (id == null) {
            resp.setStatus(400);
            return;
        }

        try {
            log.info("Deleting user with id: " + id);
            User dummyUser = new User();
            dummyUser.setId(Long.parseLong(id));
            userDao.delete(dummyUser);
            log.info("Deleted carListing with id: " + id + " Successfully");
        } catch (RepositoryException e) {
            log.error(e.getMessage());
            objectMapper.writeValue(resp.getOutputStream(), e.getMessage());
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        log.info("PUT /users");

        String id = req.getParameter("id");
        if (id == null) {
            resp.setStatus(404);
        }

        // Reading new carListing value
        IncomingUserDto incomingUserDto = objectMapper.readValue(req.getInputStream(), IncomingUserDto.class);
        log.info("Updating user: " + incomingUserDto.toString() + " with id: " + id);
        assert id != null;

        User requestedNewUser = new User();
        requestedNewUser.setId(Long.parseLong(id));
        requestedNewUser.setEmail(incomingUserDto.getEmail());
        requestedNewUser.setFullName(incomingUserDto.getFullName());

        try {
            User user = userDao.update(requestedNewUser);
            if (user == null) {
                resp.setStatus(400);
            } else {
                resp.setStatus(200);
            }
        } catch (RepositoryException e) {
            log.error(e.getMessage());
            objectMapper.writeValue(resp.getOutputStream(), e.getMessage());
        }
    }
}
