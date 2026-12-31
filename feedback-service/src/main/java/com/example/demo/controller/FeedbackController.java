
package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dao.FeedbackDao;
import com.example.demo.model.Feedback;
import com.example.demo.client.CustomerClient;
import com.example.demo.client.TripClient;
import com.example.demo.client.BookingClient;
import com.example.demo.dto.CustomerDto;
import com.example.demo.dto.TripDto;
import com.example.demo.dto.BookingDto;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    private final FeedbackDao feedbackDao;
    private final CustomerClient customerClient;
    private final TripClient tripClient;
    private final BookingClient bookingClient;

    public FeedbackController(FeedbackDao feedbackDao,
            CustomerClient customerClient,
            TripClient tripClient,
            BookingClient bookingClient) {

        this.feedbackDao = feedbackDao;
        this.customerClient = customerClient;
        this.tripClient = tripClient;
        this.bookingClient = bookingClient;
    }

    @GetMapping
    public List<Feedback> getAllFeedback() {
        return feedbackDao.findAll();
    }

    @GetMapping("/{id}")
    public Object getFeedbackById(@PathVariable("id") int id) {

        Feedback feedback = feedbackDao.findById(id).orElse(null);

        if (feedback == null) {
            return "Feedback not found";
        }

        return feedback;
    }

    @PostMapping
    public String addFeedback(@ModelAttribute Feedback f) {

        CustomerDto customer;

        try {
            customer = customerClient.getCustomerById(f.getCustomerId());
        } catch (Exception e) {
            return "Error: Customer not found";
        }

        if (customer == null) {
            return "Error: Customer not found";
        }

        TripDto trip;

        try {
            trip = tripClient.getTripById(f.getTripId());
        } catch (Exception e) {
            return "Error: Trip not found";
        }

        if (trip == null) {
            return "Error: Trip not found";
        }

        BookingDto booking;

        try {
            booking = bookingClient.getBookingById(f.getBookingId());
        } catch (Exception e) {
            return "Error: Booking not found";
        }

        if (booking == null) {
            return "Error: Booking not found";
        }

        f.setFeedbackDate(LocalDate.now());

        feedbackDao.save(f);

        return "Feedback added successfully";
    }

    @PutMapping("/{id}")
    public String updateFeedback(
            @PathVariable("id") int id,
            @ModelAttribute Feedback f) {

        Feedback feedback = feedbackDao.findById(id).orElse(null);

        if (feedback == null) {
            return "Error: Feedback not found";
        }

        CustomerDto customer;

        try {
            customer = customerClient.getCustomerById(f.getCustomerId());
        } catch (Exception e) {
            return "Error: Customer not found";
        }

        if (customer == null) {
            return "Error: Customer not found";
        }

        TripDto trip;

        try {
            trip = tripClient.getTripById(f.getTripId());
        } catch (Exception e) {
            return "Error: Trip not found";
        }

        if (trip == null) {
            return "Error: Trip not found";
        }

        BookingDto booking;

        try {
            booking = bookingClient.getBookingById(f.getBookingId());
        } catch (Exception e) {
            return "Error: Booking not found";
        }

        if (booking == null) {
            return "Error: Booking not found";
        }

        feedback.setCustomerId(f.getCustomerId());
        feedback.setTripId(f.getTripId());
        feedback.setBookingId(f.getBookingId());
        feedback.setRatingScore(f.getRatingScore());
        feedback.setComments(f.getComments());

        feedbackDao.save(feedback);

        return "Feedback updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteFeedback(@PathVariable("id") int id) {

        if (!feedbackDao.existsById(id)) {
        	   feedbackDao.deleteById(id);

               return "Feedback deleted successfully";
         
        }
        return "Feedback not found";
     
    }
}
