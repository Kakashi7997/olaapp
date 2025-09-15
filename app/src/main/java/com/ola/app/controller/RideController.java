package com.ola.app.controller;

import com.ola.app.entity.Ride;
import com.ola.app.service.RideService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rides")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    @PostMapping("/book")
    public Ride bookRide(@RequestParam int userId,
                         @RequestParam int driverId,
                         @RequestParam String start,
                         @RequestParam String destination) {
        return rideService.bookRide(userId, driverId, start, destination);
    }

    @PutMapping("/{rideId}/complete")
    public Ride completeRide(@PathVariable int rideId) {
        return rideService.completeRide(rideId);
    }

    @GetMapping("/user/{userId}")
    public List<Ride> getRidesByUser(@PathVariable int userId) {
        return rideService.getRidesByUser(userId);
    }

    @GetMapping("/driver/{driverId}")
    public List<Ride> getRidesByDriver(@PathVariable int driverId) {
        return rideService.getRidesByDriver(driverId);
    }
}
