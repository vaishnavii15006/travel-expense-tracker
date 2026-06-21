package com.example.project.crudapp;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GroupServiceImpl implements GroupService {

    @Autowired
    private GroupRepo groupRepo;

	@Override
	public String createGroup(GroupDto groupDTO) {
        GroupEntity group = new GroupEntity();
        group.setGroupName(groupDTO.getGroupName());
        groupRepo.save(group);
        return "Group created successfully";
	}

	@Override
	public GroupDto getGroup(Long id) {
		Optional<GroupEntity> ge = groupRepo.findById(id);
		if(ge.isPresent()) {
			GroupEntity group = ge.get();
			GroupDto groupDTO = new GroupDto();
		    groupDTO.setGroupID(group.getGroupID());
		    groupDTO.setGroupName(group.getGroupName());
		    return groupDTO;
		}
		else {
			throw new RuntimeException("Data not found");
		}
	}

	@Override
	public String deleteGroup(Long id) {
        if (groupRepo.existsById(id)) {
            groupRepo.deleteById(id);
            return "Group deleted successfully";
        } else {
            return "Group not found";
        }
    }
	
	@Override
	public String updateGroup(Long id, GroupDto groupDTO) {
		Optional<GroupEntity> gee = groupRepo.findById(id);
		if(gee.isPresent()) {
			GroupEntity table1 = gee.get();
	        table1.setGroupName(groupDTO.getGroupName());
	        groupRepo.save(table1);
	        return "Group updated successfully";
		}        
		return "Data not found";
    }
}


