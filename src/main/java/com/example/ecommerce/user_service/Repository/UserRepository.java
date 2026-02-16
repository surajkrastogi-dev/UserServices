package com.example.ecommerce.user_service.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ecommerce.user_service.Entity.UserDetails;

@Repository
public interface UserRepository extends JpaRepository<UserDetails, Long>{
	public Optional<UserDetails> findByUserId(Long id);
	public Optional<UserDetails> findByUserName(String userName);
}
