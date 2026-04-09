package com.survey.repo;


import com.survey.dto.CombinedDataDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CombinedDataRepositoryImpl implements CombinedDataRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<CombinedDataDTO> fetchCombinedData(String category, String criteria) {
        String sql = "SELECT 'voc_tigerxt' AS source, locationId, category, subCategory, criteria, dateTime, voc, season, region, NULL AS co, NULL AS pm1, NULL AS pm2_5, NULL AS pm10, NULL AS relativeHumidity, NULL AS temperature, NULL AS windVelocity " +
                     "FROM voc_tigerxt WHERE category = ? AND criteria = ? " +
                     "UNION ALL " +
                     "SELECT 'co_testo', locationId, category, subCategory, criteria, dateTime, NULL, season, region, co, NULL, NULL, NULL, NULL, NULL " +
                     "FROM co_testo WHERE category = ? AND criteria = ? " +
                     "UNION ALL " +
                     "SELECT 'grimms', locationId, category, subCategory, criteria, dateTime, NULL, season, region, NULL, pm1, pm2_5, pm10, NULL, NULL " +
                     "FROM grimms WHERE category = ? AND criteria = ? " +
                     "UNION ALL " +
                     "SELECT 'relative_humidity_testo', locationId, category, subCategory, criteria, dateTime, NULL, season, region, NULL, NULL, NULL, NULL, relativeHumidity, NULL " +
                     "FROM relative_humidity_testo WHERE category = ? AND criteria = ? " +
                     "UNION ALL " +
                     "SELECT 'temprature_testo', locationId, category, subCategory, criteria, dateTime, NULL, season, region, NULL, NULL, NULL, NULL, NULL, temperature " +
                     "FROM temprature_testo WHERE category = ? AND criteria = ? " +
                     "UNION ALL " +
                     "SELECT 'wind_velocity_testo', locationId, category, subCategory, criteria, dateTime, NULL, season, region, NULL, NULL, NULL, NULL, NULL, NULL, windVelocity " +
                     "FROM wind_velocity_testo WHERE category = ? AND criteria = ?";

        return jdbcTemplate.query(sql, new Object[]{category, criteria, category, criteria, category, criteria, category, criteria, category, criteria, category, criteria}, 
            (rs, rowNum) -> new CombinedDataDTO(
                rs.getString("source"),
                rs.getString("locationId"),
                rs.getString("category"),
                rs.getString("subCategory"),
                rs.getString("criteria"),
                rs.getTimestamp("dateTime").toLocalDateTime(),
                rs.getDouble("voc"),
                rs.getDouble("co"),
                rs.getDouble("pm1"),
                rs.getDouble("pm2_5"),
                rs.getDouble("pm10"),
                rs.getString("relativeHumidity"),
                rs.getDouble("temperature"),
                rs.getDouble("windVelocity"),
                rs.getString("season"),
                rs.getString("region")
            )
        );
    }
}

