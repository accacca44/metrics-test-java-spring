package edu.bbte.idde.keim2152.backend.repository.jdbc;

import edu.bbte.idde.keim2152.backend.model.CarListing;
import edu.bbte.idde.keim2152.backend.model.User;
import edu.bbte.idde.keim2152.backend.repository.CarListingDao;
import edu.bbte.idde.keim2152.backend.repository.DaoFactory;
import edu.bbte.idde.keim2152.backend.repository.UserDao;

public class JdbcDaoFactory extends DaoFactory {
    @Override
    public CarListingDao getCarListingDao() {
        return null;
    }

    @Override
    public UserDao getUserDao() {
        return new JdbcUserDao();
    }
}
