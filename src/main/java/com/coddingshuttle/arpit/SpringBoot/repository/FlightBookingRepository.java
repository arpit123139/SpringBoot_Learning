package com.coddingshuttle.arpit.SpringBoot.repository;

import com.coddingshuttle.arpit.SpringBoot.entity.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface  FlightBookingRepository extends JpaRepository<FlightBooking,Long> {
    boolean existsByUserIdAndDestinationAndDepartureTime(String userId, String destination, LocalDateTime departureTime);

    List<FlightBooking> findByUserIdOrderByDepartureTimeDesc(String userId);
}
