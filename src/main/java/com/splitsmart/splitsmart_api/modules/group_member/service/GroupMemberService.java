package com.splitsmart.splitsmart_api.modules.group_member.service;

import com.splitsmart.splitsmart_api.exception.DuplicateResourceException;
import com.splitsmart.splitsmart_api.modules.group.entity.Group;
import com.splitsmart.splitsmart_api.modules.group_member.dto.request.GroupMemberRequest;
import com.splitsmart.splitsmart_api.modules.group_member.entity.GroupMember;
import com.splitsmart.splitsmart_api.modules.group_member.repository.GroupMemberRepository;
import com.splitsmart.splitsmart_api.modules.user.entity.User;
import com.splitsmart.splitsmart_api.modules.user.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class GroupMemberService {

	private final GroupMemberRepository groupMemberRepository;
	private final UserService userService;

	public GroupMemberService(GroupMemberRepository groupMemberRepository, UserService userService) {
		this.groupMemberRepository = groupMemberRepository;
		this.userService = userService;
	}

	public GroupMember createGroupMember(GroupMemberRequest request) {
		Group group = groupService.getGroup(request.groupId());
		User user = userService.getUserById(request.userId());

		boolean exists = groupMemberRepository.existsByGroupIdAndUserId(request.groupId(), request.userId());
		if (exists) throw new DuplicateResourceException("This member already exists in this group");

		GroupMember groupMember = new GroupMember();
		groupMember.setGroup(group);
		groupMember.setUser(user);
		groupMember.setRole(request.role());
		groupMember.setAddedBy(userService.getLoggedinUser());
		groupMember.setActive(true);

		return groupMemberRepository.save(groupMember);
	}
}
