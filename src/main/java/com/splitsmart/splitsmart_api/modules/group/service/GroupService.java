package com.splitsmart.splitsmart_api.modules.group.service;

import com.splitsmart.splitsmart_api.exception.ResourceNotFoundException;
import com.splitsmart.splitsmart_api.modules.group.dto.request.GroupRequest;
import com.splitsmart.splitsmart_api.modules.group.entity.Group;
import com.splitsmart.splitsmart_api.modules.group.repository.GroupRepository;
import com.splitsmart.splitsmart_api.modules.group_member.dto.request.GroupMemberRequest;
import com.splitsmart.splitsmart_api.modules.group_member.service.GroupMemberService;
import com.splitsmart.splitsmart_api.modules.user.entity.User;
import com.splitsmart.splitsmart_api.modules.user.service.UserService;
import com.splitsmart.splitsmart_api.security.CurrentUser;
import com.splitsmart.splitsmart_api.utils.enums.GroupRole;
import jakarta.transaction.Transactional;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupService {

	private final GroupRepository groupRepository;
	private final GroupMemberService groupMemberService;
	private final CurrentUser currentUser;
	private final UserService userService;

	public GroupService(
			GroupRepository groupRepository,
			GroupMemberService groupMemberService,
			CurrentUser currentUser,
			UserService userService
	) {
		this.groupRepository = groupRepository;
		this.groupMemberService = groupMemberService;
		this.currentUser = currentUser;
		this.userService = userService;
	}

	@Transactional
	public Group createGroup(GroupRequest request) {
		User userRef = userService.getLoggedUserRef();

		Group group = new Group();
		group.setName(request.name());
		group.setDescription(request.description());
		group.setCreatedBy(userRef);
		group.setArchived(false);

		group = groupRepository.save(group);

		GroupMemberRequest groupMemberRequest = new GroupMemberRequest(
				group.getId(),
				userRef.getId(),
				GroupRole.ADMIN
		);

		groupMemberService.createGroupMember(groupMemberRequest);

		return group;
	}

	public List<Group> getAllGroups() {
		return groupRepository.findAllUserGroups(currentUser.getUserId());
	}

	public Group getGroup(Long groupId) {
		Long userId = currentUser.getUserId();
		boolean isMember = groupMemberService.isExists(groupId, userId);

		if (!isMember)
			throw new AccessDeniedException("You are not authorized to access this group");

		return groupRepository.findById(groupId).orElseThrow(
				() -> new ResourceNotFoundException("There is no group of this id: " + groupId)
		);
	}
}
