package servlet;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.keim2152.backend.dto.IncomingCarListingDTO;
import edu.bbte.idde.keim2152.backend.model.CarListing;
import edu.bbte.idde.keim2152.backend.repository.CarListingDao;
import edu.bbte.idde.keim2152.backend.repository.DaoFactory;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Collection;

@WebServlet(
        name = "CarListingServlet",
        urlPatterns = "/carListings"
)
public class CarListingServlet extends HttpServlet {
    private static final Logger LOG = LoggerFactory.getLogger(CarListingServlet.class);
    private final ObjectMapper objectMapper = new ObjectMapper();
    DaoFactory daoFactory = DaoFactory.getInstance();
    CarListingDao carListingDao = daoFactory.getCarListingDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("GET /car-listings");
        resp.setHeader("Content-Type", "application/json");

        // Check for specific id
        String id = req.getParameter("id");
        if (id != null) {
            CarListing carListing = carListingDao.findById(Long.parseLong(id));

            // If the carListing does not exist return 404
            if (carListing == null) {
                resp.setStatus(404);
                return;
            } else {
                objectMapper.writeValue(resp.getOutputStream(), carListing);
            }
        } else {
            Collection<CarListing> carListings = carListingDao.findAll();
            objectMapper.writeValue(resp.getOutputStream(), carListings);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("POST /car-listings");

        try {
            CarListing newCarListing = objectMapper.readValue(req.getInputStream(), CarListing.class);
            carListingDao.create(newCarListing);
            LOG.info("Received new CarListing: " + newCarListing);
        } catch (JsonMappingException e) {
            LOG.error("Json mapping exception");
            resp.sendRedirect("/keim2152-web/cars");
        } catch (JsonParseException e) {
            LOG.error("JSONParseException");
            resp.sendRedirect("/keim2152-web/cars");
        } catch (IOException e) {
            LOG.error("IO Exception");
            resp.sendRedirect("/keim2152-web/cars");
        }

    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("DELETE /car-listing");

        String id = req.getParameter("id");
        if (id == null) {
            resp.setStatus(400);
            return;
        }

        LOG.info("Deleting carListing with id: " + id);
        carListingDao.deleteById(Long.parseLong(id));
        LOG.info("Deleted carListing with id: " + id + " Successfully");
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("PUT /car-listings");

        String id = req.getParameter("id");
        if (id == null) {
            resp.setStatus(500);
        }

        // Reading new carListing value
        IncomingCarListingDTO carListingDTO = objectMapper.readValue(req.getInputStream(), IncomingCarListingDTO.class);
        LOG.info("Updating carListing: " + carListingDTO.toString() + " with id: " + id);
        CarListing carListing = carListingDao.update(carListingDTO, Long.parseLong(id));
        if (carListing == null) {
            resp.setStatus(400);
        } else {
            resp.setStatus(200);
        }
    }
}
