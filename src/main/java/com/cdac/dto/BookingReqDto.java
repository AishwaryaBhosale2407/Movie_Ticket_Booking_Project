package com.cdac.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class BookingReqDto {

    private Long userId;

    private Long showId;

    private LocalDateTime bookingTime;

    private BigDecimal totalAmount;

    private String status;
}

