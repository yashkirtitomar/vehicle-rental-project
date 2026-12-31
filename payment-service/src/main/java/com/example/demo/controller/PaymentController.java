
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

import com.example.demo.client.BookingClient;
import com.example.demo.client.CustomerClient;
import com.example.demo.dao.PaymentDao;
import com.example.demo.dto.BookingDto;
import com.example.demo.dto.CustomerDto;
import com.example.demo.model.Payment;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentDao paymentDao;
    private final CustomerClient customerClient;
    private final BookingClient bookingClient;

    public PaymentController(PaymentDao paymentDao,
            CustomerClient customerClient, BookingClient bookingClient) {
        this.paymentDao = paymentDao;
        this.customerClient = customerClient;
        this.bookingClient = bookingClient;
    }

    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentDao.findAll();
    }

    @GetMapping("/{id}")
    public Object getPaymentById(@PathVariable("id") int id) {

        Payment payment = paymentDao.findById(id).orElse(null);

        if (payment == null) {
            return "Payment not found";
        }

        return payment;
    }

    @PostMapping
    public String addPayment(@ModelAttribute Payment p) {

        CustomerDto customerdto;

        try {
            customerdto = customerClient.getCustomerById(p.getCustomerId());
        } catch (Exception e) {
            return "Error: Customer not found";
        }

        if (customerdto == null) {
            return "Error: Customer not found";
        }

        BookingDto bookingdto;

        try {
            bookingdto = bookingClient.getBookingById(p.getBookingId());
        } catch (Exception e) {
            return "Error: Booking not found";
        }

        if (bookingdto == null) {
            return "Error: Booking not found";
        }

        if (bookingdto.getCustomerId() != p.getCustomerId()) {
            return "Booking does not belong to this Customer";
        }

        p.setPaymentDate(LocalDate.now());

        paymentDao.save(p);

        return "Payment added successfully";
    }

    @PutMapping("/{id}")
    public String updatePayment(
            @PathVariable("id") int id,
            @ModelAttribute Payment p) {

        Payment payment = paymentDao.findById(id).orElse(null);

        if (payment == null) {
            return "Error: Payment not found";
        }

        CustomerDto customerDto;

        try {
            customerDto = customerClient.getCustomerById(p.getCustomerId());
        } catch (Exception e) {
            return "Error: Customer not found";
        }

        if (customerDto == null) {
            return "Error: Customer not found";
        }

        BookingDto bookingDto;

        try {
            bookingDto = bookingClient.getBookingById(p.getBookingId());
        } catch (Exception e) {
            return "Error: Booking not found";
        }

        if (bookingDto == null) {
            return "Error: Booking not found";
        }

        payment.setCustomerId(p.getCustomerId());
        payment.setBookingId(p.getBookingId());
        payment.setAmount(p.getAmount());
        payment.setStatus(p.getStatus());

        paymentDao.save(payment);

        return "Payment updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deletePayment(@PathVariable("id") int id) {

        if (paymentDao.existsById(id)) 
        {
        	paymentDao.deleteById(id);

            return "Payment deleted successfully";   
        }
        return "Payment not found";
        
    }
}
