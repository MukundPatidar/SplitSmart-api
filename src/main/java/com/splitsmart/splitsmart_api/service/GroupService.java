package com.splitsmart.splitsmart_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.splitsmart.splitsmart_api.dto.GroupCreateRequest;
import com.splitsmart.splitsmart_api.dto.GroupResponse;
import com.splitsmart.splitsmart_api.dto.UserSummary;
import com.splitsmart.splitsmart_api.entity.Group;
import com.splitsmart.splitsmart_api.entity.User;
import com.splitsmart.splitsmart_api.exception.ResourceNotFoundException;
import com.splitsmart.splitsmart_api.repository.GroupRepository;
import com.splitsmart.splitsmart_api.repository.UserRepository;
import com.splitsmart.splitsmart_api.security.CurrentUser;

@Service
public class GroupService {

    private final GroupRepository groupRepository;
    private final UserRepository userRepository;
    private final CurrentUser currentUser;

    public GroupService(GroupRepository groupRepository, UserRepository userRepository, CurrentUser currentUser) {
        this.groupRepository = groupRepository;
        this.userRepository = userRepository;
        this.currentUser = currentUser;
    }

    public GroupResponse createGroup(GroupCreateRequest request) {
        final Long creatorUserId = currentUser.getUserId();

        final User creator = userRepository.findById(creatorUserId)
                .orElseThrow(() -> new ResourceNotFoundException("There no user of this ID: " + creatorUserId));

        final Group group = new Group();
        group.setName(request.name());
        group.setCreatedBy(creator);

        final Group savedGroup = groupRepository.save(group);

        return toResponse(savedGroup);
    }

    public GroupResponse getGroupById(Long id) {
        final Group group = groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("There no group of this ID: " + id));

        return toResponse(group);
    }

    public List<GroupResponse> getAllGroups() {
        return groupRepository.findAll().stream().map(this::toResponse).toList();
    }

    private GroupResponse toResponse(Group group) {
        final User creator = group.getCreatedBy();
        final UserSummary createdBy = new UserSummary(creator.getId(), creator.getName());

        return new GroupResponse(group.getId(), group.getName(), createdBy, group.getCreatedAt());
    }
}
