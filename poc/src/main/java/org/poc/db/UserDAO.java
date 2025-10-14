package org.poc.db;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.poc.core.User;

import java.util.Optional;

@RegisterBeanMapper(User.class)
public interface UserDAO {
    @SqlUpdate("CREATE TABLE IF NOT EXISTS USERS (" +
            "ID INT AUTO_INCREMENT PRIMARY KEY, " +
            "NAME VARCHAR(100) NOT NULL)")
    void createTable();

    @SqlUpdate("INSERT INTO USERS (NAME) VALUES (:name)")
    void addUser(@Bind("name") String name);

    @SqlUpdate("DELETE FROM USERS WHERE NAME = :name")
    void deleteUserByName(@Bind("name") String name);

    @SqlQuery("SELECT * FROM USERS WHERE ID = :id")
    Optional<User> getUserById(@Bind("id") int id);

    @SqlQuery("SELECT * FROM USERS WHERE NAME = :name")
    Optional<User> getUserByName(@Bind("name") String name);
}
