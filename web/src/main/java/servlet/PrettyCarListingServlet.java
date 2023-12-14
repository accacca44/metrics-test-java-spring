package servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.keim2152.backend.model.CarListing;
import edu.bbte.idde.keim2152.backend.repository.CarListingDao;
import edu.bbte.idde.keim2152.backend.repository.DaoFactory;
import edu.bbte.idde.keim2152.backend.repository.RepositoryException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@WebServlet(
        urlPatterns = "/cars"
)
public class PrettyCarListingServlet extends HttpServlet {
    private static final Logger LOG = LoggerFactory.getLogger(PrettyCarListingServlet.class);
    private final ObjectMapper objectMapper = new ObjectMapper();
    DaoFactory daoFactory = DaoFactory.getInstance();
    CarListingDao carListingDao = daoFactory.getCarListingDao();

    @Override
    public void init() throws ServletException {
        super.init();
        ThymeleafEngineFactory.buildEngine(getServletContext());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        LOG.info("GET /cars");
        // resp.setHeader("Content-Type", "application/json");

        // Check for specific id
        String id = req.getParameter("id");
        Collection<CarListing> carListings = new ArrayList<>();

        try {
            if (id != null) {
                CarListing carListing = carListingDao.findById(Long.parseLong(id));

                // If the carListing does not exist return 404
                if (carListing == null) {
                    resp.setStatus(404);
                    return;
                } else {
                    carListings.add(carListing);
                }
            } else {
                carListings.addAll(carListingDao.findAll());
            }

            LOG.info("Returned items: ");
            for (CarListing carListing : carListings) {
                LOG.info(carListing.toString());
            }

            Map<String, Object> model = new ConcurrentHashMap<>();
            model.put("carListings", carListings);
            ThymeleafEngineFactory.process(req, resp, "carListings.html", model);
        } catch (RepositoryException e) {
            LOG.error(e.getMessage());
            objectMapper.writeValue(resp.getOutputStream(), e.getMessage());
        }
    }
}
