package com.smart.contact_manager.dao;

import com.smart.contact_manager.entities.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;

@Component
public interface UserRepository extends CrudRepository<User, Integer> {

    @Query("select u from User u where u.email = :email")
//    @Query(value = "SELECT * FROM user WHERE email = : email",  nativeQuery = true)
    public User getUserByEmail(@Param("email") String email);
}
