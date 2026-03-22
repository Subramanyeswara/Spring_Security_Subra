package com.example.Spring_security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Spring_security.entity.Users;

/*@Repository
public interface UserRepository extends JpaRepository<Users, Long> {

}
*/

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
	
	Users findByEmail(String email);

}