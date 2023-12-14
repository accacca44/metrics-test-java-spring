package edu.bbte.idde.keim2152.backend.repository.jdbc;

import edu.bbte.idde.keim2152.backend.repository.CarListingDao;
import edu.bbte.idde.keim2152.backend.repository.DaoFactory;
import edu.bbte.idde.keim2152.backend.repository.UserDao;

public class JdbcDaoFactory extends DaoFactory {
    @Override
    public CarListingDao getCarListingDao() {
        return new JdbcCarListingDao();
    }

    @Override
    public UserDao getUserDao() {
        return new JdbcUserDao();
    }
}
