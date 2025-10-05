package com.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.entity.AlumniDetails;
import com.entity.Role;

@Repository
public interface UserRepository extends JpaRepository<AlumniDetails, Integer> {

	Optional<AlumniDetails> findByEmail(String email);


	Optional<AlumniDetails> findById(int id);


	boolean existsByEmail(String email);

}
