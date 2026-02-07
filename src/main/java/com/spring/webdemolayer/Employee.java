package com.spring.webdemolayer;

public class Employee {
	
	private int id;
	private String name;
	private String floor;
	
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
	public String getFloor() {
		return floor;
	}
	public void setFloor(String floor) {
		this.floor = floor;
	}
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", floor=" + floor + "]";
	}
  
	

}
