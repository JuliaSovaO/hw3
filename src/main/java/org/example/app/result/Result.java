package org.example.app.result;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

@Table("Result")
public class Result {
    @Id
    @Column("resultID")
    private Integer resultID;

    @Column("participationID")
    private Integer participationID;

    @Column("position")
    private Integer position;

    @Column("score")
    private String score;

    @Column("medal")
    private String medal;

    public Result() {}

    public Integer getResultID() { return resultID; }
    public void setResultID(Integer id) { this.resultID = id; }
    public Integer getParticipationID() { return participationID; }
    public void setParticipationID(Integer id) { this.participationID = id; }
    public Integer getPosition() { return position; }
    public void setPosition(Integer p) { this.position = p; }
    public String getScore() { return score; }
    public void setScore(String s) { this.score = s; }
    public String getMedal() { return medal; }
    public void setMedal(String m) { this.medal = m; }
}