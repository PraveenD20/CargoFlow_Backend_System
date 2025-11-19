package com.alpha.CargoFlow.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Orders {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int orderid;
	private LocalDate orderdate;
	private String orderstatus;
	private double ordercost;
	@OneToOne
	private Carrier carrier;
	@OneToOne 
	private Cargo cargo;
	@OneToOne
	private Loading loading;
	@OneToOne
	private Unloading unloading;
	public Orders(LocalDate orderdate, String orderstatus, double ordercost, Carrier carrier, Cargo cargo,
			Loading loading, Unloading unloading) {
		super();
		this.orderdate = orderdate;
		this.orderstatus = orderstatus;
		this.ordercost = ordercost;
		this.carrier = carrier;
		this.cargo = cargo;
		this.loading = loading;
		this.unloading = unloading;
	}
	public Orders() {
		super();
	}
	public int getOrderid() {
		return orderid;
	}
	public void setOrderid(int orderid) {
		this.orderid = orderid;
	}
	public LocalDate getOrderdate() {
		return orderdate;
	}
	public void setOrderdate(LocalDate orderdate) {
		this.orderdate = orderdate;
	}
	public String getOrderstatus() {
		return orderstatus;
	}
	public void setOrderstatus(String orderstatus) {
		this.orderstatus = orderstatus;
	}
	public double getOrdercost() {
		return ordercost;
	}
	public void setOrdercost(double ordercost) {
		this.ordercost = ordercost;
	}
	public Carrier getCarrier() {
		return carrier;
	}
	public void setCarrier(Carrier carrier) {
		this.carrier = carrier;
	}
	public Cargo getCargo() {
		return cargo;
	}
	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}
	public Loading getLoading() {
		return loading;
	}
	public void setLoading(Loading loading) {
		this.loading = loading;
	}
	public Unloading getUnloading() {
		return unloading;
	}
	public void setUnloading(Unloading unloading) {
		this.unloading = unloading;
	} 

  
	


}