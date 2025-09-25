package com.kodnest.oneToOneHibernate;

import jakarta.persistence.Column;

//import org.hibernate.annotations.Generated;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Address {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int addrid;
	@Column
	String street;
	@Column
	String city;
	@Column
	String state;
	@Column
	int pin_code;

	public Address(int addrid, String street, String city, String state, int pin_code) {
		super();
		this.addrid = addrid;
		this.street = street;
		this.city = city;
		this.state = state;
		this.pin_code = pin_code;
	}

	public Address(String street, String city, String state, int pin_code) {
		super();
		this.street = street;
		this.city = city;
		this.state = state;
		this.pin_code = pin_code;
	}

	public Address() {
		super();
	}

	public int getAddrid() {
		return addrid;
	}

	public void setAddrid(int addrid) {
		this.addrid = addrid;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public int getPin_code() {
		return pin_code;
	}

	public void setPin_code(int pin_code) {
		this.pin_code = pin_code;
	}

	@Override
	public String toString() {
		return "Address [addrid=" + addrid + ", street=" + street + ", city=" + city + ", state=" + state
				+ ", pin_code=" + pin_code + "]";
	}

}
