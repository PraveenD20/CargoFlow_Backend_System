package com.alpha.CargoFlow.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.CargoFlow.dto.OrdersDTO;
import com.alpha.CargoFlow.dto.ResponseStructure;
import com.alpha.CargoFlow.entity.Cargo;
import com.alpha.CargoFlow.entity.Orders;
import com.alpha.CargoFlow.service.CargoService;
import com.alpha.CargoFlow.service.OrdersService;

import jakarta.validation.Valid;

@RestController
public class CoustomerController {
	  
	@Autowired
	private CargoService cargoservice;
	@Autowired
	private OrdersService orderservice;
	
	
	@PostMapping("/placeorder")
	public ResponseEntity<ResponseStructure<Orders>> placeOrder(@Valid @RequestBody OrdersDTO orderDto) {
		return orderservice.PlaceOrders(orderDto);
		
	}

	@PostMapping("/cancelorder/{orderid}")
	public ResponseEntity<ResponseStructure<Orders>> cancelOrder(@Valid @PathVariable int orderid) {
		return orderservice.CancelOrder(orderid);
		
	}
	
	
	
}
