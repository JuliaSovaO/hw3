package org.example.app.participation;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

@Table("Participation")
public class Participation {
    @Id
    @Column("participationID")
    private Integer participationID;

    @Column("athleteID")
    private Integer athleteID;

    @Column("eventCode")
    private String eventCode;

    @Column("olympicYear")
    private String olympicYear;

    @Column("status")
    private String status;

    public Participation() {}

    public Integer getParticipationID() { return participationID; }
    public void setParticipationID(Integer id) { this.participationID = id; }
    public Integer getAthleteID() { return athleteID; }
    public void setAthleteID(Integer id) { this.athleteID = id; }
    public String getEventCode() { return eventCode; }
    public void setEventCode(String s) { this.eventCode = s; }
    public String getOlympicYear() { return olympicYear; }
    public void setOlympicYear(String y) { this.olympicYear = y; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
}