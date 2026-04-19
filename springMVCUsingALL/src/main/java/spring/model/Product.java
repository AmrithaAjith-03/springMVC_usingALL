package spring.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String productName;
	private String ExpiryDate;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getExpiryDate() {
		return ExpiryDate;
	}
	public void setExpiryDate(String expiryDate) {
		ExpiryDate = expiryDate;
	}
	@Override
	public String toString() {
		return "Product [id=" + id + ", productName=" + productName + ", ExpiryDate=" + ExpiryDate + "]";
	}
	public Product(String productName, String expiryDate) {
		super();
		
		this.productName = productName;
		ExpiryDate = expiryDate;
	}
	public Product() {
		super();
	}
	
	
	

}
