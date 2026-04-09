package com.survey.dto;

public class GrimmsDataDTO {
    private Double pm1;
    private Double pm25;
    private Double pm10;

    // Constructor, getters, and setters
    public GrimmsDataDTO(Double pm1, Double pm25, Double pm10) {
        this.pm1 = pm1;
        this.pm25 = pm25;
        this.pm10 = pm10;
    }

	public Double getPm1() {
		return pm1;
	}

	public void setPm1(Double pm1) {
		this.pm1 = pm1;
	}

	public Double getPm25() {
		return pm25;
	}

	public void setPm25(Double pm25) {
		this.pm25 = pm25;
	}

	public Double getPm10() {
		return pm10;
	}

	public void setPm10(Double pm10) {
		this.pm10 = pm10;
	}

	public GrimmsDataDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

//	public GrimmsDataDTO(Double pm1, Double pm25, Double pm10) {
//		super();
//		this.pm1 = pm1;
//		this.pm25 = pm25;
//		this.pm10 = pm10;
//	}

    
}



