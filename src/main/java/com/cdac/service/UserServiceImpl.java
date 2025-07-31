package com.cdac.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.cdac.custom_exceptions.ApiException;
import com.cdac.custom_exceptions.ResourceNotFoundException;
import com.cdac.dao.UserDao;

import com.cdac.dto.ApiResponse;

import com.cdac.dto.UserReqDto;
import com.cdac.dto.UserRespDto;
import com.cdac.entity.Role;
import com.cdac.entity.User;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor

public class UserServiceImpl implements UserService {
	
	private final UserDao userDao;
	private final ModelMapper modelMapper;
	

	@Override
	public List<User> getByRole(Role role) {
		return userDao.findByRole(role);
	}

	@Override
	public User addNewUser(User user) {
		return userDao.save(user);
	}

	@Override
	public List<UserRespDto> getAllUsers() {
	    return userDao.findAll() // List<User>
	            .stream()
	            .map(user -> modelMapper.map(user, UserRespDto.class)) // Stream<UserRespDto>
	            .toList(); // List<UserRespDto>
	}

	@Override
	public UserRespDto getUserById(Long id) {
		// invoke dao's method
		User entity = userDao.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Invalid Restaurant ID !!!!!"));
		// => success , map entity -> dto
		return modelMapper.map(entity, UserRespDto.class);
	}

	@Override
	public UserRespDto updateUserById(Long id, UserReqDto dto) {
	    User user = userDao.findById(id)
	        .orElseThrow(() -> new ResourceNotFoundException("Invalid id!!!"));

	    // Only update fields from DTO that should be modified
	    modelMapper.map(dto, user); // maps only fields from dto to existing user

	    User updatedUser = userDao.save(user); // persist changes

	    return modelMapper.map(updatedUser, UserRespDto.class);
	}

	@Override
	public ApiResponse deleteUserById(Long userId) {
		 User user = userDao.findById(userId)
		            .orElseThrow(() -> new ResourceNotFoundException("Invalid user ID!"));

		    user.setStatus(false); // setting inactive
		    userDao.save(user); // persisting change

		    return new ApiResponse("User deleted successfully.");
	}
	
    /*method to delete user permanently from database
     * @Override
     public ApiResponse deleteUserById(Long userId) {
    if (!userDao.existsById(userId)) {
        throw new ResourceNotFoundException("Invalid user ID!");
    }

    userDao.deleteById(userId); // hard delete

    return new ApiResponse("User permanently deleted from database.");
}

     */
	



}
