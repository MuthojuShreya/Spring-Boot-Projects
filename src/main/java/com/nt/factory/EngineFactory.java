package com.nt.factory;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;

import com.nt.sbeans.DieselEngine;
import com.nt.sbeans.ElectricEngine;
import com.nt.sbeans.IEngine;
import com.nt.sbeans.PetrolEngine;

public class EngineFactory implements FactoryBean<IEngine> {
      @Value("${engg.type}")
      private String type;
	
	@Override
	public IEngine getObject() throws Exception {
		System.out.println("EngineFactory.getObject()");
		switch(type) {
		case "petrol":
			return new PetrolEngine();
		case "diesel":
			return new DieselEngine();
		case "eletric":
			return new ElectricEngine();
		default :
			throw new IllegalArgumentException("invalid engine type");
		}
	}

	@Override
	public Class<?> getObjectType() {
		System.out.println("EngineFactory.getObjectType()");
		return IEngine.class;
	}
	
	@Override
	public boolean isSingleton() {
		System.out.println("EngineFactory.isSingleton()");
		return true;
		
	}
}
