package spring.repositor;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import spring.model.Product;

@Repository
public class productRepository 
{
	public String save(Product p)
	{
		Configuration cf=new Configuration().configure().addAnnotatedClass(Product.class);
		SessionFactory sf=cf.buildSessionFactory();
		Session sess=sf.openSession();
		Transaction tran=sess.beginTransaction();
		sess.save(p);
		tran.commit();
		sess.clear();
		sf.close();
		return "successfull";
		
	}
	public List<Product> getallproduct()
	{
		Configuration cf=new Configuration().configure().addAnnotatedClass(Product.class);
		SessionFactory sf=cf.buildSessionFactory();
		Session sess=sf.openSession();
		String hql="from Product";
		Query query=sess.createQuery(hql);
		List<Product>resultList=query.getResultList();
		return resultList;
	}
	
}
