package decorators;

import picanto.Picanto;

public class Mesh extends Picanto{
	Picanto picanto;

	public Mesh(Picanto picanto){
		this.picanto = picanto;
	}

	public double cost(){
		return 110000 + picanto.cost();
	}
}
