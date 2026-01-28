package com.kodnest.Product_Management;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int pid;
	@Column
	String pname;
	@Column
	int price;
	@Column(name = "`desc`")
	String desc;
	@Column
	String cat;
	@OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
	List<image> img = new ArrayList<image>();
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Product(String pname, int price, String desc, String cat, List<image> img) {
		super();
		this.pname = pname;
		this.price = price;
		this.desc = desc;
		this.cat = cat;
		this.img = img;
	}
	
	@Override
	public String toString() {
		return "Product [pid=" + pid + ", pname=" + pname + ", price=" + price + ", desc=" + desc + ", cat=" + cat
				+ ", img=" + img + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(cat, desc, img, pid, pname, price);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(cat, other.cat) && Objects.equals(desc, other.desc) && Objects.equals(img, other.img)
				&& pid == other.pid && Objects.equals(pname, other.pname) && price == other.price;
	}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}
	public String getCat() {
		return cat;
	}
	public void setCat(String cat) {
		this.cat = cat;
	}
	public List<image> getImg() {
		return img;
	}
	public void setImg(List<image> img) {
		this.img = img;
	}
	
	
	
	
}
