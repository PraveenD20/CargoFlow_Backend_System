package com.alpha.CargoFlow.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.CargoFlow.dto.ResponseStructure;
import com.alpha.CargoFlow.entity.Carrier;
import com.alpha.CargoFlow.entity.Truck;
import com.alpha.CargoFlow.repository.CarrierRepository;
import com.alpha.CargoFlow.repository.TruckRepository;
import com.alpha.CargoFlow.exception.CarrierNotFoundException;
import com.alpha.CargoFlow.exception.TruckNotFoundException;

@Service
public class TruckService {
	@Autowired
	private TruckRepository truckrepository;
	@Autowired
	private CarrierRepository carrierrepository;
	
	
	public ResponseEntity<ResponseStructure<Truck>> SaveTruck(Truck truck) {
		
		Optional<Truck>opt=truckrepository.findById(truck.getId());
		ResponseStructure<Truck> rs=new ResponseStructure<Truck>();

		if(opt.isPresent()) {

			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage("truck with id: "+truck.getId()+" is already Exist");
			rs.setData(opt.get());

		}
		else {
			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage(" Truck with id: "+truck.getId()+" is Saved");
			rs.setData(	truckrepository.save(truck));
		}
		
		return new ResponseEntity<ResponseStructure<Truck>>(rs,HttpStatus.OK);
		
	}


	public ResponseEntity<ResponseStructure<Truck>> FindTruck(int id) {
		Truck truck=truckrepository.findById(id).orElseThrow(()->new TruckNotFoundException("Truck with id: "+id+" is not found"));
		ResponseStructure<Truck>rs=new ResponseStructure<Truck>();
		
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Truck with given id: " +id+" is found");
		rs.setData(truck);
		return new ResponseEntity<ResponseStructure<Truck>>(rs,HttpStatus.OK);
	}
	
	 public ResponseEntity<ResponseStructure<Truck>> DeleteTruck(int id) {
		 Truck truck=truckrepository.findById(id).orElseThrow(()->new TruckNotFoundException("Truck with id: "+id+" is not found"));
			ResponseStructure<Truck>rs=new ResponseStructure<Truck>();
			
			truckrepository.deleteById(id);
			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage("Truck with given id: " +id+" is deleted");
			rs.setData(truck);
			return new ResponseEntity<ResponseStructure<Truck>>(rs,HttpStatus.OK);
		 
	 }
	 
	 
	 public ResponseEntity<ResponseStructure<Truck>> UpdateTruckByCarrier(int truckid,int carrierid) {
		 
		 Truck truck=truckrepository.findById(truckid).orElseThrow(()-> new TruckNotFoundException("Truck with id "+truckid+" is Not Found"));
		 Carrier carrier=carrierrepository.findById(carrierid).orElseThrow(()-> new CarrierNotFoundException("Carrier with id "+carrierid+" is not Found"));
		 
		 truck.setCarrier(carrier);
		 truckrepository.save(truck);
		 
		 ResponseStructure<Truck>rs=new ResponseStructure<Truck>();
		 rs.setStatuscode(HttpStatus.OK.value());
		 rs.setMessage("Truck with given id: " +truckid+" is Updated "+" with Carrier of id"+carrierid+" is updated ");
		 rs.setData(truck);
		 return new ResponseEntity<ResponseStructure<Truck>>(rs,HttpStatus.OK);
		 
		 
	 }
	
	
	

}
