
package com.example.demo.controller;

import java.util.List;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.DriverClient;
import com.example.demo.client.VehicleClient;
import com.example.demo.dao.TripDao;
import com.example.demo.dto.DriverDto;
import com.example.demo.dto.VehicleDto;
import com.example.demo.model.Trip;

@RestController
@RequestMapping("/trip")
public class TripController {

    private final TripDao tripDao;
    private final VehicleClient vehicleClient;
    private final DriverClient driverClient;

    public TripController(TripDao tripDao, VehicleClient vehicleClient,
            DriverClient driverClient) {
        this.tripDao = tripDao;
        this.vehicleClient = vehicleClient;
        this.driverClient = driverClient;
    }

    @GetMapping
    public List<Trip> getAllTrips() {
        return tripDao.findAll();
    }

    @GetMapping("/{id}")
    public Object getTripById(@PathVariable("id") int id) {

        Trip trip = tripDao.findById(id).orElse(null);

        if (trip == null) {
            return "Trip not found";
        }

        return trip;
    }

    @PostMapping
    public String addTrip(@ModelAttribute Trip t) {

        VehicleDto vehicleDto;

        try {
            vehicleDto = vehicleClient.getVehicleById(t.getVehicleId());
        } catch (Exception e) {
            return "Error: Vehicle not found";
        }

        if (vehicleDto == null) {
            return "Error: Vehicle not found";
        }

        DriverDto driverDto;

        try {
            driverDto = driverClient.getDriverById(t.getDriverId());
        } catch (Exception e) {
            return "Error: Driver not found";
        }

        if (driverDto == null) {
            return "Error: Driver not found";
        }

        tripDao.save(t);

        return "Trip created successfully";
    }

    @PutMapping("/{id}")
    public String updateTrip(
            @PathVariable("id") int id,
            @ModelAttribute Trip t) {

        Trip trip = tripDao.findById(id).orElse(null);

        if (trip == null) {
            return "Error: Trip not found";
        }

        VehicleDto vehicleDto;

        try {
            vehicleDto = vehicleClient.getVehicleById(t.getVehicleId());
        } catch (Exception e) {
            return "Error: Vehicle not found";
        }

        if (vehicleDto == null) {
            return "Error: Vehicle not found";
        }

        DriverDto driverDto;

        try {
            driverDto = driverClient.getDriverById(t.getDriverId());
        } catch (Exception e) {
            return "Error: Driver not found";
        }

        if (driverDto == null) {
            return "Error: Driver not found";
        }

        trip.setTitle(t.getTitle());
        trip.setRouteDetails(t.getRouteDetails());
        trip.setVehicleId(t.getVehicleId());
        trip.setDriverId(t.getDriverId());
        trip.setDueDate(t.getDueDate());

        tripDao.save(trip);

        return "Trip updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteTrip(@PathVariable("id") int id) {

        if (tripDao.existsById(id)) 
        {
        	 tripDao.deleteById(id);
             return "Trip deleted successfully";
            
        }
        return "Trip not found";
    }
}
