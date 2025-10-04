package com.shristi.constr;

import java.util.stream.Stream;

//import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AbstractApplicationContext context =  new AnnotationConfigApplicationContext("com.shristi.constr");
		
		Stream.of(context.getBeanDefinitionNames()).forEach(System.out::println);
		
		Student student = (Student) context.getBean("student");
		
		System.out.println(student);
		
		context.close();
		

	}

}
