package com.cdac.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.cdac.custom_exceptions.ResourceNotFoundException;
import com.cdac.dao.MovieDao;
import com.cdac.dao.UserDao;
import com.cdac.dto.ApiResponse;
import com.cdac.dto.MovieReqDto;
import com.cdac.dto.MovieRespDto;
import com.cdac.dto.UserReqDto;
import com.cdac.dto.UserRespDto;
import com.cdac.entity.Movie;
import com.cdac.entity.User;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor

public class MovieServiceImpl implements MovieService {
	
	private final MovieDao movieDao;
	private final ModelMapper modelMapper;

	@Override
	public List<MovieRespDto> getAllMovies() {
		return movieDao.findAll() // List<User>
	            .stream()
	            .map(user -> modelMapper.map(user, MovieRespDto.class)) // Stream<UserRespDto>
	            .toList(); // List<UserRespDto>
	}

	@Override
	public Movie addNewMovie(Movie movie) {
		return movieDao.save(movie);
	}

	@Override
	public MovieRespDto getMovieById(Long id) {
		// invoke dao's method
		Movie entity = movieDao.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Invalid Restaurant ID !!!!!"));
		// => success , map entity -> dto
		return modelMapper.map(entity, MovieRespDto.class);
	}

	@Override
	public MovieRespDto updateMovieById(Long id, MovieReqDto dto) {
	    Movie movie = movieDao.findById(id)
	        .orElseThrow(() -> new ResourceNotFoundException("Invalid id!!!"));

	    // Only update fields from DTO that should be modified
	    modelMapper.map(dto, movie); // maps only fields from dto to existing user

	    Movie updatedMovie = movieDao.save(movie); // persist changes

	    return modelMapper.map(updatedMovie, MovieRespDto.class);
	}

	@Override
    public void deleteMovieById(Long movieId) {
        if (!movieDao.existsById(movieId)) {
            throw new RuntimeException("Movie with ID " + movieId + " not found");
        }
        movieDao.deleteById(movieId);
    }
	

	
}
