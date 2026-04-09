package com.survey.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "aqi_caaqms_data")
public class AqiCaaqmsData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  

    private String locationId;

    @Column(name = "aqi_instrument_based")
    private String aqiInstrumentBased;

    @Column(name = "aqi_caaqms")
    private String aqiCaaqms;

    private String season; 
    
    private String region; 
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getLocationId() {
		return locationId;
	}
	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}
	public String getAqiInstrumentBased() {
		return aqiInstrumentBased;
	}
	public void setAqiInstrumentBased(String aqiInstrumentBased) {
		this.aqiInstrumentBased = aqiInstrumentBased;
	}
	public String getAqiCaaqms() {
		return aqiCaaqms;
	}
	public void setAqiCaaqms(String aqiCaaqms) {
		this.aqiCaaqms = aqiCaaqms;
	}
	public String getSeason() {
		return season;
	}
	public void setSeason(String season) {
		this.season = season;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	@Override
	public String toString() {
		return "AqiCaaqmsData [id=" + id + ", locationId=" + locationId + ", aqiInstrumentBased=" + aqiInstrumentBased
				+ ", aqiCaaqms=" + aqiCaaqms + ", season=" + season + ", region=" + region + "]";
	}
	public AqiCaaqmsData(Long id, String locationId, String aqiInstrumentBased, String aqiCaaqms, String season,
			String region) {
		super();
		this.id = id;
		this.locationId = locationId;
		this.aqiInstrumentBased = aqiInstrumentBased;
		this.aqiCaaqms = aqiCaaqms;
		this.season = season;
		this.region = region;
	}
	public AqiCaaqmsData() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}

