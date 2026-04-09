//package com.survey.dto;
//
//import java.time.LocalDateTime;
//
//import jakarta.persistence.Column;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Data
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class CombinedDataDTO {
//    private String source; // To identify the source table
//    
//    @Column(name = "location_id")
//    private String locationId;
//    private String category;
//    private String subCategory;
//    private String criteria;
//    private LocalDateTime dateTime;
//    private Double voc; // For VocTigerxt
//    private Double co; // For CoTesto
//    private Double pm1; // For Grimms
//    private Double pm2_5; // For Grimms
//    private Double pm10; // For Grimms
//    private String relativeHumidity; // For RelativeHumidityTesto
//    private Double temperature; // For TemperatureTesto
//    private Double windVelocity; // For WindVelocityTesto
//    private String season;
//    private String region;
//}


package com.survey.dto;

import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CombinedDataDTO {
    public CombinedDataDTO(String string, String string2, String string3, String string4, String string5, Object object,
			Double object2, Double object3, Double object4, Double object5, Double object6, String string6,
			Double object7, Double object8, String string7, String string8) {
		// TODO Auto-generated constructor stub
	}

	@NotBlank(message = "Source is required")
    private String source; // To identify the source table

    @NotBlank(message = "Location ID is required")
    private String locationId;

    private String category;
    private String subCategory;
    private String criteria;

    @NotNull(message = "DateTime is required")
    private LocalDateTime dateTime;

    private Double voc; // For VocTigerxt
    private Double co; // For CoTesto
    private Double pm1; // For Grimms
    private Double pm2_5; // For Grimms
    private Double pm10; // For Grimms
    private Double relativeHumidity; // For RelativeHumidityTesto
    private Double temperature; // For TemperatureTesto
    private Double windVelocity; // For WindVelocityTesto

    @NotBlank(message = "Season is required")
    private String season;

    @NotBlank(message = "Region is required")
    private String region;
}