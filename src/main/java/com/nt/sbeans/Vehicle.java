package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("vehicle")
public class Vehicle {
	@Qualifier("eFactory")
	@Autowired
	private IEngine engine;  //has-a-property
	
	//b.method
	public void journey(String startPlace,String destPlace) {
		System.out.println("journey started from"+startPlace);
	    engine.startEngine();
	    System.out.println("---------journey is going on from "+startPlace+" to "+destPlace+" --------");
	    System.out.println("journey stopped at :: +destPlace");
	    engine.stopEngine();
	    
	}

	
}
