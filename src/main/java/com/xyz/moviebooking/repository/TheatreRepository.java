package com.xyz.moviebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.xyz.moviebooking.entity.Theatre;


public interface TheatreRepository extends JpaRepository<Theatre, Long> {}

