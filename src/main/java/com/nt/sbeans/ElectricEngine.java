package com.nt.sbeans;

import org.springframework.stereotype.Component;

@Component("eEngine")
public class ElectricEngine implements IEngine  {

		public ElectricEngine() {
			System.out.println("ElectricEngine..0 param const");
		}

		@Override
		public void startEngine() {
			System.out.println("ElectricEngine. Electric Engine is started");
			
		}

		@Override
		public void stopEngine() {
			System.out.println("ElectricEngine. Electric Engine is started");
		}

	}
