package com.example.project.crudapp;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
	
    @Autowired
    private UserRepo userRepo;


	@Override
	public String createUser(UserDto userDTO) {
        UserEntity user = new UserEntity();
        user.setName(userDTO.getName());
        user.setEmailID(userDTO.getEmailID());
        user.setPhoneNo(userDTO.getPhoneNo());
        userRepo.save(user);
        return "User created successfully";
	}

	@Override
	public UserDto getUser(Long id) {
		Optional<UserEntity> ue = userRepo.findById(id);
		if(ue.isPresent()) {
			UserEntity user = ue.get(); 
			UserDto userDTO = new UserDto();
			userDTO.setUserID(user.getUserID());
			userDTO.setName(user.getName());
			userDTO.setEmailID(user.getEmailID());
			userDTO.setPhoneNo(user.getPhoneNo());
			return userDTO;
		}
		else {
			throw new RuntimeException("Data not found");
		}
	}

	@Override
	public String deleteUser(Long id) {
        if (userRepo.existsById(id)) {
            userRepo.deleteById(id);
            return "User deleted successfully";
        } else {
            return "User not found";
        }

	}

	@Override
	public String updateUser(Long id, UserDto userDTO) {
		Optional<UserEntity> ue1 = userRepo.findById(id);
		if(ue1.isPresent()) {
			UserEntity table = ue1.get();
			table.setName(userDTO.getName());
			table.setEmailID(userDTO.getEmailID());
	        table.setPhoneNo(userDTO.getPhoneNo());
	        userRepo.save(table);
	        return "User updated successfully";
		}
		return "user not found";
        
    }
}
