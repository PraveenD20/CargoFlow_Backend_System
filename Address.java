package com.alpha.CargoFlow.entity;

import org.hibernate.validator.constraints.Length;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
public class Address {
	@Id
	private int id;
	@NotEmpty
	private String street;
	@NotEmpty
	private String city;
	@Positive
	@NotNull
	private long pincode;
	@NotEmpty
	private String state;
	
	
	
	public Address(int id, String street, String city, long pincode, String state) {
		super();
		this.id = id;
		this.street = street;
		this.city = city;
		this.pincode = pincode;
		this.state = state;
	}



	public Address() {
		super();
	}



	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getStreet() {
		return street;
	}



	public void setStreet(String street) {
		this.street = street;
	}



	public String getCity() {
		return city;
	}



	public void setCity(String city) {
		this.city = city;
	}
 
	public long getPincode() {
		return pincode;
	}
 
	public void setPincode(long pincode) {
		this.pincode = pincode;
	}

	public String getState() {
		return state;
	}
 
	public void setState(String state) {
		this.state = state;
	}
	
 
	
	
}
