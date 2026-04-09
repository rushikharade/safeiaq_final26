package com.survey.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Index;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "temprature_testo",
    indexes = {
        @Index(name = "idx_location_id", columnList = "location_id"),
        @Index(name = "idx_category", columnList = "category"),
        @Index(name = "idx_sub_category", columnList = "sub_category"),
        @Index(name = "idx_criteria", columnList = "criteria"),
        @Index(name = "idx_season", columnList = "season"),
        @Index(name = "idx_region", columnList = "region"),
        @Index(name = "idx_date_time", columnList = "date_time")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TemperatureTesto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "location_id")
    private String locationId;
    private String category;
    private String subCategory;
    private String criteria;
    private LocalDateTime dateTime;
    private Double temperature;
    private String season;
    private String region;

    // Getters and Setters
}
