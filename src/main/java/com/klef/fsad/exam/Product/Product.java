package com.klef.fsad.exam.Product;
import java.util.*;

public class Product {
	private int Id;
	private String name;
	private String Description;
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Product(int id, String name, String description, Date date, String status) {
		super();
		Id = id;
		this.name = name;
		Description = description;
		this.date = date;
		this.status = status;
	}
	@Override
	public String toString() {
		return "Product [Id=" + Id + ", name=" + name + ", Description=" + Description + ", date=" + date + ", status="
				+ status + "]";
	}
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return Description;
	}
	public void setDescription(String description) {
		Description = description;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	private Date date;
	private String status;
	

}
