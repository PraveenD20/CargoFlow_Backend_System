package com.alpha.CargoFlow.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.CargoFlow.dto.ResponseStructure;
import com.alpha.CargoFlow.entity.Carrier;
import com.alpha.CargoFlow.entity.Driver;
import com.alpha.CargoFlow.entity.Truck;
import com.alpha.CargoFlow.exception.CarrierNotFoundException;
import com.alpha.CargoFlow.exception.DriverNotFoundException;
import com.alpha.CargoFlow.exception.TruckNotFoundException;
import com.alpha.CargoFlow.repository.CarrierRepository;
import com.alpha.CargoFlow.repository.DriverRepository;
import com.alpha.CargoFlow.repository.TruckRepository;

@Service
public class DriverService {

	@Autowired
	private DriverRepository driverrepository;
	@Autowired
	private TruckRepository truckrepository;
	@Autowired
	private CarrierRepository carrierrepository;


	//save operation for Driver
	public ResponseEntity<ResponseStructure<Driver>> SaveDriver(Driver driver) {
		
		Optional<Driver>opt=driverrepository.findById(driver.getId());
		ResponseStructure<Driver> rs=new ResponseStructure<Driver>();

		if(opt.isPresent()) {

			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage("Driver with id: "+driver.getId()+"is already Exist");
			rs.setData(opt.get());

		}
		else {
			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage("Driver with id: "+driver.getId()+"is Saved");
			rs.setData(driverrepository.save(driver));
		}
		return new ResponseEntity<ResponseStructure<Driver>>(rs,HttpStatus.OK);


	}


	public ResponseEntity<ResponseStructure<Driver>> FindDriver(int id) {
		// TODO Auto-generated method stub
		 Driver driver=driverrepository.findById(id).orElseThrow(()-> new DriverNotFoundException("Driver with id: "+id+" is not Found"));
		 ResponseStructure<Driver> rs=new ResponseStructure<Driver>();
		 
		 rs.setStatuscode(HttpStatus.OK.value());
		 rs.setMessage("Driver with id: "+id+" is  Found");
		 rs.setData(driver);
		 return new ResponseEntity<ResponseStructure<Driver>>(rs,HttpStatus.OK);

			
	}
   public ResponseEntity<ResponseStructure<Driver>> DeleteDriver(int id) {
	     Driver driver=driverrepository.findById(id).orElseThrow(()-> new DriverNotFoundException("Driver with id: "+id+" is not Found"));
		 ResponseStructure<Driver> rs=new ResponseStructure<Driver>();
		 
		 driverrepository.deleteById(id);
		 rs.setStatuscode(HttpStatus.OK.value());
		 rs.setMessage("Driver with id: "+id+" is  Deleted");
		 rs.setData(driver);
		 return new ResponseEntity<ResponseStructure<Driver>>(rs,HttpStatus.OK);	
	
}
   
   
   public ResponseEntity<ResponseStructure<Driver>> UpdateDriverByTruckandCarrier(int driverid,int truckid,int carrierid) {
	   
	   
	    Driver driver=driverrepository.findById(driverid).orElseThrow(()-> new DriverNotFoundException("Driver with id: "+driverid+" is not Found"));
	    Truck truck=truckrepository.findById(truckid).orElseThrow(()-> new TruckNotFoundException("Truck with id "+truckid+" is not found"));
	    Carrier carrier=carrierrepository.findById(carrierid).orElseThrow(()-> new CarrierNotFoundException("Carrier with id "+carrierid+" is not Found"));
		ResponseStructure<Driver> rs=new ResponseStructure<Driver>();
		
		driver.setTruck(truck);
		driver.setCarrier(carrier);
        driverrepository.save(driver);
        
        rs.setStatuscode(HttpStatus.OK.value());
		 rs.setMessage("Driver with id: "+driverid+" is  Updated by Assigning Truck with id "+truckid+" and also carrier with id "+carrierid+"  ");
		 rs.setData(driver);
		 return new ResponseEntity<ResponseStructure<Driver>>(rs,HttpStatus.OK);	

   }
   
   
   
   
   
}
