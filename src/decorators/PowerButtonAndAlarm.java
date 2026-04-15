package decorators;

import picanto.Picanto;

public class PowerButtonAndAlarm extends Picanto{
	Picanto picanto;

	public PowerButtonAndAlarm(Picanto picanto){
		this.picanto = picanto;
	}

	public double cost(){
		return 1500000 + picanto.cost();
	}
}
