package com.spring.controler;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.view.RedirectView;

import com.spring.dao.productDao;
import com.spring.entity.Product;

@Controller
public class MainControler {
	
	@Autowired
	private productDao productDao;
	
	@RequestMapping("/")
	public String home(Model model) {
		List<Product> product = this.productDao.getProduct();
		model.addAttribute("products", product);	
		return "index";
	}
	
	@RequestMapping("/add-product")
	public String addProdcut(Model model) {
		model.addAttribute("title", "Add product");
		return "add_product_form";
	}
	
	
	@RequestMapping(path = "/saveProduct", method = RequestMethod.POST)
	public RedirectView saveProduct(@ModelAttribute Product product, HttpServletRequest request) {
		System.out.println(product);
		this.productDao.createProduct(product);
		RedirectView redirectView = new RedirectView();
		redirectView.setUrl(request.getContextPath()+ "/");
		return redirectView;
	}
	
	
	@RequestMapping("/delete/{id}")
	public RedirectView deleteProduct(@PathVariable("id") int productId, HttpServletRequest request) {
		this.productDao.deleteProdect(productId);
		RedirectView redirectView = new RedirectView();
		redirectView.setUrl(request.getContextPath()+ "/");
		return redirectView;
	}
	
	@RequestMapping("/update/{id}")
	public String updateProduct(@PathVariable("id") int id, Model model) {
		
		Product sp = this.productDao.getSingleProduct(id);
		model.addAttribute("product", sp);
		return "updat_product_form";
	}
}
