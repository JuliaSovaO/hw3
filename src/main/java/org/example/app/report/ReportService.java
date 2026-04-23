package org.example.app.report;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {

    private final JdbcTemplate jdbcTemplate;

    public ReportService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> getEventResults(String eventCode) {
        String sql = """
            SELECT e.eventName, e.gender, e.eventType, p.olympicYear,
                   v.venueName, v.city AS venueCity,
                   r.position, a.firstName AS athleteFirstName,
                   a.lastName AS athleteLastName, a.countryCode,
                   r.score, r.medal
            FROM Event e
            JOIN Participation p ON e.eventCode = p.eventCode
            JOIN Result r ON p.participationID = r.participationID
            JOIN Athlete a ON p.athleteID = a.athleteID
            JOIN Venue v ON e.venueCode = v.venueCode
            WHERE e.eventCode = ?
            ORDER BY r.position
        """;
        return jdbcTemplate.queryForList(sql, eventCode);
    }

    public List<Map<String, Object>> getEventList() {
        return jdbcTemplate.queryForList(
                "SELECT eventCode, eventName FROM Event ORDER BY eventName"
        );
    }

    public List<Map<String, Object>> getMedalTable() {
        String sql = """
            SELECT c.countryName, c.countryCode,
                   SUM(CASE WHEN r.medal = 'Gold' THEN 1 ELSE 0 END) AS goldCount,
                   SUM(CASE WHEN r.medal = 'Silver' THEN 1 ELSE 0 END) AS silverCount,
                   SUM(CASE WHEN r.medal = 'Bronze' THEN 1 ELSE 0 END) AS bronzeCount,
                   COUNT(*) AS totalMedals
            FROM Result r
            JOIN Participation p ON r.participationID = p.participationID
            JOIN Athlete a ON p.athleteID = a.athleteID
            JOIN Country c ON a.countryCode = c.countryCode
            WHERE r.medal IN ('Gold', 'Silver', 'Bronze')
            GROUP BY c.countryName, c.countryCode
            ORDER BY goldCount DESC, silverCount DESC, bronzeCount DESC
        """;
        return jdbcTemplate.queryForList(sql);
    }

    public List<Map<String, Object>> getAthletePerformance(Integer athleteID) {
        String sql = """
        SELECT a.firstName AS athleteFirstName, a.lastName AS athleteLastName,
               c.countryName, p.olympicYear, e.eventName,
               r.position, r.medal, r.score
        FROM Athlete a
        JOIN Participation p ON a.athleteID = p.athleteID
        JOIN Result r ON p.participationID = r.participationID
        JOIN Event e ON p.eventCode = e.eventCode
        JOIN Country c ON a.countryCode = c.countryCode
        WHERE a.athleteID = ?
        ORDER BY p.olympicYear DESC, r.position
    """;
        return jdbcTemplate.queryForList(sql, athleteID);
    }

    public List<Map<String, Object>> getAthleteList() {
        return jdbcTemplate.queryForList(
                "SELECT athleteID, CONCAT(firstName, ' ', lastName) AS fullName FROM Athlete ORDER BY lastName"
        );
    }
}