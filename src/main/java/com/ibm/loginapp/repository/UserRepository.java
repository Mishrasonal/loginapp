package com.ibm.loginapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ibm.loginapp.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmailIdAndPassword(String emailId, String password);

    User findByEmailId(String emailId);

    void deleteByEmailId(String emailId);
}
