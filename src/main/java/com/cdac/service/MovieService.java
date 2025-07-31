package com.cdac.service;

import java.util.List;

import com.cdac.dto.ApiResponse;
import com.cdac.dto.MovieReqDto;
import com.cdac.dto.MovieRespDto;

import com.cdac.entity.Movie;



public interface MovieService {

	List<MovieRespDto> getAllMovies(); //get all movies--user
	
	Movie addNewMovie(Movie movie); //add new movie--admin
	
	MovieRespDto getMovieById(Long id); //get movie by id--user
	
	MovieRespDto updateMovieById(Long id, MovieReqDto movie); // update movie by id by admin
	
	void deleteMovieById(Long movieId);
	
}
