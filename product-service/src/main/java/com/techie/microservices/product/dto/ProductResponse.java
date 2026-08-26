package com.techie.microservices.product.dto;

import java.math.BigDecimal;

public record ProductResponse(String id,
                              String name,
                              String description,
                              BigDecimal price) {

//	public ProductResponse(String id2, String name2, String description2, BigDecimal price2) {
//		// TODO Auto-generated constructor stub
//	}
    // No additional methods or fields are needed here
}
