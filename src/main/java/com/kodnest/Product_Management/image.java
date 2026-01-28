package com.kodnest.Product_Management;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class image {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int imgid;
	@Column
	String imageURL;
	@ManyToOne
	@JoinColumn(name = "prodid")
	Product product;
	public image() {
		super();
		// TODO Auto-generated constructor stub
	}
	public image(String imageURL, Product product) {
		super();
		this.imageURL = imageURL;
		this.product = product;
	}
	
	
	public image(String imageURL) {
		super();
		this.imageURL = imageURL;
	}
	public image(int imgid, String imageURL) {
		super();
		this.imgid = imgid;
		this.imageURL = imageURL;
	}
	public image(int imgid, String imageURL, Product product) {
		super();
		this.imgid = imgid;
		this.imageURL = imageURL;
		this.product = product;
	}
	@Override
	public String toString() {
		return "image [imgid=" + imgid +  ", imageURL=" + imageURL ;
	}
	@Override
	public int hashCode() {
		return Objects.hash(imageURL, imgid, product);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		image other = (image) obj;
		return Objects.equals(imageURL, other.imageURL) && imgid == other.imgid && Objects.equals(product, other.product);
	}
	public int getImgid() {
		return imgid;
	}
	public void setImgid(int imgid) {
		this.imgid = imgid;
	}
	
	
	public String getImageURL() {
		return imageURL;
	}
	public void setImageURL(String imageURL) {
		this.imageURL = imageURL;
	}
	public Product getProd() {
		return product;
	}
	public void setProd(Product prod) {
		this.product = prod;
	}
	
	
}
