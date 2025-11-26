package com.Niels.demo.service;

import java.util.List;
import java.util.UUID;

import com.Niels.demo.entity.Car;

public interface CarServiceInterface {

	List<Car> findAll();

	Car findById(UUID id);

	Car update(UUID id, Car car);

	Car save(Car car);

	void deleteById(UUID id);
}
