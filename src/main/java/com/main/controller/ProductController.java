package com.main.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.main.dto.ProductDto;
import com.main.sevice.ProductServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/productController")
@RequiredArgsConstructor
public class ProductController {

	private final ProductServiceImpl impl;
	
	@PostMapping("/save")
    public ProductDto saveProduct(@RequestBody 	ProductDto dto) {
    	
    	ProductDto product = impl.addProduct(dto);
    	return product;
    	
    }
    @GetMapping("/products/{prodId}")
    public ProductDto getById(@PathVariable("prodId") Long prodId) {
    	
    	ProductDto id = impl.getById(prodId);
		return id;
    	
    }
    @GetMapping("/getAll")
    public List<ProductDto> getAll(){
    	
    	
    	return impl.getAllProduct();
    }
    
    @DeleteMapping("/delete/{prodId}")
    public void deleteById(@PathVariable("prodId") Long prodId) {
    	
    	
    	impl.deleteById(prodId);
    	
    }
    @PutMapping("/update/{prodId}")
    public ProductDto updateById(@PathVariable("prodId") Long prodId,@RequestBody ProductDto productDto) {
    	
    	
	ProductDto update = impl.update(prodId, productDto);
	
	return update;
    	
    }
}
