package org.example.app.result;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ResultRepository extends CrudRepository<Result, Integer> {

    @Query("SELECT resultID, participationID, position, score, medal FROM Result ORDER BY resultID")
    List<Result> findAll();
}