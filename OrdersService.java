package com.alpha.CargoFlow.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.query.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.alpha.CargoFlow.dto.LoadingDTO;
import com.alpha.CargoFlow.dto.OrdersDTO;
import com.alpha.CargoFlow.dto.ResponseStructure;
import com.alpha.CargoFlow.dto.UnloadingDTO;
import com.alpha.CargoFlow.entity.Address;
import com.alpha.CargoFlow.entity.Cargo;
import com.alpha.CargoFlow.entity.Carrier;
import com.alpha.CargoFlow.entity.Loading;
import com.alpha.CargoFlow.entity.Orders;
import com.alpha.CargoFlow.entity.Truck;
import com.alpha.CargoFlow.entity.Unloading;
import com.alpha.CargoFlow.exception.AddressNotFoundException;
import com.alpha.CargoFlow.exception.CarrierNotFoundException;
import com.alpha.CargoFlow.exception.OrderNotFoundException;
import com.alpha.CargoFlow.exception.TruckNotFoundException;
import com.alpha.CargoFlow.exception.TruckOverLoadedException;
import com.alpha.CargoFlow.repository.AddressRepository;
import com.alpha.CargoFlow.repository.CargoRepository;
import com.alpha.CargoFlow.repository.CarrierRepository;
import com.alpha.CargoFlow.repository.LoadingRepository;
import com.alpha.CargoFlow.repository.OrdersRepository;
import com.alpha.CargoFlow.repository.TruckRepository;
import com.alpha.CargoFlow.repository.UnLoadingRepository;

@Service
public class OrdersService {
	
	  @Autowired
	  private CargoRepository cargorepository;
	  @Autowired
	  private OrdersRepository ordersrepository;
	  @Autowired
	  private AddressRepository addressrepository;
	  @Autowired
	  private LoadingRepository loadingrepository;
	  @Autowired
	  private UnLoadingRepository unloadingrepository;
	  @Autowired
	  private CarrierRepository carrierrepository;
	  @Autowired
	  private TruckRepository truckrepository;
	  
//	  private CargoRepository cargorepository;
	
	  //PLACE ORDER

