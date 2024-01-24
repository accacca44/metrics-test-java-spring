package edu.bbte.idde.keim2152.spring.tasks;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.keim2152.spring.model.domain.CarListing;
import edu.bbte.idde.keim2152.spring.model.domain.User;
import edu.bbte.idde.keim2152.spring.repository.impl.jpa.JpaUserDao;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.dao.DataAccessException;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.beans.factory.annotation.Value;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.OptionalDouble;

@Configuration
@EnableScheduling
@RequiredArgsConstructor
@Slf4j
public class StatisticsTask {
    private final JpaUserDao userDao;

    @Value("${statistics}")
    Boolean doStatistics;

    @Scheduled(fixedDelay = 2000)
    public void createStatistics() {

        if(!doStatistics) {
            return;
        }

        ObjectMapper objectMapper = new ObjectMapper();
        try {
            List<User> users = userDao.findAll();

            // For each user get how many car listings they have
            users.forEach(user -> {
                if (! user.getCarListings().isEmpty()) {
                    String name = user.getFullName();
                    Double totalValue = user.getCarListings().stream().mapToDouble(CarListing::getPrice).sum();
                    OptionalDouble average = user.getCarListings().stream()
                            .mapToDouble(CarListing::getPrice)
                            .average();

                    Double avgResult = average.isPresent() ? average.getAsDouble() : 0.0;

                    // Save the statistics with the current time;
                    Statistics statistics = new Statistics(name, totalValue, avgResult);
                    writeStatisticsToFile(statistics, objectMapper);
                }
            });
            log.info("Statistics Created!");
        } catch (DataAccessException e) {
            log.error("Error creating statistics" + e.getMessage());
        }
    }

    private void writeStatisticsToFile(Statistics statistics, ObjectMapper objectMapper) {
        try {
            String statisticsFilePath = "statistics.json";
            File statisticsFile = new File(statisticsFilePath);

            // If the file does not exist, create a new one
            if (!statisticsFile.exists()) {
                if (statisticsFile.createNewFile()) {
                    log.info("Statistics file created at: " + statisticsFilePath);
                } else {
                    log.error("Unable to create statistics file at: " + statisticsFilePath);
                    return;
                }
            }

            try (FileWriter fileWriter = new FileWriter(statisticsFile, true)) {
                objectMapper.writerWithDefaultPrettyPrinter().writeValue(fileWriter, statistics);
            }
        } catch (IOException e) {
            log.error("Error writing statistics to file: " + e.getMessage());
        }
    }
}
