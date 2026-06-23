package com.coddingshuttle.arpit.SpringBoot.dto;

import com.coddingshuttle.arpit.SpringBoot.entity.BookingStatus;

import java.time.LocalDateTime;

public record BookingResponse(Long id, String destination, LocalDateTime departureTime, BookingStatus status) {}
