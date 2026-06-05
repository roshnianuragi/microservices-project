package com.work.dto;

public class AddressDto {

	private Long id;
	private String state;
	private String city;
	private int pincode;

	public AddressDto(Long id, String state, String city, int pincode) {
		super();
		this.id = id;
		this.state = state;
		this.city = city;
		this.pincode = pincode;
	}

	public AddressDto(String state, String city, int pincode) {
		super();
		this.state = state;
		this.city = city;
		this.pincode = pincode;
	}

	public AddressDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

}
