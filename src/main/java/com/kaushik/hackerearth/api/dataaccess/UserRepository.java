package com.kaushik.hackerearth.api.dataaccess;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.kaushik.hackerearth.api.dataaccess.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{
	
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public User findByEmail(String emailId);

}
