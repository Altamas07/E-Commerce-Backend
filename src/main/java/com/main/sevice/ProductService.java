package com.main.sevice;

import java.util.List;

import com.main.dto.ProductDto;

public interface ProductService  {

	public ProductDto addProduct(ProductDto productDto);
	public List<ProductDto> getAllProduct();
	public ProductDto getById(Long id);
	public void deleteById(Long id);
	ProductDto update(Long id, ProductDto productDto);
}