	   public ResponseEntity<ResponseStructure<Orders>> PlaceOrders(OrdersDTO orderDto) {
		     
		   Orders orders=new Orders();
		
		   orders.setOrderdate(orderDto.getOrderdate());
		   orders.setOrderstatus(orderDto.getOrderstatus());
		   double cost=100*( orderDto.getWeight()*orderDto.getCargococunt());
		   orders.setOrdercost(cost);
		   
		   Cargo cargo= new Cargo();
//		   cargo.setId(orderDto.getCargoid());
		   cargo.setCargoname(orderDto.getCargoname());
		   cargo.setDescription(orderDto.getCargodescrption());
		   cargo.setCount(orderDto.getCargococunt());
		   cargo.setWeight(orderDto.getWeight());
		   cargorepository.save(cargo);
		   orders.setCargo(cargo);
		   
		   Address loadaddress= addressrepository.findById(orderDto.getLoadingaddressid()).orElseThrow(()->new AddressNotFoundException("Address with id "+ orderDto.getLoadingaddressid()+" is not Found"));
		    
		   Loading loading=new Loading();
		   loading.setAddress(loadaddress);
		  
		   loadingrepository.save(loading);
		   orders.setLoading(loading);
		   
		   Address unloadaddress=addressrepository.findById(orderDto.getUnloadingaddressid()).orElseThrow(()-> new AddressNotFoundException("Address with id "+ orderDto.getLoadingaddressid()+" is not Found") );
		   
		   Unloading unloading=new Unloading();
		   unloading.setAddress(unloadaddress);
		   
		   unloadingrepository.save(unloading);
		   orders.setUnloading(unloading);
		   
		   
		   ordersrepository.save(orders);
		   
		   ResponseStructure<Orders> rs=new ResponseStructure<Orders>();
		   rs.setStatuscode(HttpStatus.OK.value());
		   rs.setMessage("Order with id "+orders.getOrderid()+" is saved");
		   rs.setData(orders);
		   
		   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);

	   }
	
	// ASSIGNING A CARRIER TO THE ORDER   
	   public ResponseEntity<ResponseStructure<Orders>> UpdateOrderByAssigningCarrier(int orderid,int truckid) {
		   
		   Orders orders=ordersrepository.findById(orderid).orElseThrow(()->new OrderNotFoundException("Order with id "+orderid+" is Not Found"));
//		   Carrier carrier=carrierrepository.findById(carrierid).orElseThrow(()-> new CarrierNotFoundException("Carrier with id "+carrierid+" is not Found"));
		   Truck truck=truckrepository.findById(truckid).orElseThrow(()-> new TruckNotFoundException("Truck with id "+truckid+" is Not Found"));
		   
		   
		   double truckcapacity=truck.getCapacity();
		   double orderweight=orders.getCargo().getWeight()*orders.getCargo().getCount();
		   
		   if(truckcapacity>orderweight) {
			   
			   truck.setCapacity( truck.getCapacity()-orderweight);
			   orders.setCarrier(truck.getCarrier());
			   //orders.setOrderstatus("Carrier_Assigned");
			   truck.setStatus("IN_TRANSIT");
               truckrepository.save(truck)	;
               ordersrepository.save(orders);
               
               ResponseStructure<Orders> rs=new ResponseStructure<Orders>();
    		   rs.setStatuscode(HttpStatus.OK.value());
    		   rs.setMessage("Order with id "+orderid+" is UPDATED By assigning Carrier with id "+truck.getCarrier().getId()+"  ");
    		   rs.setData(orders);
    		   
    		   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);
               
		    }
		   else {
			    
			   throw new TruckOverLoadedException("Truck with id "+truck.getId()+" is Overloaded");
			   
		        }
		   
	   }
	   
	   //*	   UPDATE ORDER BY LOADING DETAILS(DATE AND TIMNE)
	   
	   public ResponseEntity<ResponseStructure<Orders>> UpdateOrderByLoadingDateTime( int orderid,LoadingDTO loadingdto) {
		   
		     
		   Orders orders=ordersrepository.findById(orderid).orElseThrow(()-> new OrderNotFoundException("Order with id "+orderid+" is not Found"));
		   orders.getLoading().setLoadingdate( loadingdto.getLoadingdate());
		   orders.getLoading().setLoadingtime(loadingdto.getLoadingtime());
		   orders.setOrderstatus("Pending");
		   
		   ordersrepository.save(orders);
 
		   ResponseStructure<Orders> rs=new ResponseStructure<Orders>();
		   
		   rs.setStatuscode(HttpStatus.OK.value());
		   rs.setMessage("Order with id "+orderid+" is UPDATED By assigning Loading Date and Time ");
		   rs.setData(orders);
		   
		   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);
           
		   
		   
	   }
	      
	   public ResponseEntity<ResponseStructure<Orders>> UpdateOrderByUnLoadingDateTime(int orderid,UnloadingDTO unloadinddto) {
		     
		   Orders orders=ordersrepository.findById(orderid).orElseThrow(()-> new OrderNotFoundException("Order with id "+orderid+" is not Found"));
		   orders.getUnloading().setUnloadingdate( unloadinddto.getUnloadingdate());
		   orders.getUnloading().setUnloadingtime(unloadinddto.getUnloadingtime());
		   orders.setOrderstatus("Pending");
		   ordersrepository.save(orders);
 
		   ResponseStructure<Orders> rs=new ResponseStructure<Orders>();
		   
		   rs.setStatuscode(HttpStatus.OK.value());
		   rs.setMessage("Order with id "+orderid+" is UPDATED By assigning Unloading Date and Time ");
		   rs.setData(orders);
		   
		   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);
        
	   }
	   
	   //CANCEL ORDER
	   
	   
	   public ResponseEntity<ResponseStructure<Orders>> CancelOrder(int orderid) {
		   Orders orders=ordersrepository.findById(orderid).orElseThrow(()-> new OrderNotFoundException("Order with id "+orderid+" is not Found"));
		   
		   if((orders.getOrderstatus().equals("Placed"))){
			   
			   orders.setOrderstatus("Cancelled");
			  			   
			   ResponseStructure<Orders> rs=new ResponseStructure<Orders>();
			   
			   rs.setStatuscode(HttpStatus.OK.value());
			   rs.setMessage("Order with id "+orderid+"  Cancelled ");
			   rs.setData(ordersrepository.save(orders));
			   
			   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);
			   
		   }
		   else {
			   
               ResponseStructure<Orders> rs=new ResponseStructure<Orders>();
			   
			   rs.setStatuscode(HttpStatus.OK.value());
			   rs.setMessage("Order with id "+orderid+" Can not Be Cancelled cause Order is already  "+orders.getOrderstatus()+" ");
			   rs.setData(orders);
			   
			   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);
		   }
	   }
	   
	   
	   //GET ALL ORDERS
	   
	   public ResponseEntity<ResponseStructure<Orders>> GetAllOrders() {
		   
		   List<Orders> orderlist=ordersrepository.findAll();
		   
		   List<Orders> canlist=new ArrayList<Orders>();
		   ResponseStructure<Orders> rs=new ResponseStructure<Orders>();
		   for(Orders o:orderlist) {
			   
			   if(o.getOrderstatus().equals("Cancelled")) {
				   canlist.add(o);
			   }
			   rs.setStatuscode(HttpStatus.OK.value());
			   rs.setMessage("Order with id "+o.getOrderid()+"  is Cancelled ");
			   rs.setData(o);
			   
		   }
		   
		   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);
	   }
	   
	   
	   
	   						
//	   public void serLoadingDateTime(@RequestBody LoadingDTO loadingdto) {
//		   
//		   
//		   Loading loading=new Loading();
//		   loading.setLoadingdate(loadingdto.getLoadingdate());
//           loading.setLoadingtime(loadingdto.getLoadingtime());
//		   // loadingrepository.save(lo)
//	   }
	   
	   
	   
	   
	
}
