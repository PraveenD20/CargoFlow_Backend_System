package com.alpha.CargoFlow.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.CargoFlow.dto.ResponseStructure;

@RestControllerAdvice
public class GloabalExceptionHandler {

	@ExceptionHandler(CarrierNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleCarrierNotFoundException() {
		ResponseStructure<String> rs=new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Carrier Not Found");
		rs.setData( "NOT_FOUND");
		return new ResponseEntity<ResponseStructure<String>>(rs, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(TruckNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleTruckNotFoundException() {
		ResponseStructure<String> rs=new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Truck Not Found");
		rs.setData( "NOT_FOUND");
		return new ResponseEntity<ResponseStructure<String>>(rs, HttpStatus.NOT_FOUND);
	}


	@ExceptionHandler(DriverNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleDriverNotFoundException() {
		ResponseStructure<String> rs=new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Driver Not Found");
		rs.setData( "NOT_FOUND");
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.NOT_FOUND);

	}
	@ExceptionHandler(AddressNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleAddressNotFoundException() {
		ResponseStructure<String> rs=new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Address Not Found");
		rs.setData( "NOT_FOUND");
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.NOT_FOUND);
		
	}
	@ExceptionHandler(CargoNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleCargoNotFoundexception() {
		
		ResponseStructure<String> rs=new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Cargo Not Found");
		rs.setData( "NOT_FOUND");
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.NOT_FOUND);
		
		
	}
	
	@ExceptionHandler(OrderNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleOrderNotFoundException() {
		
		ResponseStructure<String> rs=new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Cargo Not Found");
		rs.setData( "NOT_FOUND");
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.NOT_FOUND);
	}

	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ResponseStructure<Map<String, String>>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex)
	{
		List<ObjectError> errors = ex.getAllErrors();
		Map<String, String> errorMap = new HashMap<String, String>();
		for(ObjectError objectError : errors) {
			FieldError fieldError = (FieldError) objectError;
			errorMap.put(fieldError.getField(), objectError.getDefaultMessage());
		}
		
		ResponseStructure<Map<String, String>> responseStructure = new ResponseStructure<Map<String, String>>();
		responseStructure.setStatuscode(HttpStatus.NOT_ACCEPTABLE.value());
		responseStructure.setMessage("INVALID DATA ENTERED");
		responseStructure.setData(errorMap);
		
		return new  ResponseEntity <ResponseStructure<Map<String, String>>>(responseStructure,HttpStatus.OK);
	}



}
