package entities;

public class Triangle {
	
	/* classe Triangle para encapsulamentos de dados*/
	
	public double a;
	public double b;
	public double c;
	
	//Adding the calculation basis for the triangle's area

	public double area() {
		double p = (a + b + c) / 2.0;
		 return Math.sqrt(p * (p - a) * (p - b) * (p - c));
	}
	

}

