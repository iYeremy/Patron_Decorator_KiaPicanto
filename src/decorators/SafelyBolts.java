package decorators;

import picanto.Picanto;

public class SafelyBolts extends Picanto{
	Picanto picanto;

	public SafelyBolts(Picanto picanto){
		this.picanto = picanto;
	}

	public double cost(){
		return 156100 + picanto.cost();
	}
}
