package com.shristi.figures;

import java.util.stream.Stream;

import org.springframework.beans.BeansException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class ShapeMain {

	public static void main(String[] args) {
		
		try (AbstractApplicationContext autocontext = new AnnotationConfigApplicationContext("com.shristi.figures")) {
			Stream.of(autocontext.getBeanDefinitionNames()).forEach(System.out::println);;
			
ShapeFactory spFactory=	autocontext.getBean("shapeFactory",ShapeFactory.class);

spFactory.printArea("s",2, 4);
spFactory.printArea("t", 4, 6);
spFactory.printArea("r", 4, 6);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
