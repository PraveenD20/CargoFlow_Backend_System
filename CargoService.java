package com.alpha.CargoFlow.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.CargoFlow.dto.ResponseStructure;
import com.alpha.CargoFlow.entity.Cargo;
import com.alpha.CargoFlow.exception.CargoNotFoundException;
import com.alpha.CargoFlow.repository.CargoRepository;

@Service
public class CargoService {
	@Autowired
	private CargoRepository cargorepository;
	
	
	public ResponseEntity<ResponseStructure<Cargo>> SaveCargo(Cargo cargo) {
		Optional<Cargo> opt=cargorepository.findById(cargo.getId());
		ResponseStructure<Cargo> rs=new ResponseStructure<Cargo>();
		
		if(opt.isPresent()) {
			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage(" Cargo With id "+cargo.getId()+" is already present ");
			rs.setData(cargo);
		}
		else {
			//cargorepository.save(cargo);
			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage(" Cargo With id "+cargo.getId()+"  is Saved");
			rs.setData(cargorepository.save(cargo));
		}
		return new ResponseEntity<ResponseStructure<Cargo>>(rs, HttpStatus.OK);
		
	}
	
    public ResponseEntity<ResponseStructure<Cargo>> Findcargo(int id) {
    	 Cargo cargo=cargorepository.findById(id).orElseThrow(()->new CargoNotFoundException("Cargo with id "+id+"  is not Found"));
    	 ResponseStructure<Cargo> rs=new ResponseStructure<Cargo>();
    	 rs.setStatuscode(HttpStatus.OK.value());
		 rs.setMessage(" Cargo With id "+id+" is Found");
		 rs.setData(cargo);
		 return new ResponseEntity<ResponseStructure<Cargo>>(rs, HttpStatus.OK);
    	
    }
    public ResponseEntity<ResponseStructure<Cargo>> DeleteCargo(int id) {
    	 Cargo cargo=cargorepository.findById(id).orElseThrow(()->new CargoNotFoundException("Cargo with id"+id+" is not Found"));
    	 ResponseStructure<Cargo> rs=new ResponseStructure<Cargo>();
    	 cargorepository.deleteById(id);
    	 rs.setStatuscode(HttpStatus.OK.value());
		 rs.setMessage(" Cargo With id "+id+" is Deleted");
		 rs.setData(cargo);
		 return new ResponseEntity<ResponseStructure<Cargo>>(rs, HttpStatus.OK);
    	
    	
    }
	
	
	
	
	
}
