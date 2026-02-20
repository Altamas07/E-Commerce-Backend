package com.main.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {

	@JsonProperty(access = Access.READ_ONLY)
	private Long prodId;
	@NotEmpty(message = "product name can not be empty ")
	private String prodName;
	@NotEmpty(message="product price must be specified")
	private int prodPrice;
	@NotBlank(message = "product must be in a category")
	private String category;
	@NotEmpty(message = "You must provide some decription ")
	private String description;
	@NotNull(message = "brandname can not be null")
	private String brandName;

	private int quantity;
	private boolean availablity;
}
