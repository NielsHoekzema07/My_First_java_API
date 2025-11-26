package com.Niels.demo.restcontroller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Niels.demo.entity.Car;
import com.Niels.demo.service.CarServiceInterface;

@RestController
@RequestMapping("/api/v2/cars")
public class CarRestController {

	@Autowired
	private CarServiceInterface carService;

	@GetMapping
	public List<Car> getCars() {
		return carService.findAll();
	}

	@GetMapping("/{id}")
	public Car getCarById(@PathVariable UUID id) {
		return carService.findById(id);
	}

	@PutMapping("/{id}")
	public Car updateCar(@PathVariable UUID id, @RequestBody Car car) {
		return carService.update(id, car);
	}

	@PostMapping
	public Car addCar(@RequestBody Car car) {
		return carService.save(car);
	}

	@DeleteMapping("/{id}")
	public String deleteCar(@PathVariable UUID id) {
		carService.deleteById(id);
		return "Deleted car with id: " + id;
	}
}
