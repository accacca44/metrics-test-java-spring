package edu.bbte.idde.keim2152.backend.repository;

import edu.bbte.idde.keim2152.backend.config.Config;
import edu.bbte.idde.keim2152.backend.config.ConfigFactory;
import edu.bbte.idde.keim2152.backend.repository.jdbc.JdbcDaoFactory;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class DaoFactory {
    private static DaoFactory INSTANCE;

    public static  synchronized DaoFactory getInstance() {
        if (INSTANCE == null) {
            Config config = ConfigFactory.getInstance();

            // @TODO Rebase to get inMemoryDao
            if (!config.getJdbcDriverClass().equals("memory")) {
                log.info("Now using prod profile");
                INSTANCE = new JdbcDaoFactory();
            } else {
                log.info("Now using dev profile");
                INSTANCE = new JdbcDaoFactory();
            }
        }

        return INSTANCE;
    }

    public abstract CarListingDao getCarListingDao();

    public abstract UserDao getUserDao();

}
