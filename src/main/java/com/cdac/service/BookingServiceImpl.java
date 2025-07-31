package com.cdac.service;

import java.time.LocalDateTime;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.cdac.custom_exceptions.ResourceNotFoundException;
import com.cdac.dao.BookingDao;
import com.cdac.dao.ShowDao;
import com.cdac.dao.UserDao;
import com.cdac.dto.BookingReqDto;
import com.cdac.dto.BookingRespDto;
import com.cdac.entity.Booking;
import com.cdac.entity.Show;
import com.cdac.entity.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {
	
	  private final BookingDao bookingDao;
	  private final UserDao userDao;
	  private final ShowDao showDao;
	  private final ModelMapper mapper;

	@Override
    public BookingRespDto createBooking(BookingReqDto dto) {
        User user = userDao.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Show show = showDao.findById(dto.getShowId())
                .orElseThrow(() -> new ResourceNotFoundException("Show not found"));

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShow(show);
        booking.setBookingTime(LocalDateTime.now());
        booking.setTotalAmount(dto.getTotalAmount());
        booking.setStatus("CONFIRMED");

        return mapper.map(bookingDao.save(booking), BookingRespDto.class);
    }

	@Override
	public List<BookingRespDto> getAllBookings() {
		// TODO Auto-generated method stub
		return null;
	}

}
