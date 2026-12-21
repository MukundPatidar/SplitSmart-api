package com.splitsmart.splitsmart_api.service;

import com.splitsmart.splitsmart_api.dto.GroupRequest;
import com.splitsmart.splitsmart_api.dto.GroupResponse;
import com.splitsmart.splitsmart_api.entity.Group;
import com.splitsmart.splitsmart_api.entity.GroupMember;
import com.splitsmart.splitsmart_api.entity.User;
import com.splitsmart.splitsmart_api.exception.DuplicateResourceException;
import com.splitsmart.splitsmart_api.exception.ResourceNotFoundException;
import com.splitsmart.splitsmart_api.repository.GroupMemberRepository;
import com.splitsmart.splitsmart_api.repository.GroupRepository;
import com.splitsmart.splitsmart_api.utils.enums.GroupRole;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class GroupService {

    private final GroupRepository groupRepository;
    private final GroupMemberRepository groupMemberRepository;

    public GroupService(GroupRepository groupRepository, GroupMemberRepository groupMemberRepository) {
        this.groupRepository = groupRepository;
        this.groupMemberRepository = groupMemberRepository;
    }

    @Transactional
    public GroupResponse createGroup(GroupRequest request, User user) {

        Group group = new Group();
        group.setName(request.name());
        group.setDescription(request.description());
        group.setCreatedBy(user);
        group.setArchived(false);

        group = groupRepository.save(group);

        GroupMember member = createGroupMember(group, user, GroupRole.ADMIN, user);
        List<GroupMember> members = group.getMembers();
        if (members == null) members = new ArrayList<>();
        members.add(member);

        return GroupResponse.fromGroup(group);
    }

    public List<GroupResponse> getAllGroups(Long userId) {
        return GroupResponse.fromGroups(groupRepository.findAllUserGroups(userId));
    }

    public GroupResponse getGroup(Long groupId) {
        final Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new ResourceNotFoundException("There is no group of this id: " + groupId));

        return GroupResponse.fromGroup(group);
    }

    private GroupMember createGroupMember(Group group, User user, GroupRole role, User addedBy) {
        final GroupMember newMember = new GroupMember();
        newMember.setGroup(group);
        newMember.setUser(user);
        newMember.setRole(role);
        newMember.setAddedBy(addedBy);

        return groupMemberRepository.save(newMember);
    }
}
