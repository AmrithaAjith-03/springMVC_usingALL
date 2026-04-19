package  spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.HttpServletBean;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import spring.model.Product;
import spring.service.productservice;

@Controller
public class ProductController 
{
	@Autowired
	productservice s;
	@RequestMapping("/register")
	public ModelAndView save(HttpServletRequest req,HttpServletResponse res)
	{
		String name=req.getParameter("ProductName");
		String date=req.getParameter("ExpiryDate");
		Product product=new Product();
		product.setProductName(name);
		product.setExpiryDate(date);
		String save=s.savedata(product);
		ModelAndView modelandview=new ModelAndView();
		modelandview.setViewName("home.jsp");
		modelandview.addObject("message",save);
		return modelandview;
		
	}
	
	

}
