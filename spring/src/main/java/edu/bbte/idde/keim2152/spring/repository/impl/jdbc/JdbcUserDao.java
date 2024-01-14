package edu.bbte.idde.keim2152.spring.repository.impl.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.sql.DataSource;

import org.hibernate.proxy.EntityNotFoundDelegate;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import edu.bbte.idde.keim2152.spring.model.domain.CarListing;
import edu.bbte.idde.keim2152.spring.model.domain.User;
import edu.bbte.idde.keim2152.spring.repository.UserDao;
import edu.bbte.idde.keim2152.spring.repository.exception.EntityNotFoundException;
import edu.bbte.idde.keim2152.spring.repository.exception.RepositoryException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
@Profile({"prod"})
@RequiredArgsConstructor
public class JdbcUserDao implements UserDao {
    private final DataSource dataSource;

    

    @Override
    public User create(User user) {
        String query = "INSERT INTO users(full_name, email)"
                            + "VALUES (?, ?);";

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    query,
                    Statement.RETURN_GENERATED_KEYS
            );
            preparedStatement.setString(1, user.getFullName());
            preparedStatement.setString(2, user.getEmail());

            preparedStatement.executeUpdate();

            try (ResultSet resultSet = preparedStatement.getGeneratedKeys()) {
                if (resultSet.next()) {
                    Long generatedId = resultSet.getLong("id");
                    user.setId(generatedId);
                    log.info("User Repository: " + user + "generatedID" + generatedId);
                    return user;
                }
                throw new RepositoryException("Error creating user!");
            }

        } catch (SQLException e) {
            String exceptionMsg = "Insertion Failed: " + e.getMessage();
            log.trace(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public User update(User user) {
        String query = "UPDATE users SET full_name = ?, email = ?;";

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    query,
                    Statement.RETURN_GENERATED_KEYS
            );

            preparedStatement.setString(1, user.getFullName());
            preparedStatement.setString(2, user.getEmail());
            
            int recordsUpdated = preparedStatement.executeUpdate();
            if (recordsUpdated == 0) {
                throw new RepositoryException("Error updating user!");
            }

            log.info("User Updated Successfully: " + user);
            return user;

        } catch (SQLException e) {
            String exceptionMsg = "Update Failed: " + e.getMessage();
            log.trace(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public void delete(User user) {
        String query = "DELETE FROM users WHERE id = ?;";
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    query,
                    Statement.RETURN_GENERATED_KEYS
            );

            preparedStatement.setLong(1, user.getId());
            int recordsDeleted = preparedStatement.executeUpdate();
            if (recordsDeleted == 0) {
                throw new RepositoryException("Error deleting user!");
            }

            log.info("User Deleted Successfully with id: " + user.getId());

        } catch (SQLException e) {
            String exceptionMsg = "Deletion Failed: " + e.getMessage();
            log.trace(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public User findById(Long id) {
        String query = "SELECT * FROM users WHERE id = ?";

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    query
            );

            preparedStatement.setLong(1, id);
            ResultSet result = preparedStatement.executeQuery();
            log.info(String.valueOf(result));

            ResultSet resultSet = preparedStatement.getResultSet();
            if (resultSet.next()) {
                return mapResultSetToUser(resultSet);
            }

        } catch (SQLException e) {
            String exceptionMsg = "Finding User Failed: " + e.getMessage();
            log.trace(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
        return null;
    }

    @Override
    public Collection<User> findAll() {
        String query = "SELECT * from users";

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    query
            );
            ResultSet result = preparedStatement.executeQuery();
            log.info(String.valueOf(result));

            List<User> users = new ArrayList<>();
            ResultSet resultSet = preparedStatement.getResultSet();
            while (resultSet.next()) {
                users.add(mapResultSetToUser(resultSet));
            }
            return users;
        } catch (SQLException e) {
            String exceptionMsg = "Finding Users Failed: " + e.getMessage();
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public User findByEmail(String email) {
        String query = "SELECT * from users WHERE email = ?";

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    query
            );

            preparedStatement.setString(1, email);
            ResultSet result = preparedStatement.executeQuery();
            log.info(String.valueOf(result));

            List<User> users = new ArrayList<>();
            ResultSet resultSet = preparedStatement.getResultSet();
            while (resultSet.next()) {
                users.add(mapResultSetToUser(resultSet));
            }
            if (users.size() < 1) {
                throw new EntityNotFoundException("Error finding user!");
            }

            return users.get(0);
        } catch (SQLException e) {
            String exceptionMsg = "Finding Users Failed: " + e.getMessage();
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    private User mapResultSetToUser(ResultSet resultSet) throws SQLException {
        User user = new User();
        user.setId(resultSet.getLong("id"));
        user.setEmail(resultSet.getString("email"));
        user.setFullName(resultSet.getString("full_name"));
        return user;
    }
    
}
