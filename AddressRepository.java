package com.alpha.CargoFlow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.CargoFlow.entity.Address;

public interface AddressRepository  extends JpaRepository<Address, Integer>{

}
