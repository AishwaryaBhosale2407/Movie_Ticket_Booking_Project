package com.cdac.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdac.entity.Booking;

public interface BookingDao extends JpaRepository<Booking, Long> {

}
