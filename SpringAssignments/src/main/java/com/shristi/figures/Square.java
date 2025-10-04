package com.shristi.figures;



import org.springframework.stereotype.Component;
@Component
public class Square implements IShape {

	@Override
	public void area(int length, int breadth) {
		System.out.println("Area of Square :: "+ (length*length));
		
	}
	
	
		
		
	


}
