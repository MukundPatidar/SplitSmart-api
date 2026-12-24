package com.splitsmart.splitsmart_api.modules.group.repository;

import com.splitsmart.splitsmart_api.modules.group.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GroupRepository extends JpaRepository<Group, Long> {
    List<Group> findByCreatedById(Long userId);

    @Query("""
        SELECT DISTINCT g
        FROM Group g
        LEFT JOIN g.members gm
        WHERE g.createdBy.id = :userId
           OR gm.user.id = :userId
    """)
    List<Group> findAllUserGroups(@Param("userId") Long userId);
}
