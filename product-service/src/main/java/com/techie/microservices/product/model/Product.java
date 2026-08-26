package com.techie.microservices.product.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(value = "product")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Product {

    @Id
    private String id;
    private String skuCode;
    private String name;
    private String description;
    private BigDecimal price;
	public String getName() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getId() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getDescription() {
		// TODO Auto-generated method stub
		return null;
	}
	public BigDecimal getPrice() {
		// TODO Auto-generated method stub
		return null;
	}
	public char[] getSkuCode() {
		// TODO Auto-generated method stub
		return null;
	}
	public void builder() {
		// TODO Auto-generated method stub
		
	}
	public void skuCode(String skuCode2) {
		// TODO Auto-generated method stub
		
	}
	public void name(String name2) {
		// TODO Auto-generated method stub
		
	}
	public void description(String description2) {
		// TODO Auto-generated method stub
		
	}
	public void price(BigDecimal price2) {
		// TODO Auto-generated method stub
		
	}
	public void build() {
		// TODO Auto-generated method stub
		
	}


}
