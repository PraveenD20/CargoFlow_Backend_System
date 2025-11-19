package com.alpha.CargoFlow.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

public class UnloadingDTO {
	@FutureOrPresent
	private LocalDate unloadingdate;
	@NotNull
	private LocalTime unloadingtime;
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
 
	
	

}
