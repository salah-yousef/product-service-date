package com.example.controller;

import java.util.Date;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.bean.Product;

@RestController
@RequestMapping("/rest/api/products/date")
public class ProductDateController {
	
	@PostMapping
	public @ResponseBody Product addDateToProduct(@RequestBody Product product) {
		Product receivedProduct = product;
		receivedProduct.setDate(new Date(System.currentTimeMillis()));
		return receivedProduct;
		
	}
}
