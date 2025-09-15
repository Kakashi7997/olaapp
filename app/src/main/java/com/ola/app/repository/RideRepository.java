package com.ola.app.repository;

import com.ola.app.entity.Ride;
import com.ola.app.entity.User;
import com.ola.app.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RideRepository extends JpaRepository<Ride, Integer> {
    List<Ride> findByUser(User user);
    List<Ride> findByDriver(Driver driver);
}
