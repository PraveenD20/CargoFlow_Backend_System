package com.alpha.CargoFlow.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

public class LoadingDTO {
	@FutureOrPresent
   private LocalDate loadingdate;
	@NotNull
   private LocalTime loadingtime;
   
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
   
	
	
}
