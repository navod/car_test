package com.eyepax.rentalvehicle.controller;

import com.eyepax.rentalvehicle.dto.Car;
import com.eyepax.rentalvehicle.service.CarService;
import com.eyepax.rentalvehicle.util.StandardResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/car")
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<StandardResponse> addCar(@RequestBody Car car) {
        carService.addCar(car);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new StandardResponse(201, "Car Added", null));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<StandardResponse> getCar(@PathVariable int id) {
        return ResponseEntity.ok(new StandardResponse(200, "Car Found", carService.getCar(id)));
    }

    @GetMapping()
    public ResponseEntity<StandardResponse> getAllCars() {
        return ResponseEntity.ok(new StandardResponse(200, "", carService.getCars()));
    }

    @PutMapping()
    public ResponseEntity<StandardResponse> updateCar(@RequestBody Car car) {
        carService.updateCar(car);
        return ResponseEntity.ok(new StandardResponse(200, "Car updated", null));
    }

    @DeleteMapping
    public ResponseEntity<StandardResponse> deleteCar(@RequestParam int id) {
        carService.removeCar(id);
        return ResponseEntity.ok(new StandardResponse(200, "Car deleted", null));
    }
}
