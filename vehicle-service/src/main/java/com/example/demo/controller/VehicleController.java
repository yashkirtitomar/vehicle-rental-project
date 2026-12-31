
package com.example.demo.controller;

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

import com.example.demo.dao.VehicleDao;
import com.example.demo.model.Vehicle;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {

    private final VehicleDao vehicleDao;

    public VehicleController(VehicleDao vehicleDao) {
        this.vehicleDao = vehicleDao;
    }
    @PostMapping
    public String addVehicle(@ModelAttribute Vehicle vehicle) {

        vehicleDao.save(vehicle);

        return "Vehicle added successfully";
    }

    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleDao.findAll();
    }

    @GetMapping("/{id}")
    public Object getVehicleById(@PathVariable("id") int id) {

        Vehicle vehicle = vehicleDao.findById(id).orElse(null);

        if (vehicle == null) {
            return "Vehicle not found";
        }

        return vehicle;
    }

    @PutMapping("/{id}")
    public String updateVehicle(
            @PathVariable("id") int id,
            @ModelAttribute Vehicle vehicle) {

        Vehicle v = vehicleDao.findById(id).orElse(null);

        if (v == null) {
            return "Vehicle not found";
        }

        v.setVehicleName(vehicle.getVehicleName());
        v.setModel(vehicle.getModel());
        v.setType(vehicle.getType());
        v.setDailyFee(vehicle.getDailyFee());

        vehicleDao.save(v);

        return "Vehicle updated successfully";
    }
    @DeleteMapping("/{id}")
    public String deleteVehicle(@PathVariable("id") int id) {

        if (vehicleDao.existsById(id)) {
        	 vehicleDao.deleteById(id);

             return "Vehicle deleted successfully";
            
        }
        return "Vehicle not found";
       
    }
}
