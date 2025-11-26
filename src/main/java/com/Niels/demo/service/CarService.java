package com.Niels.demo.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Niels.demo.dao.CarRepositoryInterface;
import com.Niels.demo.entity.Car;

@Service
public class CarService implements CarServiceInterface {

	@Autowired
	CarRepositoryInterface carRepository;

	@Override
	public List<Car> findAll() {
		return carRepository.findAll();
	}

	@Override
	public Car findById(UUID id) {

		Optional<Car> result = carRepository.findById(id);

		Car car = null;
		if (result.isPresent()) {
			car = result.get();
		} else {
			throw new RuntimeException("Car id not found: " + id);
		}

		return car;
	}

	@Override
	public Car save(Car car) {

		return carRepository.save(car);
	}

	@Override
	public Car update(UUID id, Car car) {

		Optional<Car> result = carRepository.findById(id);

		if (result.isPresent()) {
			Car existingCar = result.get();
			existingCar.setBrand(car.getBrand());
			existingCar.setType(car.getType());
			existingCar.setCar_year(car.getCar_year());
			return carRepository.save(existingCar);
		} else {
			throw new RuntimeException("Car id for update not found: " + id);
		}
	}

	@Override
	public void deleteById(UUID id) {
		Optional<Car> result = carRepository.findById(id);

		if (result.isPresent()) {
			carRepository.delete(result.get());
		} else {
			throw new RuntimeException("Car id for deletion not found: " + id);
		}
	}

}
