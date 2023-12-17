package edu.bbte.idde.keim2152.spring.repository.impl.jdbc;

import com.zaxxer.hikari.HikariDataSource;
import edu.bbte.idde.keim2152.spring.model.domain.CarListing;
import edu.bbte.idde.keim2152.spring.repository.CarListingDao;
import edu.bbte.idde.keim2152.spring.repository.exception.RepositoryException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

@Slf4j
@Repository
@Profile({"prod"})
@RequiredArgsConstructor
public class JdbcCarListingDao implements CarListingDao {
    private final DataSource dataSource;

    @Override
    public CarListing create(CarListing carListing) {
        String query = "INSERT INTO cars(make, model, price, mileage, year_of_manufacture, phone_number, user_id) "
                            + "VALUES (?, ?, ?, ?, ?, ?, ?);";

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    query,
                    Statement.RETURN_GENERATED_KEYS
            );
            preparedStatement.setString(1, carListing.getMake());
            preparedStatement.setString(2, carListing.getModel());
            preparedStatement.setFloat(3, carListing.getPrice());
            preparedStatement.setInt(4, carListing.getMileage());
            preparedStatement.setInt(5, carListing.getYearOfManufacture());
            preparedStatement.setString(6, carListing.getPhoneNumber());

            preparedStatement.executeUpdate();

            try (ResultSet resultSet = preparedStatement.getGeneratedKeys()) {
                if (resultSet.next()) {
                    Long generatedId = resultSet.getLong(1);
                    carListing.setId(generatedId);
                    return carListing;
                }
                throw new RepositoryException("Error creating car listing!");
            }

        } catch (SQLException e) {
            String exceptionMsg = "Insertion Failed: " + e.getMessage();
            log.trace(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public CarListing update(CarListing carListing) {
        String query = "UPDATE cars SET make = ?, model = ?, price = ?, mileage = ?, "
                            + "year_of_manufacture = ?, phone_number = ? WHERE id = ?;";

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    query,
                    Statement.RETURN_GENERATED_KEYS
            );

            preparedStatement.setString(1, carListing.getMake());
            preparedStatement.setString(2, carListing.getModel());
            preparedStatement.setFloat(3, carListing.getPrice());
            preparedStatement.setInt(4, carListing.getMileage());
            preparedStatement.setInt(5, carListing.getYearOfManufacture());
            preparedStatement.setString(6, carListing.getPhoneNumber());
            preparedStatement.setLong(7, carListing.getId());
            
            int recordsUpdated = preparedStatement.executeUpdate();
            if (recordsUpdated == 0) {
                throw new RepositoryException("Error updating car listing!");
            }

            log.info("Car Listing Updated Successfully: " + carListing);
            return carListing;

        } catch (SQLException e) {
            String exceptionMsg = "Update Failed: " + e.getMessage();
            log.trace(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public void delete(CarListing carListing) {
        String query = "DELETE FROM cars WHERE id = ?;";
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    query,
                    Statement.RETURN_GENERATED_KEYS
            );

            preparedStatement.setLong(1, carListing.getId());
            int recordsDeleted = preparedStatement.executeUpdate();
            if (recordsDeleted == 0) {
                throw new RepositoryException("Error deleting car listing!");
            }

            log.info("Car Listing Deleted Successfully with id: " + carListing.getId());

        } catch (SQLException e) {
            String exceptionMsg = "Deletion Failed: " + e.getMessage();
            log.trace(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public CarListing findById(Long id) {
        String query = "SELECT * FROM cars WHERE id = ?";

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    query
            );

            preparedStatement.setLong(1, id);
            ResultSet result = preparedStatement.executeQuery();
            log.info(String.valueOf(result));

            ResultSet resultSet = preparedStatement.getResultSet();
            if (resultSet.next()) {
                return mapResultSetToCarListing(resultSet);
            }

        } catch (SQLException e) {
            String exceptionMsg = "Finding Car Listing Failed: " + e.getMessage();
            log.trace(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
        return null;
    }

    @Override
    public Collection<CarListing> findByMake(String make) {

        String query = "SELECT * FROM cars WHERE make = ?";
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    query
            );

            preparedStatement.setString(1, make);
            ResultSet result = preparedStatement.executeQuery();
            log.info(String.valueOf(result));

            List<CarListing> carListings = new ArrayList<>();
            ResultSet resultSet = preparedStatement.getResultSet();
            while (resultSet.next()) {
                carListings.add(mapResultSetToCarListing(resultSet));
            }
            carListings.forEach(carListing -> log.info(String.valueOf(carListing)));
            return carListings;

        } catch (SQLException e) {
            String exceptionMsg = "Finding Car Listings by Make Failed: " + e.getMessage();
            log.trace(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public Collection<CarListing> findAll() {
        String query = "SELECT * from cars";

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    query
            );
            ResultSet result = preparedStatement.executeQuery();
            log.info(String.valueOf(result));

            List<CarListing> carListings = new ArrayList<>();
            ResultSet resultSet = preparedStatement.getResultSet();
            while (resultSet.next()) {
                carListings.add(mapResultSetToCarListing(resultSet));
            }
            return carListings;
        } catch (SQLException e) {
            String exceptionMsg = "Finding Car Listings Failed: " + e.getMessage();
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    private CarListing mapResultSetToCarListing(ResultSet resultSet) throws SQLException {
        CarListing carListing = new CarListing();
        carListing.setId(resultSet.getLong("id"));
        carListing.setMake(resultSet.getString("make"));
        carListing.setModel(resultSet.getString("model"));
        carListing.setPrice(resultSet.getFloat("price"));
        carListing.setMileage(resultSet.getInt("mileage"));
        carListing.setYearOfManufacture(resultSet.getInt("year_of_manufacture"));
        carListing.setPhoneNumber(resultSet.getString("phone_number"));
        return carListing;
    }
}
