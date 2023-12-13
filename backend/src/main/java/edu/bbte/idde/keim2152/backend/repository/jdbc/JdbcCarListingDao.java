package edu.bbte.idde.keim2152.backend.repository.jdbc;

import com.zaxxer.hikari.HikariDataSource;
import edu.bbte.idde.keim2152.backend.model.CarListing;
import edu.bbte.idde.keim2152.backend.repository.CarListingDao;
import edu.bbte.idde.keim2152.backend.repository.RepositoryException;
import lombok.extern.slf4j.Slf4j;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Slf4j
public class JdbcCarListingDao implements CarListingDao {
    HikariDataSource dataSource = ConnectionManager.getDataSource();

    @Override
    public CarListing create(CarListing carListing) {
        log.info("Creating car listing: " + carListing.toString());
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "INSERT INTO cars(make, model, price, mileage, year_of_manufacture, phone_number, user_id) "
                            + "VALUES (?, ?, ?, ?, ?, ?, ?);",
                    Statement.RETURN_GENERATED_KEYS
            );

            preparedStatement.setString(1, carListing.getMake());
            preparedStatement.setString(2, carListing.getModel());
            preparedStatement.setFloat(3, carListing.getPrice());
            preparedStatement.setInt(4, carListing.getMileage());
            preparedStatement.setInt(5, carListing.getYearOfManufacture());
            preparedStatement.setString(6, carListing.getPhoneNumber());
            preparedStatement.setLong(7, carListing.getUserId());

            preparedStatement.executeUpdate();

            ResultSet resultSet = preparedStatement.getGeneratedKeys();
            CarListing newCarlisting = null;
            if (resultSet.next()) {
                newCarlisting = mapResultSetToCarListing(resultSet);
            }
            log.info("Car Listing Inserted Successfully: " + newCarlisting);
            return newCarlisting;

        } catch (SQLException e) {
            String exceptionMsg = "Insertion Failed: " + e.getMessage();
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public CarListing update(CarListing carListing) {
        log.info("Updating car listing with id: " + carListing.getId() + " to " + carListing);
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "UPDATE cars SET make = ?, model = ?, price = ?, mileage = ?, "
                            + "year_of_manufacture = ?, phone_number = ? WHERE id = ?;",
                    Statement.RETURN_GENERATED_KEYS
            );

            preparedStatement.setString(1, carListing.getMake());
            preparedStatement.setString(2, carListing.getModel());
            preparedStatement.setFloat(3, carListing.getPrice());
            preparedStatement.setInt(4, carListing.getMileage());
            preparedStatement.setInt(5, carListing.getYearOfManufacture());
            preparedStatement.setString(6, carListing.getPhoneNumber());
            preparedStatement.setLong(7, carListing.getId());
            preparedStatement.executeUpdate();

            log.info("Car Listing Updated Successfully: " + carListing);
            return carListing;

        } catch (SQLException e) {
            String exceptionMsg = "Update Failed: " + e.getMessage();
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public void delete(CarListing carListing) {
        log.info("Deleting car listing with id: " + carListing.getId());
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "DELETE FROM cars WHERE id = ?;",
                    Statement.RETURN_GENERATED_KEYS
            );

            preparedStatement.setLong(1, carListing.getId());
            preparedStatement.executeUpdate();

            log.info("Car Listing Deleted Successfully with id: " + carListing.getId());

        } catch (SQLException e) {
            String exceptionMsg = "Deletion Failed: " + e.getMessage();
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public CarListing findById(Long id) {
        log.info("Selecting car listing with id: " + id);
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT * FROM cars WHERE id = ?"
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
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
        return null;
    }

    @Override
    public Collection<CarListing> findByMake(String make) {
        log.info("Selecting car listings by make: " + make);
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT * FROM cars WHERE make = ?"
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
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public Collection<CarListing> findAll() {
        log.info("Selecting all car listings!");

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT * FROM cars"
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
        carListing.setUserId(resultSet.getLong("user_id"));
        return carListing;
    }

}
