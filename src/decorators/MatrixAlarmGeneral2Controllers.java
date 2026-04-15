package decorators;

import picanto.Picanto;

public class MatrixAlarmGeneral2Controllers extends Picanto{
	Picanto picanto;

	public MatrixAlarmGeneral2Controllers(Picanto picanto){
		this.picanto = picanto;
	}

	public double cost(){
		return 205000 + picanto.cost();
	}
}
