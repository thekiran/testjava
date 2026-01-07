package com.example.demo.repository;

import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public class UserRepository {
    public interface UserRepositoryInterface extends JpaRepository<User,Integer> {

    }
}
