package com.cdac.service;

import java.util.List;

import com.cdac.dto.BookingReqDto;
import com.cdac.dto.BookingRespDto;



public interface BookingService {
	
	BookingRespDto createBooking(BookingReqDto dto); //create new booking

	List<BookingRespDto> getAllBookings(); //get all bookings
}
