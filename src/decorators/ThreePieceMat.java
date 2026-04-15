package decorators;

import picanto.Picanto;

public class ThreePieceMat extends Picanto{
	Picanto picanto;

	public ThreePieceMat(Picanto picanto){
		this.picanto = picanto;
	}

	public double cost(){
		return 92000 + picanto.cost();
	}
}
