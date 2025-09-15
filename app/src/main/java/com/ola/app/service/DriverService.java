package com.ola.app.service;

import com.ola.app.entity.Driver;
import com.ola.app.repository.DriverRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public Driver registerDriver(Driver driver) {
        return driverRepository.save(driver);
    }

    public List<Driver> getAvailableDrivers() {
        return driverRepository.findByAvailable(true);
    }

    public Driver updateAvailability(int driverId, boolean available) {
        Driver driver = driverRepository.findById(driverId).orElse(null);
        if (driver != null) {
            driver.setAvailable(available);
            return driverRepository.save(driver);
        }
        return null;
    }
}
