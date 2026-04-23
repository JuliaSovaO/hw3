package org.example.app.athlete;

import java.util.List;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AthleteRepository extends CrudRepository<Athlete, Integer> {
    @Query("SELECT athleteID, persID, firstName, lastName, dateOfBirth, height, weight, countryCode FROM Athlete ORDER BY athleteID")
    List<Athlete> findAll();
}