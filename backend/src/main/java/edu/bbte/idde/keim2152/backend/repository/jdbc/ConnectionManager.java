package edu.bbte.idde.keim2152.backend.repository.jdbc;

import com.zaxxer.hikari.HikariDataSource;
import edu.bbte.idde.keim2152.backend.config.Config;
import edu.bbte.idde.keim2152.backend.config.ConfigFactory;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ConnectionManager {
    private static HikariDataSource dataSource;

    public static synchronized HikariDataSource getDataSource() {
        if (dataSource == null) {
            Config config = ConfigFactory.getInstance();
            log.info(String.valueOf(config));
            dataSource = new HikariDataSource();

            dataSource.setDriverClassName(config.getJdbcDriverClass());
            dataSource.setJdbcUrl(config.getJdbcDbUrl());
            dataSource.setMaximumPoolSize(config.getJdbcPoolSize());
            dataSource.setUsername(config.getJdbcUserName());
            dataSource.setPassword(config.getJdbcUserPassword());
        }
        return dataSource;
    }
}

