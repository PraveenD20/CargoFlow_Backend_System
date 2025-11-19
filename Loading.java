package com.alpha.CargoFlow.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Loading {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private int loadid;
	private LocalDate loadingdate;
	private LocalTime loadingtime;
	@ManyToOne
	private Address address;
	public Loading( LocalDate loadingdate, LocalTime loadingtime, Address address) {
		super();

		this.loadingdate = loadingdate;
		this.loadingtime = loadingtime;
		this.address = address;
	}
	public Loading() {
		super();
	}
	public int getLoadid() {
		return loadid;
	}
	public void setLoadid(int loadid) {
		this.loadid = loadid;
	}
	public LocalDate getLoadingdate() {
		return loadingdate;
	}
	public void setLoadingdate(LocalDate loadingdate) {
		this.loadingdate = loadingdate;
	}
	public LocalTime getLoadingtime() {
		return loadingtime;
	}
	public void setLoadingtime(LocalTime loadingtime) {
		this.loadingtime = loadingtime;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
	
}
