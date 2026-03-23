package com.xyz.moviebooking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.xyz.moviebooking.entity.Booking;
import com.xyz.moviebooking.entity.Seat;
import com.xyz.moviebooking.entity.SeatStatus;
import com.xyz.moviebooking.entity.Show;
import com.xyz.moviebooking.repository.BookingRepository;
import com.xyz.moviebooking.repository.SeatRepository;
import com.xyz.moviebooking.repository.ShowRepository;

@Service
public class BookingService {

	    private final SeatRepository seatRepo;
	    private final BookingRepository bookingRepo;
	    private final ShowRepository showRepo;

	    public BookingService(SeatRepository seatRepo, BookingRepository bookingRepo, ShowRepository showRepo) {
	        this.seatRepo = seatRepo;
	        this.bookingRepo = bookingRepo;
	        this.showRepo = showRepo;
	    }

	    public Booking bookTickets(Long userId, Long showId, List<String> seatNumbers) {

	        // Fetch seats
	        List<Seat> seats = seatRepo.findByShowIdAndSeatNumberIn(showId, seatNumbers);

	        // Check availability
	        for (Seat seat : seats) {
	            if (seat.getStatus() == SeatStatus.BOOKED) {
	                throw new RuntimeException("Seat already booked: " + seat.getSeatNumber());
	            }
	        }

	        // Mark seats as booked
	        for (Seat seat : seats) {
	            seat.setStatus(SeatStatus.BOOKED);
	        }
	        seatRepo.saveAll(seats);

	        // Fetch show
	        Show show = showRepo.findById(showId)
	                .orElseThrow(() -> new RuntimeException("Show not found"));

	        // Create booking
	        Booking booking = new Booking();
	        booking.setUserId(userId);
	        booking.setShow(show);
	        booking.setTotalPrice(seats.size() * 200.0);
	        booking.setStatus("CONFIRMED");

	        return bookingRepo.save(booking);
	    }
	}

