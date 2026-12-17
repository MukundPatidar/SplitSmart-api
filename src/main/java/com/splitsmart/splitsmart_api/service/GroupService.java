package com.splitsmart.splitsmart_api.service;

import com.splitsmart.splitsmart_api.dto.GroupRequest;
import com.splitsmart.splitsmart_api.dto.GroupResponse;
import com.splitsmart.splitsmart_api.entity.Group;
import com.splitsmart.splitsmart_api.repository.GroupRepository;
import com.splitsmart.splitsmart_api.security.CurrentUser;
import org.springframework.stereotype.Service;

@Service
public class GroupService {

    private final GroupRepository groupRepository;
    private final CurrentUser currentUser;

    public GroupService(GroupRepository groupRepository, CurrentUser currentUser) {
        this.groupRepository = groupRepository;
        this.currentUser = currentUser;
    }

    public GroupResponse createGroup(GroupRequest request) {
        return null;
    }
}
