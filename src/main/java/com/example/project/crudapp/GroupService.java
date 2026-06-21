package com.example.project.crudapp;

public interface GroupService {

	String createGroup(GroupDto groupDTO);

	GroupDto getGroup(Long id);

	String deleteGroup(Long id);

	String updateGroup(Long id, GroupDto groupDTO);

}
