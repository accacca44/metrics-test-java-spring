package edu.bbte.idde.keim2152.backend.repository.inmemorydb;

import edu.bbte.idde.keim2152.backend.repository.CarListingDao;
import edu.bbte.idde.keim2152.backend.repository.DaoFactory;

public class InMemoryDaoFactory extends DaoFactory {

    @Override
    public CarListingDao getCarListingDao() {
        return new InMemoryCarListingDao();
    }
}
