package servlet;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.keim2152.backend.dto.IncomingCarDto;
import edu.bbte.idde.keim2152.backend.model.CarListing;
import edu.bbte.idde.keim2152.backend.repository.CarListingDao;
import edu.bbte.idde.keim2152.backend.repository.DaoFactory;
import edu.bbte.idde.keim2152.backend.repository.RepositoryException;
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
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        LOG.info("GET /car-listings");
        resp.setHeader("Content-Type", "application/json");

        // Check for specific id
        String id = req.getParameter("id");
        String make = req.getParameter("make");
        if (id != null) {
            CarListing carListing = carListingDao.findById(Long.parseLong(id));

            // If the carListing does not exist return 404
            if (carListing == null) {
                resp.setStatus(404);
            } else {
                objectMapper.writeValue(resp.getOutputStream(), carListing);
            }
        } else if (make != null) {
            Collection<CarListing> carListings = carListingDao.findByMake(make);
            objectMapper.writeValue(resp.getOutputStream(), carListings);
        } else {
            Collection<CarListing> carListings = carListingDao.findAll();
            objectMapper.writeValue(resp.getOutputStream(), carListings);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        LOG.info("POST /car-listings");

        try {
            IncomingCarDto newCarListing = objectMapper.readValue(req.getInputStream(), IncomingCarDto.class);
            CarListing carListing = carListingDao.create(mapIncomingDtoToModel(newCarListing));
            LOG.info("Received new CarListing: " + carListing);
        } catch (JsonMappingException e) {
            LOG.error("Json mapping exception");
            resp.sendRedirect(req.getContextPath() + "/cars");
        } catch (JsonParseException e) {
            LOG.error("JSONParseException");
            resp.sendRedirect(req.getContextPath() + "/cars");
        } catch (IOException e) {
            LOG.error("IO Exception");
            resp.sendRedirect(req.getContextPath() + "/cars");
        } catch (RepositoryException e) {
            LOG.error(e.getMessage());
            objectMapper.writeValue(resp.getOutputStream(), e.getMessage());
        }

    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        LOG.info("DELETE /car-listing");

        String id = req.getParameter("id");
        if (id == null) {
            resp.setStatus(400);
            return;
        }

        LOG.info("Deleting carListing with id: " + id);
        try {
            CarListing dummyCarListing = new CarListing();
            dummyCarListing.setId(Long.parseLong(id));
            carListingDao.delete(dummyCarListing);
        } catch (RepositoryException e) {
            LOG.error(e.getMessage());
            objectMapper.writeValue(resp.getOutputStream(), e.getMessage());
        }
        LOG.info("Deleted carListing with id: " + id + " Successfully");
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        LOG.info("PUT /car-listings");

        String id = req.getParameter("id");
        if (id == null) {
            resp.setStatus(500);
        }

        try {
            // Reading new carListing value
            IncomingCarDto carListingDTO = objectMapper.readValue(req.getInputStream(), IncomingCarDto.class);
            LOG.info("Updating carListing: " + carListingDTO.toString() + " with id: " + id);
            assert id != null;
            CarListing mappedCarlisting = mapIncomingDtoToModel(carListingDTO);
            mappedCarlisting.setId(Long.parseLong(id));
            CarListing carListing = carListingDao.update(mappedCarlisting);
            if (carListing == null) {
                resp.setStatus(400);
            } else {
                resp.setStatus(200);
            }
        } catch (RepositoryException e) {
            LOG.error(e.getMessage());
            objectMapper.writeValue(resp.getOutputStream(), e.getMessage());
        } catch (NumberFormatException e) {
            resp.setStatus(400);
        }
    }

    private CarListing mapIncomingDtoToModel(IncomingCarDto incomingCarDto) {
        CarListing carListing = new CarListing();
        carListing.setModel(incomingCarDto.getModel());
        carListing.setMake(incomingCarDto.getMake());
        carListing.setPrice(incomingCarDto.getPrice());
        carListing.setMileage(incomingCarDto.getMileage());
        carListing.setPhoneNumber(incomingCarDto.getPhoneNumber());
        carListing.setYearOfManufacture(incomingCarDto.getYearOfManufacture());
        return carListing;
    }
}
