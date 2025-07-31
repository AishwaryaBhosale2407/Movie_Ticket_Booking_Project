package com.cdac.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingRespDto {

    private Long bookingId;

    private Long userId;

    private Long showId;

    private LocalDateTime bookingTime;

    private BigDecimal totalAmount;

    private String status;
}
