package com.kaushik.hackerearth.api.dataaccess.entities;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * @author vikash
 *
 */
@Entity
@Table(name = "user")
public class User {

	private String firstName;
	private String LastName;
	private String email;
	private Integer mobile;
	private String country;
	private String address;
	private Date dateOfBirth;
	
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	public User(String firstName, String lastName, String email, Integer mobile, String country, String address,
			Date dateOfBirth) {
		super();
		this.firstName = firstName;
		LastName = lastName;
		this.email = email;
		this.mobile = mobile;
		this.country = country;
		this.address = address;
		this.dateOfBirth = dateOfBirth;
	}
	
	public String getName() {
		return "User [firstName=" + firstName + ", LastName=" + LastName + "]";
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return LastName;
	}

	public void setLastName(String lastName) {
		LastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Integer getMobile() {
		return mobile;
	}

	public void setMobile(Integer mobile) {
		this.mobile = mobile;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Date getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}
	
}
