package com.Niels.demo.dao;

import com.Niels.demo.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CarRepositoryInterface extends JpaRepository<Car, UUID> {
}
