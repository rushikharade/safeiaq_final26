package com.survey.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "location")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long locStatId; // Assuming primary key is loc_stat_id

    private String locationId;
    
    private String category;
    
    private String subCategory;
    
    private String criteria;
    
    private String status;
    
    private String googleMapLink;
    
    private String coordinates;
    
    private String region;
    
    private String season;
    
    
	public Long getLocStatId() {
		return locStatId;
	}
	public void setLocStatId(Long locStatId) {
		this.locStatId = locStatId;
	}
	public String getLocationId() {
		return locationId;
	}
	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getSubCategory() {
		return subCategory;
	}
	public void setSubCategory(String subCategory) {
		this.subCategory = subCategory;
	}
	public String getCriteria() {
		return criteria;
	}
	public void setCriteria(String criteria) {
		this.criteria = criteria;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getGoogleMapLink() {
		return googleMapLink;
	}
	public void setGoogleMapLink(String googleMapLink) {
		this.googleMapLink = googleMapLink;
	}
	public String getCoordinates() {
		return coordinates;
	}
	public void setCoordinates(String coordinates) {
		this.coordinates = coordinates;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getSeason() {
		return season;
	}
	public void setSeason(String season) {
		this.season = season;
	}
	public Location(Long locStatId, String locationId, String category, String subCategory, String criteria,
			String status, String googleMapLink, String coordinates, String region, String season) {
		super();
		this.locStatId = locStatId;
		this.locationId = locationId;
		this.category = category;
		this.subCategory = subCategory;
		this.criteria = criteria;
		this.status = status;
		this.googleMapLink = googleMapLink;
		this.coordinates = coordinates;
		this.region = region;
		this.season = season;
	}
	public Location() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Location [locStatId=" + locStatId + ", locationId=" + locationId + ", category=" + category
				+ ", subCategory=" + subCategory + ", criteria=" + criteria + ", status=" + status + ", googleMapLink="
				+ googleMapLink + ", coordinates=" + coordinates + ", region=" + region + ", season=" + season
				+ ", getLocStatId()=" + getLocStatId() + ", getLocationId()=" + getLocationId() + ", getCategory()="
				+ getCategory() + ", getSubCategory()=" + getSubCategory() + ", getCriteria()=" + getCriteria()
				+ ", getStatus()=" + getStatus() + ", getGoogleMapLink()=" + getGoogleMapLink() + ", getCoordinates()="
				+ getCoordinates() + ", getRegion()=" + getRegion() + ", getSeason()=" + getSeason() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

    
    
}
