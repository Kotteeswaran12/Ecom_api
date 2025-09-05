package com.Ecom.website1.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.Ecom.website1.Model.Products;

@Repository
public interface ProductRepo extends JpaRepository<Products, Integer>{

	/* public List<Products> searchProducts(String keyword); */
	
//	@Query("SELECT p from Products p WHERE "+
//	"LOWER(p.name) LIKE LOWER(CONCAT('%',:keyword,'%')) OR"
//	"LOWER(p.brand) LIKE LOWER(CONCAT('%',:keyword ,'%')) OR"+
//	"LOWER(p.description) LIKE LOWER(CONCAT('%',:keyword,'%')) OR"+
//	"LOWER(p.category) LIKE LOWER(CONCAT('%',:keyword,'%')) OR"
			//)
	
	
	@Query("SELECT p from Products p WHERE "+
			"LOWER(p.name) LIKE LOWER( CONCAT('%',:keyword , '%')) OR "+
			"LOWER(p.brand) LIKE LOWER( CONCAT('%',:keyword , '%')) OR "+
			"LOWER(p.description) LIKE LOWER( CONCAT('%',:keyword , '%')) OR " +
			"LOWER(p.category) LIKE LOWER( CONCAT('%',:keyword , '%'))  "
			
			)
	List<Products> searchProducts(String keyword);
	

}
