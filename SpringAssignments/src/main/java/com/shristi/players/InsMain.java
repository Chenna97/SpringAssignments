package com.shristi.players;

import java.util.stream.Stream;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class InsMain {

	public static void main(String[] args) {
		
		
		AbstractApplicationContext songcontext = new AnnotationConfigApplicationContext("com.shristi.players");
		Stream.of(songcontext.getBeanDefinitionNames()).forEach(System.out::println);
		
		System.out.println();
		
	Performer perform = (Performer)	songcontext.getBean("performer");
	
	perform.playSong("violin", "Roja");//by violin
	
	perform.playSong("guitar", "Amrutha");

	perform.playSong("keyboard", "Samajavaragamana");
	
	songcontext.close();
		
		

	}

}
