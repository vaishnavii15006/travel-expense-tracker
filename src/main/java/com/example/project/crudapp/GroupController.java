package com.example.project.crudapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(allowedHeaders = "*")
@RequestMapping("/api/groups")
public class GroupController {
    @Autowired
    private GroupService groupService;

    @PostMapping("/Create")
    public String createGroup(@RequestBody GroupDto groupDTO) {
        return groupService.createGroup(groupDTO);
    }

    @GetMapping("/get/{id}")
    public GroupDto getGroup(@PathVariable("id") Long id) {
        return groupService.getGroup(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteGroup(@PathVariable("id") Long id) {
        return groupService.deleteGroup(id);
    }

    @PutMapping("/update/{id}")
    public String updateGroup(@PathVariable("id") Long id, @RequestBody GroupDto groupDTO) {
        return groupService.updateGroup(id, groupDTO);
    }

}
