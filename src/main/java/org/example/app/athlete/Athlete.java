package org.example.app.athlete;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;
import java.time.LocalDate;

@Table("Athlete")
public class Athlete {
    @Id
    @Column("athleteID")
    private Integer athleteID;

    @Column("persID")
    private Integer persID;

    @Column("firstName")
    private String firstName;

    @Column("lastName")
    private String lastName;

    @Column("dateOfBirth")
    private LocalDate dateOfBirth;

    @Column("height")
    private Double height;

    @Column("weight")
    private Double weight;

    @Column("countryCode")
    private String countryCode;

    public Athlete() {}

    // getters and setters remain the same
    public Integer getAthleteID() { return athleteID; }
    public void setAthleteID(Integer id) { this.athleteID = id; }
    public Integer getPersID() { return persID; }
    public void setPersID(Integer id) { this.persID = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String s) { this.firstName = s; }
    public String getLastName() { return lastName; }
    public void setLastName(String s) { this.lastName = s; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate d) { this.dateOfBirth = d; }
    public Double getHeight() { return height; }
    public void setHeight(Double h) { this.height = h; }
    public Double getWeight() { return weight; }
    public void setWeight(Double w) { this.weight = w; }
    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String s) { this.countryCode = s; }
}