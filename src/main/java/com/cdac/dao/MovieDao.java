package com.cdac.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdac.entity.Movie;

public interface MovieDao extends JpaRepository<Movie, Long> {

}
