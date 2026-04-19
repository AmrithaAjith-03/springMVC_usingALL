package spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import spring.model.Product;
import spring.repositor.productRepository;

@Service
public class productservice 
{
	@Autowired
	productRepository pRepository;
	public String savedata(Product p)
	{
		String savepro=pRepository.save(p);
		return savepro;
	}
	public List<Product>getallproducts()
	{
		List<Product> allproducts=pRepository.getallproduct();
		return allproducts;
	}
}
