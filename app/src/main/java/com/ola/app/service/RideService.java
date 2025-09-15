package com.ola.app.service;

import com.ola.app.entity.Ride;
import com.ola.app.entity.User;
import com.ola.app.entity.Driver;
import com.ola.app.repository.RideRepository;
import com.ola.app.repository.UserRepository;
import com.ola.app.repository.DriverRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class RideService {

    private final RideRepository rideRepository;
    private final UserRepository userRepository;
    private final DriverRepository driverRepository;

    public RideService(RideRepository rideRepository, UserRepository userRepository, DriverRepository driverRepository) {
        this.rideRepository = rideRepository;
        this.userRepository = userRepository;
        this.driverRepository = driverRepository;
    }

    public Ride bookRide(int userId, int driverId, String start, String destination) {
        User user = userRepository.findById(userId).orElse(null);
        Driver driver = driverRepository.findById(driverId).orElse(null);

        if (user == null || driver == null || !driver.isAvailable()) {
            return null; // invalid booking
        }

        Ride ride = new Ride();
        ride.setUser(user);
        ride.setDriver(driver);
        ride.setStartLocation(start);
        ride.setDestination(destination);
        ride.setStatus("REQUESTED");
        ride.setRequestedAt(LocalDateTime.now());

        // mark driver unavailable
        driver.setAvailable(false);
        driverRepository.save(driver);

        return rideRepository.save(ride);
    }

    public Ride completeRide(int rideId) {
        Ride ride = rideRepository.findById(rideId).orElse(null);
        if (ride != null) {
            ride.setStatus("COMPLETED");
            ride.setCompletedAt(LocalDateTime.now());

            // free driver again
            Driver driver = ride.getDriver();
            driver.setAvailable(true);
            driverRepository.save(driver);

            return rideRepository.save(ride);
        }
        return null;
    }

    public List<Ride> getRidesByUser(int userId) {
        User user = userRepository.findById(userId).orElse(null);
        return (user != null) ? rideRepository.findByUser(user) : List.of();
    }

    public List<Ride> getRidesByDriver(int driverId) {
        Driver driver = driverRepository.findById(driverId).orElse(null);
        return (driver != null) ? rideRepository.findByDriver(driver) : List.of();
    }
}
