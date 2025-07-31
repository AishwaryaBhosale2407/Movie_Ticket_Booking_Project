package com.cdac.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdac.entity.Show;

public interface ShowDao extends JpaRepository<Show, Long> {

}
