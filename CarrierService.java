package com.alpha.CargoFlow.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.CargoFlow.dto.ResponseStructure;
import com.alpha.CargoFlow.entity.Carrier;
import com.alpha.CargoFlow.entity.Driver;
import com.alpha.CargoFlow.entity.Truck;
import com.alpha.CargoFlow.exception.CarrierNotFoundException;
import com.alpha.CargoFlow.exception.TruckNotFoundException;
import com.alpha.CargoFlow.repository.CarrierRepository;

@Service
public class CarrierService {
	@Autowired
	private CarrierRepository carrierrepository;

	public ResponseEntity<ResponseStructure<Carrier>> SaveCarrier(Carrier carrier) {
		
		Optional<Carrier>opt=carrierrepository.findById(carrier.getId());
		ResponseStructure<Carrier> rs=new ResponseStructure<Carrier>();

		if(opt.isPresent()) {

			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage("Carrier with id: "+carrier.getId()+" is already Exist");
			rs.setData(opt.get());

		}
		else {
			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage("Carrier with id: "+carrier.getId()+" is Saved");
			rs.setData(	carrierrepository.save(carrier));
		}
		return new ResponseEntity<ResponseStructure<Carrier>>(rs,HttpStatus.OK);
	 
	}

	public ResponseEntity<ResponseStructure<Carrier>> FindCarrier(int id) {
	 
		Carrier carrier=carrierrepository.findById(id).orElseThrow(()->new CarrierNotFoundException("Carrier with id: "+id+" is not found"));
		ResponseStructure<Carrier>rs=new ResponseStructure<Carrier>();
		
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Carrier with given id: " +id+" is found");
		rs.setData(carrier);
		return new ResponseEntity<ResponseStructure<Carrier>>(rs,HttpStatus.OK);
		 
	}
	
	public ResponseEntity<ResponseStructure<Carrier>> DeleteCarrier(int id) {
		Carrier carrier=carrierrepository.findById(id).orElseThrow(()->new CarrierNotFoundException("Carrier with id: "+id+" is not found"));
		ResponseStructure<Carrier>rs=new ResponseStructure<Carrier>();
		
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Carrier with given id: " +id+" is deleted");
		rs.setData(carrier);
		return new ResponseEntity<ResponseStructure<Carrier>>(rs,HttpStatus.OK);
		
	}

}
