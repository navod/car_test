package com.eyepax.rentalvehicle.repo;

import com.eyepax.rentalvehicle.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepo extends JpaRepository<Car, Integer> {


}
