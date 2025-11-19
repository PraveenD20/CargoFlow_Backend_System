package com.alpha.CargoFlow.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Unloading {


	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private int unloadid;
	private LocalDate unloadingdate;
	private LocalTime unloadingtime;
	@ManyToOne
	private Address address;
	public Unloading( LocalDate unloadingdate, LocalTime unloadingtime, Address address) {
		super();
//		this.unloadid = unloadid;
		this.unloadingdate = unloadingdate;
		this.unloadingtime = unloadingtime;
		this.address = address;
	}
	public Unloading() {
		super();
	}
	public int getUnloadid() {
		return unloadid;
	}
	public void setUnloadid(int unloadid) {
		this.unloadid = unloadid;
	}
	public LocalDate getUnloadingdate() {
		return unloadingdate;
	}
	public void setUnloadingdate(LocalDate unloadingdate) {
		this.unloadingdate = unloadingdate;
	}
	public LocalTime getUnloadingtime() {
		return unloadingtime;
	}
	public void setUnloadingtime(LocalTime unloadingtime) {
		this.unloadingtime = unloadingtime;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	} 
	
	
	
}
