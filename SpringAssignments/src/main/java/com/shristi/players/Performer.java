package com.shristi.players;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Performer {
@Autowired
@Qualifier("violin")//by type

private IInstrument instrument;

@Autowired
//by name
private IInstrument guitar;

private IInstrument kinstrument;
//by constructor
public Performer(@Qualifier("keyboard")  IInstrument kinstrument) {
	super();
	this.kinstrument = kinstrument;
}


void playSong(String type,String song){ 
    // type.equals violin call violin class method or guitar or keyboard 
	switch(type.toLowerCase()) {
	case "violin":
		instrument.play(song);
		break;
	case "guitar":
		guitar.play(song);
		break;
		
	case "keyboard":
		kinstrument.play(song);
		break;
	default:
		System.out.println("Wrong inputs");
		
	}
	
} 


}
