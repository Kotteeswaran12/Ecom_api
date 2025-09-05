package com.Ecom.website1.Controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.Ecom.website1.Model.Products;
import com.Ecom.website1.Service.ProductService;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {
	@Autowired
	private ProductService service;

	@GetMapping("/products")
	public ResponseEntity<List<Products>> GetAllProduct() {
		return new ResponseEntity<>(service.GetAllProduct(), HttpStatus.OK);
	}

	@GetMapping("/product/{id}")
	public ResponseEntity<Products> Getproductbyid(@PathVariable int id) {

		Products prod = service.Getproductbyid(id);
		if (prod != null) {
			return new ResponseEntity<>(prod, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(prod, HttpStatus.NOT_FOUND);
		}
	}

	@PostMapping("/product")
	public ResponseEntity<?> AddProducts(@RequestPart Products product, @RequestPart MultipartFile imageFile)
			throws IOException {
		Products prod = service.AddProducts(product, imageFile);
		try {
			
			return new ResponseEntity<>(prod, HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/product/{productId}/image")
	public ResponseEntity<byte[]> GetImageBYid(@PathVariable int productId){
		Products prod = service.GetImageBYid(productId);
		byte[] imageFile=prod.getImageData();
		
		return ResponseEntity .ok()
//					.contentType(MediaType.valueOf(prod.getImageType()))
					.body(imageFile);
					
	}
	
	@PutMapping("product/{id}")
	public ResponseEntity<String> UpdateUsingid(@PathVariable String id, @RequestPart Products product, @RequestPart MultipartFile imageFile) {
		//TODO: process PUT request
		
		Products prod;
		try {
			prod = service.UpdateUsingid(id,product,imageFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			return new ResponseEntity<>("not update",HttpStatus.INTERNAL_SERVER_ERROR);
		}
		if(prod != null)
				return new ResponseEntity<>("Updated",HttpStatus.OK);
		else
				return new ResponseEntity<>("not update",HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	
	
	@DeleteMapping("product/{id}")
	public ResponseEntity<String> DeleteByid(@PathVariable int id){
		Products prod = service.Getproductbyid(id);
		if(prod!=null) {
			 service.DeleteByid(id);
			 return new ResponseEntity<>("deleted",HttpStatus.OK);
			 
			
		}else {
			return new ResponseEntity<>("not deleted",HttpStatus.NOT_IMPLEMENTED);
		}
	}
	
	@GetMapping("/products/search")
	public ResponseEntity<List<Products>> searchProducts(String keyword){
		System.out.println("searching with "+ keyword);
		List<Products> prod =service.searchProducts(keyword);
		return new ResponseEntity<>(prod,HttpStatus.OK);
	}
	
	

}