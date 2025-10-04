package com.shristi.figures;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class ShapeFactory {
	@Autowired 
	@Qualifier("rectangle")
	//by type
	private IShape shape;
	@Autowired//by name autowirng
	private IShape square;
	
	 
	private IShape tshape;
	// by constructor
	public ShapeFactory( @Qualifier("triangle")   IShape tshape) {
		super();
		this.tshape = tshape;
	}



	void printArea(String choice, int x, int y){
		
		
		if(choice.toLowerCase().equals("s")) {
			square.area(x,y);
		}
		else if(choice.toLowerCase().equals("r")) {
			shape.area(x,y);
		}
		else if(choice.toLowerCase().equals("t")) {
		tshape.area(x,y);
		}
		
		
		else {
			System.out.println("Wrong Choice ");
		}
}
}