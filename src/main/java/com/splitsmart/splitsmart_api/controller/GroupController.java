package com.splitsmart.splitsmart_api.controller;

import com.splitsmart.splitsmart_api.dto.GroupRequest;
import com.splitsmart.splitsmart_api.dto.GroupResponse;
import com.splitsmart.splitsmart_api.security.CurrentUser;
import com.splitsmart.splitsmart_api.service.GroupService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    private final GroupService groupService;
    private final CurrentUser currentUser;

    public GroupController(GroupService groupService, CurrentUser currentUser) {
        this.groupService = groupService;
        this.currentUser = currentUser;
    }

    @PostMapping
    public ResponseEntity<GroupResponse> createGroup(@Valid @RequestBody GroupRequest groupRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                groupService.createGroup(groupRequest, currentUser.getUser())
        );
    }

    @GetMapping
    public ResponseEntity<List<GroupResponse>> getGroups() {
        return ResponseEntity.ok(groupService.getAllGroups(currentUser.getUserId()));
    }

    @GetMapping("/{group_id}")
    public ResponseEntity<GroupResponse> getGroup(@PathVariable("group_id") Long groupId) {
        return ResponseEntity.ok(groupService.getGroup(groupId));
    }
}
