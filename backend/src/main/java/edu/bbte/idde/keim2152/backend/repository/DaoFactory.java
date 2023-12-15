package edu.bbte.idde.keim2152.backend.repository;

import edu.bbte.idde.keim2152.backend.config.Config;
import edu.bbte.idde.keim2152.backend.config.ConfigFactory;
import edu.bbte.idde.keim2152.backend.repository.inmemorydb.InMemoryDaoFactory;
import edu.bbte.idde.keim2152.backend.repository.jdbc.JdbcDaoFactory;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class DaoFactory {
    private static DaoFactory INSTANCE;

    public static  synchronized DaoFactory getInstance() {
        if (INSTANCE == null) {
            Config config = ConfigFactory.getInstance();

            // @TODO Rebase to get inMemoryDao
            if ("memory".equals(config.getJdbcDriverClass())) {
                log.info("Now using dev profile: InMemory");
                INSTANCE = InMemoryDaoFactory.getInstance();
            } else {
                INSTANCE = new JdbcDaoFactory();
                log.info("Now using prod profile: JDCB");
            }
        }

        return INSTANCE;
    }

    public abstract CarListingDao getCarListingDao();

    public abstract UserDao getUserDao();

}
