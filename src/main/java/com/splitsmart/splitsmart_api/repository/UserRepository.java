package com.splitsmart.splitsmart_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.splitsmart.splitsmart_api.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByMobileNo(String mobileNo);
}