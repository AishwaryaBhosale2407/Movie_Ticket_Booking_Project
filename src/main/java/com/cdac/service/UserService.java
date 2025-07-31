package com.cdac.service;

import java.util.List;


import com.cdac.dto.ApiResponse;
import com.cdac.dto.UserReqDto;
import com.cdac.dto.UserRespDto;
import com.cdac.entity.Role;
import com.cdac.entity.User;


public interface UserService {

	User addNewUser(User user); //add new user
	
	List<UserRespDto> getAllUsers(); //get all users
	
	List<User> getByRole(Role role);
	
	UserRespDto getUserById(Long id); //get user by id
	
	UserRespDto updateUserById(Long id, UserReqDto user); // update user by id
	
	ApiResponse deleteUserById(Long userId);
	
	
}
