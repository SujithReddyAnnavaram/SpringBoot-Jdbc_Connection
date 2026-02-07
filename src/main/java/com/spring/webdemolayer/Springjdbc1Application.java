package com.spring.webdemolayer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import com.spring.repo.Dao;


@SpringBootApplication
@ComponentScan(basePackages = "com.spring")
public class Springjdbc1Application {

	public static void main(String[] args) {
		
		ConfigurableApplicationContext container = 
				SpringApplication.run(Springjdbc1Application.class, args);
		
		Dao daolayer=container.getBean(Dao.class);
		
		daolayer.employee().forEach(e->System.out.println(e));
		
		
//		List<Employee> emp=new ArrayList<>();
//		 
//		emp=daolayer.employee();
//		
//		Iterator<Employee> itr=emp.iterator();
//		
//		while(itr.hasNext()) {
//			System.out.println(itr.next());
//		}
		
//		daolayer.employee().forEach(e->(System.out.println(e));
	}

}
