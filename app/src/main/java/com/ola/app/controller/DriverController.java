package com.ola.app.controller;

import com.ola.app.entity.Driver;
import com.ola.app.service.DriverService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping("/register")
    public Driver registerDriver(@RequestBody Driver driver) {
        return driverService.registerDriver(driver);
    }

    @GetMapping("/available")
    public List<Driver> getAvailableDrivers() {
        return driverService.getAvailableDrivers();
    }

    @PutMapping("/{id}/availability")
    public Driver updateAvailability(@PathVariable int id, @RequestParam boolean available) {
        return driverService.updateAvailability(id, available);
    }
}
