package com.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.main.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long>{

}
