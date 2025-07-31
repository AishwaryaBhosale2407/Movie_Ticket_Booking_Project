package com.cdac.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.dto.MovieReqDto;
import com.cdac.dto.MovieRespDto;


import com.cdac.entity.Movie;
import com.cdac.service.MovieService;


import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/movies")
@AllArgsConstructor

public class MovieController {

	 private final MovieService movieService;
	    
	    @GetMapping
	    public ResponseEntity<?> listAllUsers() {
	        System.out.println("in list all users");
	        List<MovieRespDto> movies = movieService.getAllMovies();
	        
	        if (movies.isEmpty())
	            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	        
	        return ResponseEntity.ok(movies);
	    }
	
	    @PostMapping("/admin/movie")
	    public Movie addMovie(@RequestBody Movie movie) {
	        return movieService.addNewMovie(movie);
	    }
	    
	    @GetMapping("/{movieId}")
	    @Operation(description = "Get user details by ID")
	    public ResponseEntity<?> getMovieDetailsById(
	            @PathVariable @Min(1) @Max(10000) Long movieId) {
	        System.out.println("in get user details " + movieId);

	        return ResponseEntity.ok(movieService.getMovieById(movieId));
	    }
	    
	    @PutMapping("/admin/update/{movieId}")
	    @Operation(summary = "Update movie by ID", description = "Updates the details of a movie by their ID")
	    public ResponseEntity<MovieRespDto> updateMovie(
	            @PathVariable Long movieId,
	            @RequestBody @Valid MovieReqDto movieDto) {
	        
	        MovieRespDto updatedMovie = movieService.updateMovieById(movieId, movieDto);
	        
	        return ResponseEntity.ok(updatedMovie);
	    }
	    
	    @DeleteMapping("/admin/delete/{movieId}")
	    public ResponseEntity<String> deleteMovie(@PathVariable Long movieId) {
	        movieService.deleteMovieById(movieId);
	        return ResponseEntity.ok("Movie with ID " + movieId + " deleted successfully.");
	    }
}
