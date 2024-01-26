package edu.bbte.idde.keim2152.backend.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
public class ConfigFactory {
    private static Config config;

    static {
        String profile = System.getenv("profile");
        if (profile == null) {
            log.warn("No profile selected!");
            profile = "prod";
        }
        log.info("DOTENV Loading Profile: " + profile);

        String configFile = "/application-" + profile + ".yaml";

        try (var inputStream = ConfigFactory.class.getResourceAsStream(configFile)) {
            if ("prod".equals(profile)) {
                ObjectMapper objectMapper = new ObjectMapper(new YAMLFactory());
                config = objectMapper.readValue(inputStream, Config.class);
            } else {
                config = new Config();
                config.setJdbcDriverClass("memory");
            }
            log.info("Read config: {}", config);
        } catch (IOException e) {
            log.error("Config load failed.", e);
        }
    }

    public static Config getInstance() {
        return config;
    }
}

