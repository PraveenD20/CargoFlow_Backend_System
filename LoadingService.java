package com.alpha.CargoFlow.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alpha.CargoFlow.entity.Loading;
import com.alpha.CargoFlow.repository.LoadingRepository;

@Service
public class LoadingService {
    @Autowired
	private LoadingRepository loadingrepository;
    
    
    public void SaveLoading(Loading loading) {
    	
    	loadingrepository.save(loading);
    	
    }
	
	
	
}
