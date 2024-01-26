package edu.bbte.idde.keim2152.backend.repository.jdbc;

import com.zaxxer.hikari.HikariDataSource;
import edu.bbte.idde.keim2152.backend.dto.IncomingUserBatchDto;
import edu.bbte.idde.keim2152.backend.dto.IncomingUserDto;
import edu.bbte.idde.keim2152.backend.model.User;
import edu.bbte.idde.keim2152.backend.repository.RepositoryException;
import edu.bbte.idde.keim2152.backend.repository.UserDao;
import lombok.extern.slf4j.Slf4j;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class JdbcUserDao implements UserDao {
    HikariDataSource dataSource = ConnectionManager.getDataSource();

    @Override
    public User create(User user) {

        log.info("Creating user:" + user.toString());
        try (Connection connection = dataSource. getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "INSERT INTO users(full_name,email) VALUES(?, ?);", Statement.RETURN_GENERATED_KEYS
            );

            preparedStatement.setString(1, user.getFullName());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.executeUpdate();

            ResultSet resultSet = preparedStatement.getGeneratedKeys();
            if (resultSet.next()) {
                user.setId(resultSet.getLong("id"));
            }
            log.info("User Inserted Successfully: " + user);
            return user;

        } catch (SQLException e) {
            String exceptionMsg = "Insertion Failed: " + e.getMessage();
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public User update(User user) {
        log.info("Updating user with id:" + user.getId() + " to "  + user);
        try (Connection connection = dataSource. getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "UPDATE users SET full_name = ?, email = ? WHERE id = ?;", Statement.RETURN_GENERATED_KEYS
            );

            preparedStatement.setString(1, user.getFullName());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.setLong(3, user.getId());
            preparedStatement.executeUpdate();

            log.info("User Updated Successfully: " + user);

        } catch (SQLException e) {
            String exceptionMsg = "Update Failed: " + e.getMessage();
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
        return user;
    }

    @Override
    public void delete(User user) {
        log.info("Deleting user with id: " + user.getId());
        try (Connection connection = dataSource. getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "DELETE FROM users WHERE id = ?;", Statement.RETURN_GENERATED_KEYS
            );

            preparedStatement.setLong(1, user.getId());
            preparedStatement.executeUpdate();

            log.info("User Deleted Successfully: " + user);

        } catch (SQLException e) {
            log.error("Deletion Failed: " + e.getMessage());
        }
    }

    @Override
    public User findById(Long id) {
        log.info("Selecting user with id: " + id);
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT id, full_name, email FROM users WHERE id = ?"
            );

            preparedStatement.setLong(1, id);
            ResultSet result = preparedStatement.executeQuery();
            log.info(String.valueOf(result));

            ResultSet resultSet = preparedStatement.getResultSet();
            if (resultSet.next()) {
                User foundUser = new User();
                foundUser.setId(resultSet.getLong(1));
                foundUser.setFullName(resultSet.getString("full_name"));
                foundUser.setEmail(resultSet.getString("email"));
                log.info("User Found Successfully: " + foundUser);
                return foundUser;
            }

        } catch (SQLException e) {
            String exceptionMsg = "Finding User Failed: " + e.getMessage();
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }

        return null;
    }

    @Override
    public List<User> findAll() {
        log.info("Selecting all users!");

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT id, full_name, email FROM users"
            );
            ResultSet result = preparedStatement.executeQuery();
            log.info(String.valueOf(result));

            List<User> userList = new ArrayList<>();
            ResultSet resultSet = preparedStatement.getResultSet();
            while (resultSet.next()) {
                User nextUser = new User();
                nextUser.setId(resultSet.getLong(1));
                nextUser.setFullName(resultSet.getString(2));
                nextUser.setEmail(resultSet.getString(3));
                userList.add(nextUser);
                log.info(nextUser.getFullName());
            }
            return userList;
        } catch (SQLException e) {
            String exceptionMsg = "Finding Users Failed: " + e.getMessage();
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public List<User> findByEmail(String email) {
        log.info("Selecting user with email: " + email);
        try (Connection connection = dataSource. getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT id, full_name, email FROM users WHERE email = ?"
            );

            preparedStatement.setString(1, email);
            ResultSet result = preparedStatement.executeQuery();
            log.info(String.valueOf(result));

            List<User> userList = new ArrayList<>();
            ResultSet resultSet = preparedStatement.getResultSet();
            while (resultSet.next()) {
                userList.add(mapResultSetToUser(resultSet));
            }
            return userList;

        } catch (SQLException e) {
            String exceptionMsg = "Finding User Failed: " + e.getMessage();
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    @Override
    public void createBatch(IncomingUserBatchDto userBatchDto) {
        log.info("Creating user batch:" + userBatchDto.toString());
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement pstmt = connection.prepareStatement("INSERT INTO users(full_name,email) VALUES(?, ?);");
            for (var dto : userBatchDto.getUserBatch()) {
                pstmt.setString(1, dto.getFullName());
                pstmt.setString(2, dto.getEmail());
                pstmt.addBatch();
            }
            int[] updateCounts = pstmt.executeBatch();

        } catch (SQLException e) {
            String exceptionMsg = "Insertion Failed: " + e.getMessage();
            log.error(exceptionMsg);
            throw new RepositoryException(exceptionMsg);
        }
    }

    private User mapResultSetToUser(ResultSet resultSet)
        throws SQLException {
        User nextUser = new User();
        nextUser.setId(resultSet.getLong(1));
        nextUser.setFullName(resultSet.getString(2));
        nextUser.setEmail(resultSet.getString(3));
        return nextUser;
    }
}
