package com.xyz.moviebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.xyz.moviebooking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {}

