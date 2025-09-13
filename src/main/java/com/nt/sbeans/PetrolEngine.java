package com.nt.sbeans;

import org.springframework.stereotype.Component;

@Component("pEngine")
public class PetrolEngine implements IEngine{
	
	public PetrolEngine() {
		System.out.println("PetrolEngine.0 param const");
	}
	
	public void startEngine() {
		System.out.println("PetrolEngine. petrol Engine is started");
	}

	@Override
	public void stopEngine() {
		System.out.println("PetrolEngine. petrol Engine is stopped");
		
	}

}
