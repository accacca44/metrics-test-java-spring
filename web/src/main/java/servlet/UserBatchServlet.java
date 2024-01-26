package servlet;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.keim2152.backend.dto.IncomingCarDto;
import edu.bbte.idde.keim2152.backend.dto.IncomingUserBatchDto;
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
@WebServlet(urlPatterns = "/users/batch")
public class UserBatchServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    DaoFactory daoFactory = DaoFactory.getInstance();
    UserDao userDao = daoFactory.getUserDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        log.info("POST /users/batch");

        try {
            IncomingUserBatchDto userBatch = objectMapper.readValue(req.getInputStream(), IncomingUserBatchDto.class);
            userDao.createBatch(userBatch);
            log.info("Received new users: " + userBatch);
        } catch (JsonMappingException e) {
            log.error("Json mapping exception");
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().println("BAD REQUEST");
        } catch (JsonParseException e) {
            log.error("JSONParseException");
            resp.setStatus(400);
            resp.getWriter().println("BAD REQUEST");
        } catch (IOException e) {
            log.error("IO Exception");
            resp.sendRedirect(req.getContextPath() + "/users");
        } catch (RepositoryException e) {
            log.error(e.getMessage());
            objectMapper.writeValue(resp.getOutputStream(), e.getMessage());
        }
    }

}
