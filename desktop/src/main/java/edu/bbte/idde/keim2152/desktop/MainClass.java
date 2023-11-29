package edu.bbte.idde.keim2152.desktop;

import edu.bbte.idde.keim2152.backend.repository.DaoFactory;
import edu.bbte.idde.keim2152.backend.repository.UserDao;

public class MainClass {
    public static void main(String[] args) {
        DaoFactory daoFactory = DaoFactory.getInstance();
        UserDao userDao = daoFactory.getUserDao();

        userDao.findById(5L);
        userDao.findByEmail("testemail");
        userDao.findAll();


    }
}
