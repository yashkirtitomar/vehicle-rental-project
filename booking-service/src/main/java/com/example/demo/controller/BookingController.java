
package com.example.demo.controller;

import java.time.LocalDate;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.CustomerClient;
import com.example.demo.client.VehicleClient;
import com.example.demo.dao.BookingDao;
import com.example.demo.dto.CustomerDto;
import com.example.demo.dto.VehicleDto;
import com.example.demo.model.Booking;

import feign.FeignException;


@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingDao bookingDao;
    private final CustomerClient customerClient;
    private final VehicleClient vehicleClient;

    public BookingController(BookingDao bookingDao,
            CustomerClient customerClient,
            VehicleClient vehicleClient) {
        super();
        this.bookingDao = bookingDao;
        this.customerClient = customerClient;
        this.vehicleClient = vehicleClient;
    }

    @PostMapping
    public String addBooking(@ModelAttribute Booking booking) {

        CustomerDto customerDto;

        try 
        {
            customerDto = customerClient.getCustomerById(booking.getCustomerId());
        } 
        catch (Exception e) 
        {
            return "Error: Customer not found";
        }

        if (customerDto == null) 
        {
            return "Error: Customer not found";
        }

        VehicleDto vehicleDto;

        try {
            vehicleDto = vehicleClient.getVehicleById(booking.getVehicleId());
        } catch (Exception e) {
            return "Error: Vehicle not found";
        }

        if (vehicleDto == null) {
            return "Error: Vehicle not found";
        }

        booking.setBookingDate(LocalDate.now());
        booking.setStatus("CONFIRMED");

        bookingDao.save(booking);

        return "Booking added successfully";
    }
  

    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingDao.findAll();
    }

    @GetMapping("/{id}")
    public Object getBookingById(@PathVariable("id") int id) {

        Booking booking = bookingDao.findById(id).orElse(null);

        if (booking == null) {
            return "Booking not found";
        }

        return booking;
    }


    @PutMapping("/{id}")
    public String updateBooking(
            @PathVariable("id") int id,
            @ModelAttribute Booking b) {

        Booking booking = bookingDao.findById(id).orElse(null);

        if (booking == null) {
            return "Error: Booking not found";
        }

        CustomerDto customerDto;

        try {
            customerDto = customerClient.getCustomerById(b.getCustomerId());
        } catch (Exception e) {
            return "Error: Customer not found";
        }

        if (customerDto == null) {
            return "Error: Customer not found";
        }

        VehicleDto vehicleDto;

        try {
            vehicleDto = vehicleClient.getVehicleById(b.getVehicleId());
        } catch (Exception e) {
            return "Error: Vehicle not found";
        }

        if (vehicleDto == null) {
            return "Error: Vehicle not found";
        }

        booking.setCustomerId(b.getCustomerId());
        booking.setVehicleId(b.getVehicleId());
        booking.setDurationDays(b.getDurationDays());

        bookingDao.save(booking);

        return "Booking updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable("id") int id) {

        if (bookingDao.existsById(id)) {
            bookingDao.deleteById(id);
            return "Booking deleted successfully";
        }

        return "Error: Booking not found";
    }
}
