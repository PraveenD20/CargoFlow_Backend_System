package com.alpha.CargoFlow.dto;

import java.time.LocalDate;

import org.antlr.v4.runtime.misc.NotNull;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

public class OrdersDTO {
	@FutureOrPresent
	private LocalDate orderdate;
	@NotEmpty
	private String orderstatus;
	@NotEmpty
	private String cargoname;
	@NotEmpty
	private String cargodescrption;
	@Positive
	@NotNull
	private double weight;
	@Positive
	@NotNull
	private int cargococunt;
    @NotNull
	private int loadingaddressid;
    @NotNull
	private int unloadingaddressid;
	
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
//	public int getCargoid() {
//		return cargoid;
//	}
//	public void setCargoid(int cargoid) {
//		this.cargoid = cargoid;
//	}
	public String getCargoname() {
		return cargoname;
	}
	public void setCargoname(String cargoname) {
		this.cargoname = cargoname;
	}
	public String getCargodescrption() {
		return cargodescrption;
	}
	public void setCargodescrption(String cargodescrption) {
		this.cargodescrption = cargodescrption;
	}
	public double getWeight() {
		return weight;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public int getCargococunt() {
		return cargococunt;
	}
	public void setCargococunt(int cargococunt) {
		this.cargococunt = cargococunt;
	}
	public int getLoadingaddressid() {
		return loadingaddressid;
	}
	public void setLoadingaddressid(int loadingaddressid) {
		this.loadingaddressid = loadingaddressid;
	}
	public int getUnloadingaddressid() {
		return unloadingaddressid;
	}
	public void setUnloadingaddressid(int unloadingaddressid) {
		this.unloadingaddressid = unloadingaddressid;
	} 
	
	

}
