package edu.bbte.idde.keim2152.desktop;

import edu.bbte.idde.keim2152.backend.model.CarListing;
import edu.bbte.idde.keim2152.backend.repository.CarListingDao;
import edu.bbte.idde.keim2152.backend.repository.DaoFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MainClass {
    public static void main(String[] args) {


        final Logger logger = LoggerFactory.getLogger(CarListingDao.class);

        DaoFactory daoFactory = DaoFactory.getInstance();
        CarListingDao carListingDao = daoFactory.getCarListingDao();

        CarListing car1 = new CarListing("VW", "Passat B8", 10000, 150000, 2015, "0741234123");

        // List empty database
        carListingDao.findAll().forEach(e -> logger.info(e.toString()));

        car1 = carListingDao.create(car1);
        logger.info(car1.toString());
        carListingDao.findAll().forEach(e -> logger.info(e.toString()));

        CarListing car2 = new CarListing("VW", "Passat B7", 6600, 220000, 2011, "0741234123");
        carListingDao.create(car2);
        carListingDao.findAll().forEach(e -> logger.info(e.toString()));

        CarListing car3 = new CarListing("VW", "Passat B6", 2700, 380000, 2007, "0741234123");
        carListingDao.create(car3);
        carListingDao.findAll().forEach(e -> logger.info(e.toString()));

        carListingDao.deleteById(2L);
        carListingDao.findAll().forEach(e -> logger.info(e.toString()));

        car3.setPrice(2000);
        CarListing updatedCar =  carListingDao.update(car3);
        logger.info("Updated Car: " + updatedCar.toString());
        carListingDao.findAll().forEach(e -> logger.info(e.toString()));
    }
}
