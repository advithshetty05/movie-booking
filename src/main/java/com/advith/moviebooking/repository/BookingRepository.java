package com.advith.moviebooking.repository;

import com.advith.moviebooking.entity.Booking;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserEmailOrderByIdDesc(String userEmail);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Booking> findWithLockByIdAndUserEmail(Long id, String userEmail);
}