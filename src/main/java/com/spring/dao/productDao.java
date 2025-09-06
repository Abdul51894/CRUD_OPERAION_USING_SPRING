package com.spring.dao;


import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Component;

import com.spring.entity.Product;

@Component
public class productDao {
	
	@Autowired 
	private HibernateTemplate hibernateTemplate;
	
	
	//add Products
	@Transactional
	public void createProduct(Product product) {
		
		this.hibernateTemplate.saveOrUpdate(product);
	}
	
	//get all products
	
	public List<Product> getProduct(){
		
		List<Product> all = this.hibernateTemplate.loadAll(Product.class);
		return all;
	}
	
	//delete product
	@Transactional
	public void deleteProdect(int pId) {
		
		Product p = this.hibernateTemplate.load(Product.class, pId);
		this.hibernateTemplate.delete(p);
	}
	
	public Product getSingleProduct(int pId) {
		
		Product p = this.hibernateTemplate.get(Product.class, pId);
		return p;
	}
}
