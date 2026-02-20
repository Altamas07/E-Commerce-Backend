package com.main.sevice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.main.dto.ProductDto;
import com.main.mapper.ProductMapper;
import com.main.model.Product;
import com.main.repo.ProductRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	@Autowired
	private final ProductRepo productRepo;
	
	@Override
	public ProductDto addProduct(ProductDto productDto) {
		
		Product save = productRepo.save(ProductMapper.dtoToEntity(productDto));
		return ProductMapper.entityToDto(save);
	}

	@Override
	public List<ProductDto> getAllProduct() {
		List<Product> list = productRepo.findAll();
		return list.stream().map(ProductMapper::entityToDto).toList();
		
	
	}

	@Override
	public ProductDto getById(Long prodId) {
		Product product = productRepo.findById(prodId).orElseThrow(()-> new RuntimeException("Product not found"));
		return ProductMapper.entityToDto(product);
	}

	@Override
	public void deleteById(Long prodId) {
		productRepo.deleteById(prodId);
	}

	@Override
	public ProductDto update(Long id , ProductDto productDto) {
		Product product = productRepo.findById(id).orElseThrow(()-> new RuntimeException("Data not found"));
		product.setProdName(productDto.getProdName());
		product.setProdPrice(productDto.getProdPrice());
		product.setBrandName(productDto.getBrandName());
		product.setCategory(productDto.getCategory());
		product.setDescription(productDto.getDescription());
		product.setQuantity(productDto.getQuantity());
		productRepo.save(product);
		return ProductMapper.entityToDto(product);
	}

	

}
