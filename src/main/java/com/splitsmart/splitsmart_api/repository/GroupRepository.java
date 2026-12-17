package com.splitsmart.splitsmart_api.repository;

import com.splitsmart.splitsmart_api.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GroupRepository extends JpaRepository<Group, Long> {
    List<Group> findByCreatedById(Long userId);
}
