package com.demo.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {
	@Value("100")
	private int aid;
	@Value("pune")
	private String street;
	@Value("maharashtra")
	private String city;
	
	
	public Address() {
		super();
		System.out.println("int address default constructor");
	}


	public Address(int aid, String street, String city) {
		super();
		this.aid = aid;
		this.street = street;
		this.city = city;
		System.out.println("int address parameterized constructor");
	}


	public int getAid() {
		return aid;
		
	}


	public void setAid(int aid) {
		this.aid = aid;
		System.out.println("int address setAid");
	}


	public String getStreet() {
		return street;
	}


	public void setStreet(String street) {
		this.street = street;
		System.out.println("int address setStreet");
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
		System.out.println("int address setCity");
	}
	


	@Override
	public String toString() {
		return "Address [aid=" + aid + ", street=" + street + ", city=" + city + "]";
	}
	
	
	

}
