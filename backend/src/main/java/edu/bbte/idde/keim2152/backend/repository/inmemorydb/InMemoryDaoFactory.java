package edu.bbte.idde.keim2152.backend.repository.inmemorydb;

import edu.bbte.idde.keim2152.backend.repository.CarListingDao;
import edu.bbte.idde.keim2152.backend.repository.DaoFactory;
import edu.bbte.idde.keim2152.backend.repository.UserDao;

public final class InMemoryDaoFactory extends DaoFactory {

    private static InMemoryDaoFactory instance;
    private final InMemoryCarListingDao inMemoryCarListingDao;

    private InMemoryDaoFactory() {
        super();
        inMemoryCarListingDao = new InMemoryCarListingDao();
    }

    public static synchronized InMemoryDaoFactory getInstance() {
        if (null == instance) {
            instance = new InMemoryDaoFactory();
        }
        return instance;
    }

    @Override
    public CarListingDao getCarListingDao() {
        return inMemoryCarListingDao;
    }

    @Override
    public UserDao getUserDao() {
        return null;
    }
}
