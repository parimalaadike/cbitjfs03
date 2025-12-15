package com.cbit.springcore_app1;

import java.util.List;

public class Employee {
	private int id;
	private String name;
	private double salary;
	private List<String> nickName;
	private Address address;
	
	public void setId(int id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setsalary(double salary) {
		this.salary = salary;
	}
	public void setNickName(List<String> nickName) {
		this.nickName = nickName;
	
	}

    public void setAddress(Address address) {
		this.address = address;
	}
public void displayEmployee() {
	System.out.println(id+" "+name+" "+salary+" "+nickName);
	address.displayAddress();
}
	
}
