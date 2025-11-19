package com.alpha.CargoFlow.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Cargo {
	@Id		
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String cargoname;
	private String description;
	private double weight; // in kilograms
	private int count;
	
	public Cargo(int id, String cargoname, String description, double weight, int count) {
		super();
		this.id = id;
		this.cargoname = cargoname;
		this.description = description;
		this.weight = weight;
		this.count = count;
	}
	public Cargo() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCargoname() {
		return cargoname;
	}
	public void setCargoname(String cargoname) {
		this.cargoname = cargoname;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public double getWeight() {
		return weight;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	
	
	
	

}
