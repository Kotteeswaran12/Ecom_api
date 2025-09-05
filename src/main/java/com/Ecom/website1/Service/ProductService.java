package com.Ecom.website1.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.Ecom.website1.Model.Products;
import com.Ecom.website1.Repository.ProductRepo;

@Service
public class ProductService {
	@Autowired
	private ProductRepo repo;
	
	public List<Products> GetAllProduct(){
		return repo.findAll();
	}

	public Products Getproductbyid(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	public Products AddProducts(Products product, MultipartFile imageFile) throws IOException {
		// TODO Auto-generated method stub
		product.setImageName(imageFile.getOriginalFilename());
		product.setImageType(imageFile.getContentType());
		product.setImageData(imageFile.getBytes());	
		return repo.save(product);
		
	}

	public Products GetImageBYid(int productId) {
		// TODO Auto-generated method stub
		return repo.findById(productId).orElse(null);
	}

	public Products UpdateUsingid(String id, Products product, MultipartFile imageFile) throws IOException {
		// TODO Auto-generated method stub
		product.setImageName(imageFile.getOriginalFilename());
		product.setImageName(imageFile.getName()); 
		product.setImageData(imageFile.getBytes());
		return repo.save(product);
	}

	public void DeleteByid(int id) {
		// TODO Auto-generated method stub
		 repo.deleteById(id);
	}

	public List<Products> searchProducts(String keyword) {
		// TODO Auto-generated method stub
		return repo.searchProducts(keyword);
	}

	
}

