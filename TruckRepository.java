package com.alpha.CargoFlow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.CargoFlow.entity.Truck;

public interface TruckRepository  extends JpaRepository<Truck, Integer>{
	

}
