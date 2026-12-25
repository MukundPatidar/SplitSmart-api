package com.splitsmart.splitsmart_api.modules.group_member.service;

import com.splitsmart.splitsmart_api.exception.DuplicateResourceException;
import com.splitsmart.splitsmart_api.modules.group.entity.Group;
import com.splitsmart.splitsmart_api.modules.group.repository.GroupRepository;
import com.splitsmart.splitsmart_api.modules.group_member.dto.request.GroupMemberRequest;
import com.splitsmart.splitsmart_api.modules.group_member.entity.GroupMember;
import com.splitsmart.splitsmart_api.modules.group_member.repository.GroupMemberRepository;
import com.splitsmart.splitsmart_api.modules.user.entity.User;
import com.splitsmart.splitsmart_api.modules.user.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class GroupMemberService {

	private final GroupMemberRepository groupMemberRepository;
	private final GroupRepository groupRepository;
	private final UserService userService;

	public GroupMemberService(GroupMemberRepository groupMemberRepository, UserService userService, GroupRepository groupRepository) {
		this.groupMemberRepository = groupMemberRepository;
		this.userService = userService;
		this.groupRepository = groupRepository;
	}

	@Transactional
	public GroupMember createGroupMember(GroupMemberRequest request) {
		Group groupRef = groupRepository.getReferenceById(request.groupId());
		User userRef = userService.getUserRefById(request.userId());

		boolean exists = isExists(request.groupId(), request.userId());
		if (exists) throw new DuplicateResourceException("This member already exists in this group");

		GroupMember groupMember = new GroupMember();
		groupMember.setGroup(groupRef);
		groupMember.setUser(userRef);
		groupMember.setRole(request.role());
		groupMember.setAddedBy(userService.getLoggedUserRef());
		groupMember.setActive(true);

		return groupMemberRepository.save(groupMember);
	}

	public boolean isExists(Long groupId, Long userId) {
		return groupMemberRepository.existsByGroupIdAndUserId(groupId, userId);
	}
}
