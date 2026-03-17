package com.eyepax.rentalvehicle.service.impl;

import com.eyepax.rentalvehicle.dto.Car;
import com.eyepax.rentalvehicle.exception.BadRequestException;
import com.eyepax.rentalvehicle.exception.NotFoundException;
import com.eyepax.rentalvehicle.repo.CarRepo;
import com.eyepax.rentalvehicle.service.CarService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {

    private final CarRepo carRepo;
    private final ModelMapper modelMapper;

    @Override
    public void addCar(Car car) {
        com.eyepax.rentalvehicle.entity.Car carEntity = modelMapper.map(car, com.eyepax.rentalvehicle.entity.Car.class);
        carEntity.setId(null);
        carRepo.save(carEntity);
    }

    @Override
    public List<Car> getCars() {
        List<com.eyepax.rentalvehicle.entity.Car> all = carRepo.findAll();

        List<Car> cars = new ArrayList<>();
        for (com.eyepax.rentalvehicle.entity.Car car : all) {
            cars.add(modelMapper.map(car, Car.class));
        }
        return cars;
    }

    @Override
    public Car getCar(int id) {
        return carRepo.findById(id)
                .map(car -> modelMapper.map(car, Car.class))
                .orElseThrow(() -> new NotFoundException("Car not found: " + id));
    }

    @Override
    public void removeCar(int id) {
        carRepo.deleteById(id);
    }

    @Override
    public void updateCar(Car car) {
        if (car.getId() == null) {
            throw new BadRequestException("Car id is required for update");
        }

        com.eyepax.rentalvehicle.entity.Car existing = carRepo.findById(car.getId())
                .orElseThrow(() -> new NotFoundException("Car not found: " + car.getId()));

        existing.setName(car.getName());
        existing.setPrice(car.getPrice());
        existing.setQty(car.getQty());

        carRepo.save(existing);
    }
}
