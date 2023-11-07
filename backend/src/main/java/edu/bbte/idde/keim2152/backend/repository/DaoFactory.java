package edu.bbte.idde.keim2152.backend.repository;

import edu.bbte.idde.keim2152.backend.repository.inmemorydb.InMemoryDaoFactory;

public abstract class DaoFactory {
    private static DaoFactory INSTANCE;

    public static  synchronized DaoFactory getInstance() {
        if (INSTANCE == null) {
            INSTANCE = InMemoryDaoFactory.getInstance();
        }

        return INSTANCE;
    }

    public abstract CarListingDao getCarListingDao();

}
