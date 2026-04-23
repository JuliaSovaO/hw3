package org.example.app.participation;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ParticipationRepository extends CrudRepository<Participation, Integer> {

    @Query("SELECT participationID, athleteID, eventCode, CAST(olympicYear AS UNSIGNED) AS olympicYear, status FROM Participation ORDER BY participationID")
    List<Participation> findAll();

    @Query("SELECT participationID, athleteID, eventCode, CAST(olympicYear AS UNSIGNED) AS olympicYear, status FROM Participation WHERE participationID = :id")
    Optional<Participation> findById(Integer id);
}