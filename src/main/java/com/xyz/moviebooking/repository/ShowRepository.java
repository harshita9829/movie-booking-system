package com.xyz.moviebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.xyz.moviebooking.entity.Show;

public interface ShowRepository extends JpaRepository<Show, Long> {}

