package com.xyz.moviebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.xyz.moviebooking.entity.Booking;
import com.xyz.moviebooking.entity.Movie;
import com.xyz.moviebooking.entity.Seat;
import com.xyz.moviebooking.entity.Show;
import com.xyz.moviebooking.entity.Theatre;

public interface MovieRepository extends JpaRepository<Movie, Long> {}
