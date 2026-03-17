package com.eyepax.rentalvehicle.service;

import com.eyepax.rentalvehicle.dto.Car;

import java.util.List;

public interface CarService {

    void addCar(Car car);
    List<Car> getCars();
    Car getCar(int id);
    void removeCar(int id);
    void updateCar(Car car);
}
