package com.Ecom.website1.Model;

import java.util.Date;

import org.hibernate.annotations.GeneratorType;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Products {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String name;
	private String description;
	private String brand;
	private int price;
	private String category;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING ,  pattern = "DD-MM-YYY")
	private Date releaseDate;
	private boolean Available;
	private int Quantityle;
	
	private String imageName;
	private String imageType;
	@Lob
	private byte[] imageData;

	public Products() {
		super();
		// TODO Auto-generated constructor stub
	}
	

	public Products(int id, String name, String description, String brand, int price, String category, Date releaseDate,
			boolean Available, int Quantityle, String imageName, String imageType, byte[] imageData) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.brand = brand;
		this.price = price;
		this.category = category;
		this.releaseDate = releaseDate;
		this.Available = Available;
		this.Quantityle = Quantityle;
		this.imageName = imageName;
		this.imageType = imageType;
		this.imageData = imageData;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Date getReleasedate() {
		return releaseDate;
	}

	public void setReleasedate(Date releaseDate) {
		this.releaseDate = releaseDate;
	}

	public boolean isAvaiable() {
		return Available;
	}

	public void setAvaiable(boolean Available) {
		this.Available = Available;
	}

	public int getQuantity() {
		return Quantityle;
	}

	public void setQuantity(int Quantityle) {
		this.Quantityle = Quantityle;
	}

	public String getImageName() {
		return imageName;
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	public String getImageType() {
		return imageType;
	}

	public void setImageType(String imageType) {
		this.imageType = imageType;
	}

	public byte[] getImageData() {
		return imageData;
	}

	public void setImageData(byte[] imageData) {
		this.imageData = imageData;
	}
	

}
