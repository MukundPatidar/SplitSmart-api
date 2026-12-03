package com.splitsmart.splitsmart_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.splitsmart.splitsmart_api.entity.Group;

public interface GroupRepository extends JpaRepository<Group, Long> {
}
