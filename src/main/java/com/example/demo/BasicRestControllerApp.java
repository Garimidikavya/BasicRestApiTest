package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicRestControllerApp {
	@RequestMapping(value="/test", produces=MediaType.APPLICATION_XML_VALUE)
public List<Product> getApi()
{
		ArrayList list = new ArrayList<>();
		list.add(new Product(8912,"Mobile",56000) );
		list.add(new Product(8911,"Laptop",75000) );
		list.add(new Product(8910,"DigitalPen",10000) );
		
	return list;
}
}
