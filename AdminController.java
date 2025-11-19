package com.alpha.CargoFlow.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.CargoFlow.dto.LoadingDTO;
import com.alpha.CargoFlow.dto.OrdersDTO;
import com.alpha.CargoFlow.dto.ResponseStructure;
import com.alpha.CargoFlow.dto.UnloadingDTO;
import com.alpha.CargoFlow.entity.Address;
import com.alpha.CargoFlow.entity.Carrier;
import com.alpha.CargoFlow.entity.Driver;
import com.alpha.CargoFlow.entity.Orders;
import com.alpha.CargoFlow.entity.Truck;
import com.alpha.CargoFlow.repository.OrdersRepository;
import com.alpha.CargoFlow.service.AddressService;
import com.alpha.CargoFlow.service.CarrierService;
import com.alpha.CargoFlow.service.DriverService;
import com.alpha.CargoFlow.service.OrdersService;
import com.alpha.CargoFlow.service.TruckService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.validation.Valid;
 
 
 
//@WebServlet("/admin")
@RestController
public class AdminController {
	
	//Carrier service
	@Autowired
	private  CarrierService carrierservice; 
	@Autowired
    private DriverService driverservice;
	@Autowired
	private TruckService truckservice;
    @Autowired
    private AddressService addressservice;
    
    @Autowired
    private OrdersService orderservice;
    
    
	
	@PostMapping("/savecarrier")
	public ResponseEntity<ResponseStructure<Carrier>> saveCarrier(@Valid @RequestBody Carrier carrier) {
		
		return carrierservice.SaveCarrier(carrier);
	}
	@GetMapping("/findcarrier/{id}")
    public ResponseEntity<ResponseStructure<Carrier>> findCarrier(@PathVariable int id) {
		return carrierservice.FindCarrier(id);
	}
	@DeleteMapping("/deletecarrier/{id}")
    public ResponseEntity<ResponseStructure<Carrier>> deleteCarrier(@PathVariable int id) {
		
		return carrierservice.DeleteCarrier(id);
	}
	
	
	
	@PostMapping("/savedriver")
	 public ResponseEntity<ResponseStructure<Driver>> saveDriver(@Valid @RequestBody Driver driver) {
		return driverservice.SaveDriver(driver); 
	 }
	@GetMapping("/finddriver/{id}")
	public ResponseEntity<ResponseStructure<Driver>> findDriver(@PathVariable int id){
		 return driverservice.FindDriver(id);
	}
	@DeleteMapping("/deletedriver/{id}")
	public ResponseEntity<ResponseStructure<Driver>> deleteDriver(@PathVariable int id){
		return driverservice.DeleteDriver(id);
	}
	
	
	
	
	@PostMapping("/savetruck")
	public ResponseEntity<ResponseStructure<Truck>> saveTruck(@Valid @RequestBody Truck truck) {
		
		return truckservice.SaveTruck(truck);
	}
	@GetMapping("/findtruck/{id}")
	public ResponseEntity<ResponseStructure<Truck>> findtruck(@PathVariable int id) {
		return truckservice.FindTruck(id);
	} 
	@DeleteMapping("/deletetruck/{id}")
	public ResponseEntity<ResponseStructure<Truck>> deleteTruck(@PathVariable int id){
		return truckservice.DeleteTruck(id);
		
	}
	
	
	@PostMapping("/saveaddres")
	public ResponseEntity<ResponseStructure<Address>> saveAddress(@RequestBody Address address) {
		return addressservice.SaveAddress(address);
	}
	
	@GetMapping("/findaddress/{id}")
	public ResponseEntity<ResponseStructure<Address>> findAddress(@PathVariable int id) {
		return addressservice.FindAddress(id);
	}
	
	@DeleteMapping("/deleteaddress/{id}")
	public ResponseEntity<ResponseStructure<Address>> deleteAddress(@PathVariable int id) {
		return addressservice.DeleteAddress(id);
	}
	
//	@PostMapping("/placeorder")
//	public ResponseEntity<ResponseStructure<Orders>> placeOrder(@RequestBody OrdersDTO orderDto) {
//		return orderservice.PlaceOrders(orderDto);
//		
//	}
	
	
	
	
	@PostMapping("/updatetruck/{truckid}/assigncarrier/{carrierid}")
	public ResponseEntity<ResponseStructure<Truck>> assigncarriertotruck(@PathVariable int  truckid,@PathVariable int carrierid) {
		
		 return truckservice.UpdateTruckByCarrier(truckid, carrierid);
		
	}
	
	@PostMapping("/updatedriver/{driverid}/assigntruck/{truckid}/assigncarrier/{carrierid}")
	public ResponseEntity<ResponseStructure<Driver>> UpdateDriverByTruckCarrier(@PathVariable int driverid,@PathVariable int truckid,@PathVariable int carrierid) {
		
		return driverservice.UpdateDriverByTruckandCarrier(driverid, truckid, carrierid);
		
	}
	
	@PostMapping("/updateorder/{orderid}/assigncarrier/{truckid}")
	public ResponseEntity<ResponseStructure<Orders>> UpdateOrderByAssigningCarrier(@PathVariable int orderid,@PathVariable int truckid) {
		     
		return orderservice.UpdateOrderByAssigningCarrier(orderid, truckid);
		 
	}
    
	@PostMapping("/updateorder/{orderid}/updateloading")
	public ResponseEntity<ResponseStructure<Orders>> updateOrderByLoadingDateTime(@PathVariable int orderid,@Valid @RequestBody LoadingDTO loadingdto) {
		return  orderservice.UpdateOrderByLoadingDateTime(orderid,loadingdto);
		
	}
	@PostMapping("updateorder/{orderid}/updateunloading")
	public ResponseEntity<ResponseStructure<Orders>> updateOrderByUnloadingDateTime(@PathVariable int orderid,@Valid @RequestBody UnloadingDTO unloadingdto) {
		return orderservice.UpdateOrderByUnLoadingDateTime(orderid,unloadingdto);
	}
	 
	@GetMapping("/seeallorder")
	public ResponseEntity<ResponseStructure<Orders>> getAllOrders() {
		return orderservice.GetAllOrders();
	}
	
}
