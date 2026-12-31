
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

import com.example.demo.dao.DriverDao;
import com.example.demo.model.Driver;

@RestController
@RequestMapping("/driver")
public class DriverController {

    private final DriverDao driverDao;

    public DriverController(DriverDao driverDao) {
        this.driverDao = driverDao;
    }

    @PostMapping
    public String addDriver(@ModelAttribute Driver driver) {

        driverDao.save(driver);

        return "Driver added successfully";
    }

    // Get All Drivers
    @GetMapping
    public List<Driver> getAllDrivers() {
        return driverDao.findAll();
    }

    // Get Driver By ID
    @GetMapping("/{id}")
    public Object getDriverById(@PathVariable("id") int id) {

        Driver driver = driverDao.findById(id).orElse(null);

        if (driver == null) {
            return "Driver not found";
        }

        return driver;
    }

    @PutMapping("/{id}")
    public String updateDriver(@PathVariable("id") int id,@ModelAttribute Driver driver) {

        Driver d = driverDao.findById(id).orElse(null);

        if (d == null) {
            return "Driver not found";
        }

        d.setName(driver.getName());
        d.setEmail(driver.getEmail());
        d.setLicenseNumber(driver.getLicenseNumber());
        d.setSpecialization(driver.getSpecialization());

        driverDao.save(d);

        return "Driver updated successfully";
    }

 
    @DeleteMapping("/{id}")
    public String deleteDriver(@PathVariable("id") int id) {

        if (driverDao.existsById(id)) {
        	driverDao.deleteById(id);

            return "Driver deleted successfully";
           
        }
        return "Driver not found";
    }
}
