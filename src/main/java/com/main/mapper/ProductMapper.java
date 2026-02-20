package com.main.mapper;

import com.main.dto.ProductDto;
import com.main.model.Product;

public class ProductMapper {

	public static ProductDto entityToDto(Product product) {
		ProductDto productDto=new ProductDto();
		productDto.setProdName(product.getProdName());
		productDto.setProdPrice(product.getProdPrice());
		productDto.setBrandName(product.getBrandName());
		productDto.setCategory(product.getCategory());
		productDto.setDescription(product.getDescription());
		productDto.setQuantity(product.getQuantity());
		productDto.setAvailablity(product.isAvailablity());
		productDto.setProdId(product.getProdId());
		return productDto;
		
	}
	
	public static Product dtoToEntity(ProductDto productDto) {
		Product product=new Product();
		product.setProdName(productDto.getProdName());
		product.setProdPrice(productDto.getProdPrice());
		product.setBrandName(productDto.getBrandName());
		product.setCategory(productDto.getCategory());
		product.setDescription(productDto.getDescription());
		product.setQuantity(productDto.getQuantity());
		product.setAvailablity(productDto.isAvailablity());
		product.setProdId(productDto.getProdId());
		return product;
		
	}
}
