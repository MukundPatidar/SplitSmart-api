package com.splitsmart.splitsmart_api.service;

import com.splitsmart.splitsmart_api.dto.GroupRequest;
import com.splitsmart.splitsmart_api.dto.GroupResponse;
import com.splitsmart.splitsmart_api.entity.Group;
import com.splitsmart.splitsmart_api.entity.User;
import com.splitsmart.splitsmart_api.repository.GroupRepository;
import com.splitsmart.splitsmart_api.security.CurrentUser;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupService {

    private final GroupRepository groupRepository;

    public GroupService(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    public GroupResponse createGroup(GroupRequest request, User user) {

        final Group group = new Group();
        group.setName(request.name());
        group.setDescription(request.description());
        group.setCreatedBy(user);
        group.setArchived(false);

        return GroupResponse.fromGroup(groupRepository.save(group));
    }

    public List<GroupResponse> getAllGroups(Long userId) {
        return groupRepository.findByCreatedById(userId)
                .stream().map(GroupResponse::fromGroup).toList();
    }
}
