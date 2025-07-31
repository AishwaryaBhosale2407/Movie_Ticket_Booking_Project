package com.cdac.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.dto.BookingReqDto;
import com.cdac.dto.BookingRespDto;
import com.cdac.service.BookingService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@RestController
	@RequestMapping("/bookings")
	@AllArgsConstructor
	@Tag(name = "Booking Controller", description = "CRUD APIs for Booking")
	public class BookingController {

	    private final BookingService bookingService;

	    @PostMapping
	    @Operation(summary = "Create a new booking")
	    public ResponseEntity<BookingRespDto> createBooking(@RequestBody BookingReqDto dto) {
	        BookingRespDto response = bookingService.createBooking(dto);
	        return new ResponseEntity<>(response, HttpStatus.CREATED);
	    }
	

}
