package edu.bbte.idde.keim2152.desktop;

import edu.bbte.idde.keim2152.backend.model.CarListing;
import edu.bbte.idde.keim2152.backend.model.User;
import edu.bbte.idde.keim2152.backend.repository.CarListingDao;
import edu.bbte.idde.keim2152.backend.repository.DaoFactory;
import edu.bbte.idde.keim2152.backend.repository.UserDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.atomic.DoubleAccumulator;

public class MainClass {
    public static void main(String[] args) {
        DaoFactory daoFactory = DaoFactory.getInstance();
        UserDao userDao = daoFactory.getUserDao();

        userDao.findById(5L);
        userDao.findByEmail("testemail");
        userDao.findAll();


    }
}
