package com.kaushik.hackerearth.api.dataaccess;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kaushik.hackerearth.api.dataaccess.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{

}
