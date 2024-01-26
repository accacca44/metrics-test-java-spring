package edu.bbte.idde.keim2152.backend.repository;

import edu.bbte.idde.keim2152.backend.dto.IncomingUserBatchDto;
import edu.bbte.idde.keim2152.backend.model.User;

import java.util.List;

public interface UserDao extends AbstractDao<User> {
    List<User> findByEmail(String email);

    void createBatch(IncomingUserBatchDto userBatchDto);

}
