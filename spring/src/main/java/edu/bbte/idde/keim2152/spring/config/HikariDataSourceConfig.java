package edu.bbte.idde.keim2152.spring.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import lombok.extern.slf4j.Slf4j;

import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Slf4j
@ConditionalOnProperty(name = "spring.datasource.hikari.enabled", havingValue = "true", matchIfMissing = true)
@Profile({"prod", "!jpa"})
public class HikariDataSourceConfig {
    @Value("${spring.datasource.driver-class-name}")
    private String jdbcDriverClass;
    
    @Value("${spring.datasource.url}")
    private String jdbcUrl;
    
    @Value("${spring.datasource.username}")
    private String jdbcUsername;
    
    @Value("${spring.datasource.password}")
    private String jdbcPassword;
    
    @Value("${spring.datasource.hikari.maximum-pool-size}")
    private Integer jdbcPoolSize;
    

    @Bean
    @ConditionalOnProperty(name = "spring.datasource.hikari.enabled", havingValue = "true", matchIfMissing = true)
    public DataSource dataSource() {
        log.info("hikari loaded");
        HikariConfig config = new HikariConfig();
        config.setDriverClassName(jdbcDriverClass);
        config.setJdbcUrl(jdbcUrl);
        config.setUsername(jdbcUsername);
        config.setPassword(jdbcPassword);
        config.setMaximumPoolSize(jdbcPoolSize);

        return new HikariDataSource(config);
    }
}
