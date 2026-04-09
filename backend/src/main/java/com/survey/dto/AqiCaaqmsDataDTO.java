package com.survey.dto;

public class AqiCaaqmsDataDTO {
    private String locationId;
    
    private String aqiInstrumentBased;
    
    private String aqiCaaqms;

    // Constructor
    public AqiCaaqmsDataDTO(String locationId, String aqiInstrumentBased, String aqiCaaqms) {
        this.locationId = locationId;
        this.aqiInstrumentBased = aqiInstrumentBased;
        this.aqiCaaqms = aqiCaaqms;
    }

    // Getters and Setters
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
}

