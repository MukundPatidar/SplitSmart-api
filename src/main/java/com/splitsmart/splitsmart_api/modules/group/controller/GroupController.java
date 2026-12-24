package com.splitsmart.splitsmart_api.modules.group.controller;

import com.splitsmart.splitsmart_api.modules.expense.dto.response.GroupResponse;
import com.splitsmart.splitsmart_api.modules.group.dto.request.GroupRequest;
import com.splitsmart.splitsmart_api.modules.group.service.GroupService;
import com.splitsmart.splitsmart_api.security.CurrentUser;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

	private final GroupService groupService;

	public GroupController(GroupService groupService, CurrentUser currentUser) {
		this.groupService = groupService;
	}

	@PostMapping
	public ResponseEntity<GroupResponse> createGroup(@Valid @RequestBody GroupRequest groupRequest) {
		return ResponseEntity.status(HttpStatus.CREATED).body(
				GroupResponse.fromGroup(
						groupService.createGroup(groupRequest)
				)
		);
	}

	@GetMapping
	public ResponseEntity<List<GroupResponse>> getGroups() {
		return ResponseEntity.ok(GroupResponse.fromGroups(groupService.getAllGroups()));
	}

	@GetMapping("/{group_id}")
	public ResponseEntity<GroupResponse> getGroup(@PathVariable("group_id") Long groupId) {
		return ResponseEntity.ok(
				GroupResponse.fromGroup(
						groupService.getGroup(groupId)
				)
		);
	}
}
