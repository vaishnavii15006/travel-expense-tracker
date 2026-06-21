package com.example.project.crudapp;

public interface UserService {

	String createUser(UserDto userDTO);

	UserDto getUser(Long id);

	String deleteUser(Long id);

	String updateUser(Long id, UserDto userDTO);

	

	

}
