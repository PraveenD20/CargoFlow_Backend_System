package com.alpha.CargoFlow.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.alpha.CargoFlow.dto.ResponseStructure;
import com.alpha.CargoFlow.entity.Address;
import com.alpha.CargoFlow.entity.Truck;
import com.alpha.CargoFlow.exception.AddressNotFoundException;
import com.alpha.CargoFlow.repository.AddressRepository;

@Service
public class AddressService {
	@Autowired
	private AddressRepository addressrepository;
	
	
	public ResponseEntity<ResponseStructure<Address>> SaveAddress(Address address) {
		
		Optional<Address>opt= addressrepository.findById(address.getId());
		ResponseStructure<Address> rs=new ResponseStructure<Address>();

		if(opt.isPresent()) {

			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage("Address with id: "+address.getId()+" is already Exist");
			rs.setData(opt.get());

		}
		else {
			addressrepository.save(address);
			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage(" Address with id: "+address.getId()+" is Saved");
			rs.setData(address);
		}
		
		return new ResponseEntity<ResponseStructure<Address>>(rs,HttpStatus.OK);
		
	}
	
	
	public ResponseEntity<ResponseStructure<Address>> FindAddress( int id) {
		Address address=addressrepository.findById(id).orElseThrow(()-> new AddressNotFoundException("Address with id"+id+" is not found"));
		
		ResponseStructure<Address> rs=new ResponseStructure<Address>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Address is found");
		rs.setData(address);
	    return new ResponseEntity<ResponseStructure<Address>>(rs,HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<Address>> DeleteAddress( int id) {
        Address address=addressrepository.findById(id).orElseThrow(()-> new AddressNotFoundException("Address with id"+id+" is not found"));
		
		ResponseStructure<Address> rs=new ResponseStructure<Address>();
		addressrepository.deleteById(id);
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Address with id"+id+" is deleted ");
		rs.setData(address);
	    return new ResponseEntity<ResponseStructure<Address>>(rs,HttpStatus.OK);
		
		
	}

}
